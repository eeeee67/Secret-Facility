/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.injector.ModifyReturnValue
 *  me.jellysquid.mods.sodium.client.model.light.LightPipeline
 *  me.jellysquid.mods.sodium.client.model.light.data.QuadLightData
 *  me.jellysquid.mods.sodium.client.model.quad.BakedQuadView
 *  me.jellysquid.mods.sodium.client.render.chunk.compile.pipeline.BlockRenderContext
 *  me.jellysquid.mods.sodium.client.render.chunk.compile.pipeline.BlockRenderer
 *  net.minecraft.core.Direction
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 */
package com.lowdragmc.shimmer.forge.core.mixins.rubidium;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.lowdragmc.shimmer.client.postprocessing.PostProcessing;
import com.lowdragmc.shimmer.core.IBakedQuad;
import me.jellysquid.mods.sodium.client.model.light.LightPipeline;
import me.jellysquid.mods.sodium.client.model.light.data.QuadLightData;
import me.jellysquid.mods.sodium.client.model.quad.BakedQuadView;
import me.jellysquid.mods.sodium.client.render.chunk.compile.pipeline.BlockRenderContext;
import me.jellysquid.mods.sodium.client.render.chunk.compile.pipeline.BlockRenderer;
import net.minecraft.core.Direction;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value={BlockRenderer.class}, remap=false)
public abstract class BlockRendererMixin {
    @ModifyReturnValue(method={"getVertexLight"}, at={@At(value="RETURN")})
    private QuadLightData reCalculateBloomLight(QuadLightData lightData, BlockRenderContext ctx, LightPipeline lighter, Direction cullFace, BakedQuadView quad) {
        IBakedQuad bloomQuad;
        if (quad instanceof IBakedQuad && (bloomQuad = (IBakedQuad)quad).isBloom() || PostProcessing.isBlockBloom()) {
            int[] lm = lightData.lm;
            for (int index = 0; index < lm.length; ++index) {
                lm[index] = lm[index] | 0x10000100;
            }
        }
        return lightData;
    }
}

