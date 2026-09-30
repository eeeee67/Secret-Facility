/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 *  com.google.common.collect.Sets
 *  com.google.gson.Gson
 *  com.google.gson.GsonBuilder
 *  com.google.gson.JsonElement
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.DataResult
 *  com.mojang.serialization.Dynamic
 *  com.mojang.serialization.DynamicOps
 *  com.mojang.serialization.JsonOps
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.server.packs.resources.Resource
 *  net.minecraft.server.packs.resources.ResourceManager
 *  org.jetbrains.annotations.Nullable
 */
package snownee.kiwi.util.resource;

import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.JsonOps;
import java.io.BufferedReader;
import java.io.Reader;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.server.packs.resources.ResourceManager;
import org.jetbrains.annotations.Nullable;
import snownee.kiwi.Kiwi;
import snownee.kiwi.loader.Platform;
import snownee.kiwi.shadowed.com.ezylang.evalex.Expression;
import snownee.kiwi.util.KEval;
import snownee.kiwi.util.Util;
import snownee.kiwi.util.codec.JavaOps;
import snownee.kiwi.util.resource.AlternativesFileToIdConverter;
import snownee.kiwi.util.resource.MappingResolver;

public class OneTimeLoader {
    private static final Gson GSON = new GsonBuilder().setLenient().create();

    public static <T> Map<ResourceLocation, T> load(ResourceManager resourceManager, String directory, Codec<T> codec, Context context) {
        AlternativesFileToIdConverter fileToIdConverter = AlternativesFileToIdConverter.yamlOrJson(directory);
        HashMap results = Maps.newHashMap();
        for (Map.Entry<ResourceLocation, Resource> entry : fileToIdConverter.listMatchingResources(resourceManager).entrySet()) {
            DataResult<T> result;
            ResourceLocation key = entry.getKey();
            if (context.isNamespaceDisabled(key.m_135827_()) || (result = OneTimeLoader.parseFile(key, entry.getValue(), codec, context)) == null) continue;
            if (result.error().isPresent()) {
                Kiwi.LOGGER.error("Failed to parse " + key + ": " + result.error().get());
                continue;
            }
            ResourceLocation id = fileToIdConverter.fileToId(key);
            results.put(id, result.result().orElseThrow());
        }
        return results;
    }

    @Nullable
    public static <T> T loadFile(ResourceManager resourceManager, String directory, ResourceLocation id, Codec<T> codec, @Nullable Context context) {
        AlternativesFileToIdConverter fileToIdConverter = AlternativesFileToIdConverter.yamlOrJson(directory);
        ResourceLocation file = fileToIdConverter.idToFile(id);
        Optional resource = resourceManager.m_213713_(file);
        if (resource.isEmpty()) {
            return null;
        }
        DataResult<T> result = OneTimeLoader.parseFile(file, (Resource)resource.get(), codec, context);
        if (result == null) {
            return null;
        }
        if (result.error().isPresent()) {
            Kiwi.LOGGER.error("Failed to parse " + file + ": " + result.error().get());
            return null;
        }
        return result.result().orElseThrow();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Nullable
    public static <T> DataResult<T> parseFile(ResourceLocation file, Resource resource, Codec<T> codec, @Nullable Context context) {
        String ext = file.m_135815_().substring(file.m_135815_().length() - 5);
        try (BufferedReader reader = resource.m_215508_();){
            Optional condition;
            Dynamic dynamic;
            if (ext.equals(".json")) {
                value = (JsonElement)GSON.fromJson((Reader)reader, JsonElement.class);
                dynamic = new Dynamic((DynamicOps)JsonOps.INSTANCE, value);
            } else {
                if (!ext.equals(".yaml")) {
                    DataResult value = DataResult.error(() -> "Unknown extension: " + ext);
                    return value;
                }
                value = Util.loadYaml(reader, Object.class);
                dynamic = new Dynamic((DynamicOps)JavaOps.INSTANCE, value);
            }
            if (context != null && (condition = dynamic.get("condition").asString().result()).isPresent()) {
                try {
                    Expression expression = context.getExpression((String)condition.get());
                    if (expression.evaluate().getBooleanValue() != Boolean.FALSE) {
                        DataResult<T> dataResult = null;
                        return dataResult;
                    }
                }
                catch (Exception e) {
                    Kiwi.LOGGER.error("Failed to parse condition in " + file + ": " + e);
                }
            }
            DataResult dataResult = codec.parse(dynamic);
            return dataResult;
        }
        catch (Exception e) {
            return DataResult.error(() -> "Failed to load " + file + ": " + e);
        }
    }

    public static class Context {
        private Map<String, Expression> cachedExpressions;
        private Set<String> disabledNamespaces;
        private MappingResolver mappingResolver;

        public Expression getExpression(String expression) {
            if (this.cachedExpressions == null) {
                this.cachedExpressions = Maps.newHashMap();
            }
            return this.cachedExpressions.computeIfAbsent(expression, $ -> new Expression((String)$, KEval.config()));
        }

        public void addDisabledNamespace(String namespace) {
            if (this.disabledNamespaces == null) {
                this.disabledNamespaces = Sets.newHashSet();
            }
            this.disabledNamespaces.add(namespace);
        }

        public boolean isNamespaceDisabled(String namespace) {
            return this.disabledNamespaces != null && this.disabledNamespaces.contains(namespace);
        }

        public MappingResolver mappingResolver() {
            if (this.mappingResolver == null) {
                this.mappingResolver = Platform.newMappingResolver();
            }
            return this.mappingResolver;
        }
    }
}

