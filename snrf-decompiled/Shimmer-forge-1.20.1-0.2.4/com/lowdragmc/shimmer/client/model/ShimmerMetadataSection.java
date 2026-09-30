/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.renderer.texture.TextureAtlasSprite
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.server.packs.metadata.MetadataSectionSerializer
 *  net.minecraft.server.packs.resources.Resource
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.lowdragmc.shimmer.client.model;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.metadata.MetadataSectionSerializer;
import net.minecraft.server.packs.resources.Resource;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public record ShimmerMetadataSection(boolean bloom) {
    public static final String SECTION_NAME = "shimmer";
    private static final Map<ResourceLocation, ShimmerMetadataSection> METADATA_CACHE = new ConcurrentHashMap<ResourceLocation, ShimmerMetadataSection>();
    public static final ShimmerMetadataSection MISSING = new ShimmerMetadataSection(false);

    public static void clearCache() {
        METADATA_CACHE.clear();
    }

    @Nullable
    public static ShimmerMetadataSection getMetadata(ResourceLocation res) {
        if (METADATA_CACHE.containsKey(res)) {
            return METADATA_CACHE.get(res);
        }
        ShimmerMetadataSection ret = MISSING;
        try {
            Optional resource = Minecraft.m_91087_().m_91098_().m_213713_(res);
            if (resource.isPresent()) {
                ret = ((Resource)resource.get()).m_215509_().m_214059_((MetadataSectionSerializer)Serializer.INSTANCE).orElse(MISSING);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        METADATA_CACHE.put(res, ret);
        return ret;
    }

    public static boolean isBloom(TextureAtlasSprite sprite) {
        if (sprite == null) {
            return false;
        }
        ShimmerMetadataSection ret = ShimmerMetadataSection.getMetadata(ShimmerMetadataSection.spriteToAbsolute(sprite.m_245424_().m_246162_()));
        return ret != null && ret.bloom;
    }

    public static ResourceLocation spriteToAbsolute(ResourceLocation sprite) {
        if (!sprite.m_135815_().startsWith("textures/")) {
            sprite = new ResourceLocation(sprite.m_135827_(), "textures/" + sprite.m_135815_());
        }
        if (!sprite.m_135815_().endsWith(".png")) {
            sprite = new ResourceLocation(sprite.m_135827_(), sprite.m_135815_() + ".png");
        }
        return sprite;
    }

    public static void onResourceManagerReload() {
        METADATA_CACHE.clear();
    }

    public static class Serializer
    implements MetadataSectionSerializer<ShimmerMetadataSection> {
        static Serializer INSTANCE = new Serializer();

        @NotNull
        public String m_7991_() {
            return ShimmerMetadataSection.SECTION_NAME;
        }

        @NotNull
        public ShimmerMetadataSection fromJson(@NotNull JsonObject json) {
            JsonElement element;
            JsonObject obj;
            boolean bloom = false;
            if (json.isJsonObject() && (obj = json.getAsJsonObject()).has("bloom") && (element = obj.get("bloom")).isJsonPrimitive() && element.getAsJsonPrimitive().isBoolean()) {
                bloom = element.getAsBoolean();
            }
            return new ShimmerMetadataSection(bloom);
        }
    }
}

