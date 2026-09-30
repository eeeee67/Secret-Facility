/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.DataResult
 *  com.mojang.serialization.Encoder
 *  com.mojang.serialization.codecs.KeyDispatchCodec
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.util.ExtraCodecs
 */
package snownee.kiwi.customization.block.loader;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.Encoder;
import com.mojang.serialization.codecs.KeyDispatchCodec;
import java.util.Map;
import java.util.function.Function;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.ExtraCodecs;
import snownee.kiwi.customization.block.loader.KBlockTemplate;
import snownee.kiwi.util.codec.CustomizationCodecs;

public record ConfiguredBlockTemplate(KBlockTemplate template, JsonObject json) {
    public static final JsonObject DEFAULT_JSON = new JsonObject();

    public ConfiguredBlockTemplate(KBlockTemplate template) {
        this(template, DEFAULT_JSON);
    }

    public static Codec<ConfiguredBlockTemplate> codec(Map<ResourceLocation, KBlockTemplate> templates) {
        Function<ConfiguredBlockTemplate, DataResult> type = $ -> DataResult.success((Object)$.template());
        Function<KBlockTemplate, DataResult> codec = $ -> DataResult.success((Object)ExtraCodecs.f_252400_.flatXmap(json -> DataResult.success((Object)new ConfiguredBlockTemplate((KBlockTemplate)$, json.getAsJsonObject())), template -> DataResult.error(() -> "Unsupported operation")));
        return CustomizationCodecs.withAlternative(KeyDispatchCodec.unsafe((String)"kiwi:type", CustomizationCodecs.simpleByNameCodec(templates), type, codec, v -> ConfiguredBlockTemplate.getCodec(type, codec, v)).codec(), ResourceLocation.f_135803_.flatXmap(id -> {
            KBlockTemplate template = (KBlockTemplate)templates.get(id);
            if (template == null) {
                return DataResult.error(() -> "Unknown template: " + id);
            }
            return DataResult.success((Object)new ConfiguredBlockTemplate(template));
        }, template -> DataResult.error(() -> "Unsupported operation")));
    }

    private static <K, V> DataResult<? extends Encoder<V>> getCodec(Function<? super V, ? extends DataResult<? extends K>> type, Function<? super K, ? extends DataResult<? extends Encoder<? extends V>>> encoder, V input) {
        return type.apply(input).flatMap(k -> ((DataResult)encoder.apply((Object)k)).map(Function.identity())).map(c -> c);
    }

    static {
        DEFAULT_JSON.add("properties", (JsonElement)new JsonObject());
    }
}

