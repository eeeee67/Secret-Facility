/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.DefaultVertexFormat
 *  com.mojang.blaze3d.vertex.VertexFormat
 *  com.mojang.blaze3d.vertex.VertexFormat$Mode
 *  com.mojang.datafixers.util.Pair
 *  net.minecraft.Util
 *  net.minecraft.client.renderer.RenderStateShard$EmptyTextureStateShard
 *  net.minecraft.client.renderer.RenderStateShard$ShaderStateShard
 *  net.minecraft.client.renderer.RenderStateShard$TextureStateShard
 *  net.minecraft.client.renderer.RenderType
 *  net.minecraft.client.renderer.RenderType$CompositeState
 *  net.minecraft.client.renderer.ShaderInstance
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.server.packs.resources.ResourceManager
 *  net.minecraft.server.packs.resources.ResourceProvider
 */
package com.lowdragmc.shimmer.client;

import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.datafixers.util.Pair;
import java.io.IOException;
import java.util.function.Consumer;
import java.util.function.Function;
import net.minecraft.Util;
import net.minecraft.client.renderer.RenderStateShard;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.ShaderInstance;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.ResourceProvider;

public class ShimmerRenderTypes {
    public static RenderType emissiveArmor(ResourceLocation resourceLocation) {
        return EmissiveArmorRenderType.EMISSIVE_ARMOR_CUTOUT_NO_CULL.apply(resourceLocation);
    }

    public static Pair<ShaderInstance, Consumer<ShaderInstance>> registerShaders(ResourceManager resourceManager) {
        try {
            return Pair.of((Object)new ShaderInstance((ResourceProvider)resourceManager, new ResourceLocation("shimmer", "rendertype_armor_cutout_no_cull").toString(), DefaultVertexFormat.f_85812_), shaderInstance -> {
                EmissiveArmorRenderType.emissiveArmorGlintShader = shaderInstance;
            });
        }
        catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static class EmissiveArmorRenderType
    extends RenderType {
        public static ShaderInstance emissiveArmorGlintShader;
        private static final RenderStateShard.ShaderStateShard RENDERTYPE_BLOOM_SHADER;
        private static final Function<ResourceLocation, RenderType> EMISSIVE_ARMOR_CUTOUT_NO_CULL;

        private EmissiveArmorRenderType(String s, VertexFormat v, VertexFormat.Mode m, int i, boolean b, boolean b2, Runnable r, Runnable r2) {
            super(s, v, m, i, b, b2, r, r2);
            throw new IllegalStateException("This class is not meant to be constructed!");
        }

        static {
            RENDERTYPE_BLOOM_SHADER = new RenderStateShard.ShaderStateShard(() -> emissiveArmorGlintShader);
            EMISSIVE_ARMOR_CUTOUT_NO_CULL = Util.m_143827_(p_173206_ -> {
                RenderType.CompositeState rendertype$compositestate = RenderType.CompositeState.m_110628_().m_173292_(RENDERTYPE_BLOOM_SHADER).m_173290_((RenderStateShard.EmptyTextureStateShard)new RenderStateShard.TextureStateShard(p_173206_, false, false)).m_110685_(f_110134_).m_110661_(f_110110_).m_110671_(f_110152_).m_110677_(f_110154_).m_110669_(f_110119_).m_110691_(true);
                return EmissiveArmorRenderType.m_173215_((String)"emissive_armor_cutout_no_cull", (VertexFormat)DefaultVertexFormat.f_85812_, (VertexFormat.Mode)VertexFormat.Mode.QUADS, (int)256, (boolean)true, (boolean)false, (RenderType.CompositeState)rendertype$compositestate);
            });
        }
    }
}

