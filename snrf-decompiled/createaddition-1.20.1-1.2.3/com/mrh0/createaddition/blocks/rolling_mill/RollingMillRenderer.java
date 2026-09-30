/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.jozufozu.flywheel.backend.Backend
 *  com.jozufozu.flywheel.core.PartialModel
 *  com.mojang.blaze3d.vertex.PoseStack
 *  com.mojang.blaze3d.vertex.VertexConsumer
 *  com.simibubi.create.AllPartialModels
 *  com.simibubi.create.content.kinetics.base.KineticBlockEntity
 *  com.simibubi.create.content.kinetics.base.KineticBlockEntityRenderer
 *  com.simibubi.create.foundation.render.CachedBufferer
 *  com.simibubi.create.foundation.render.SuperByteBuffer
 *  net.minecraft.client.renderer.LevelRenderer
 *  net.minecraft.client.renderer.MultiBufferSource
 *  net.minecraft.client.renderer.RenderType
 *  net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider$Context
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.core.Direction$Axis
 *  net.minecraft.world.level.BlockAndTintGetter
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.block.state.BlockState
 */
package com.mrh0.createaddition.blocks.rolling_mill;

import com.jozufozu.flywheel.backend.Backend;
import com.jozufozu.flywheel.core.PartialModel;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.simibubi.create.AllPartialModels;
import com.simibubi.create.content.kinetics.base.KineticBlockEntity;
import com.simibubi.create.content.kinetics.base.KineticBlockEntityRenderer;
import com.simibubi.create.foundation.render.CachedBufferer;
import com.simibubi.create.foundation.render.SuperByteBuffer;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

public class RollingMillRenderer
extends KineticBlockEntityRenderer {
    public RollingMillRenderer(BlockEntityRendererProvider.Context dispatcher) {
        super(dispatcher);
    }

    protected BlockState getRenderedBlockState(KineticBlockEntity te) {
        return RollingMillRenderer.shaft((Direction.Axis)RollingMillRenderer.getRotationAxisOf((KineticBlockEntity)te));
    }

    protected void renderSafe(KineticBlockEntity te, float partialTicks, PoseStack ms, MultiBufferSource buffer, int light, int overlay) {
        super.renderSafe(te, partialTicks, ms, buffer, light, overlay);
        if (Backend.canUseInstancing((Level)te.m_58904_())) {
            return;
        }
        BlockState blockState = te.m_58900_();
        BlockPos pos = te.m_58899_();
        VertexConsumer vb = buffer.m_6299_(RenderType.m_110451_());
        int packedLightmapCoords = LevelRenderer.m_109541_((BlockAndTintGetter)te.m_58904_(), (BlockPos)pos);
        SuperByteBuffer shaft = CachedBufferer.partial((PartialModel)AllPartialModels.SHAFT_HALF, (BlockState)blockState);
        Direction.Axis axis = RollingMillRenderer.getRotationAxisOf((KineticBlockEntity)te);
        shaft.rotateCentered(Direction.UP, axis == Direction.Axis.Z ? 0.0f : 1.5707964f).translate(0.0, 0.25, 0.0).rotateCentered(Direction.NORTH, RollingMillRenderer.getAngleForTe((KineticBlockEntity)te, (BlockPos)pos, (Direction.Axis)axis)).light(packedLightmapCoords).renderInto(ms, vb);
        shaft.rotateCentered(Direction.UP, axis == Direction.Axis.Z ? (float)Math.PI : 4.712389f).translate(0.0, 0.25, 0.0).rotateCentered(Direction.NORTH, -RollingMillRenderer.getAngleForTe((KineticBlockEntity)te, (BlockPos)pos, (Direction.Axis)axis)).light(packedLightmapCoords).renderInto(ms, vb);
    }
}

