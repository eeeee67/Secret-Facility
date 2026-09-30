/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.injector.v2.WrapWithCondition
 *  com.llamalad7.mixinextras.sugar.Local
 *  com.mojang.blaze3d.vertex.PoseStack
 *  com.mojang.blaze3d.vertex.VertexConsumer
 *  net.minecraft.client.Camera
 *  net.minecraft.client.renderer.LevelRenderer
 *  net.minecraft.client.renderer.MultiBufferSource$BufferSource
 *  net.minecraft.client.renderer.RenderType
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Vec3i
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.phys.Vec3
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 */
package com.railwayteam.railways.mixin.client;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.railwayteam.railways.mixin.client.AccessorLevelRenderer;
import com.railwayteam.railways.mixin_interfaces.IHasCustomOutline;
import net.minecraft.client.Camera;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value={LevelRenderer.class})
public class MixinLevelRenderer {
    @WrapWithCondition(method={"renderLevel"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/renderer/LevelRenderer;renderHitOutline(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;Lnet/minecraft/world/entity/Entity;DDDLnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;)V")})
    private boolean levelRender(LevelRenderer instance, PoseStack poseStack, VertexConsumer consumer, Entity entity, double camX, double camY, double camZ, BlockPos pos, BlockState state, @Local(argsOnly=true) Camera camera) {
        Block block = state.m_60734_();
        if (block instanceof IHasCustomOutline) {
            IHasCustomOutline hasCustomOutline = (IHasCustomOutline)block;
            MultiBufferSource.BufferSource bufferSource = ((AccessorLevelRenderer)instance).railways$getRenderBuffers().m_110104_();
            VertexConsumer lineVb = bufferSource.m_6299_(RenderType.m_110504_());
            Vec3 offset = Vec3.m_82528_((Vec3i)pos).m_82546_(camera.m_90583_());
            poseStack.m_85836_();
            poseStack.m_85837_(offset.f_82479_, offset.f_82480_, offset.f_82481_);
            poseStack.m_85837_(0.5, 0.5, 0.5);
            hasCustomOutline.matrixRotation(poseStack, state);
            poseStack.m_85837_(-0.5, -0.5, -0.5);
            hasCustomOutline.customOutline(poseStack, lineVb, state);
            poseStack.m_85849_();
            return false;
        }
        return true;
    }
}

