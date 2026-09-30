/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.PoseStack$Pose
 *  com.mojang.blaze3d.vertex.VertexConsumer
 *  net.minecraft.client.renderer.block.ModelBlockRenderer
 *  net.minecraft.client.renderer.block.model.BakedQuad
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Redirect
 */
package com.lowdragmc.shimmer.core.mixins;

import com.lowdragmc.shimmer.client.postprocessing.PostProcessing;
import com.lowdragmc.shimmer.core.IBakedQuad;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.block.ModelBlockRenderer;
import net.minecraft.client.renderer.block.model.BakedQuad;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(value={ModelBlockRenderer.class})
public abstract class ModelBlockRendererMixin {
    @Redirect(method={"putQuadData"}, at=@At(value="INVOKE", target="Lcom/mojang/blaze3d/vertex/VertexConsumer;putBulkData(Lcom/mojang/blaze3d/vertex/PoseStack$Pose;Lnet/minecraft/client/renderer/block/model/BakedQuad;[FFFF[IIZ)V"))
    private void injectPutQuadData(VertexConsumer pConsumer, PoseStack.Pose pPose, BakedQuad pQuad, float[] brightnesses, float r, float g, float b, int[] lightmaps, int packedOverlay, boolean mulColor) {
        if (((IBakedQuad)pQuad).isBloom() || PostProcessing.isBlockBloom()) {
            int i = 0;
            while (i < lightmaps.length) {
                int n = i++;
                lightmaps[n] = lightmaps[n] | 0x1000100;
            }
        }
        pConsumer.m_85995_(pPose, pQuad, brightnesses, r, g, b, lightmaps, packedOverlay, mulColor);
    }
}

