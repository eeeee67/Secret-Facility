/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.jozufozu.flywheel.core.PartialModel
 *  com.jozufozu.flywheel.util.transform.TransformStack
 *  com.mojang.blaze3d.vertex.PoseStack
 *  com.mojang.blaze3d.vertex.VertexConsumer
 *  com.simibubi.create.foundation.blockEntity.renderer.SafeBlockEntityRenderer
 *  com.simibubi.create.foundation.render.CachedBufferer
 *  com.simibubi.create.foundation.render.SuperByteBuffer
 *  com.simibubi.create.foundation.utility.Iterate
 *  net.minecraft.client.renderer.MultiBufferSource
 *  net.minecraft.client.renderer.RenderType
 *  net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider$Context
 *  net.minecraft.core.Direction
 *  net.minecraft.world.level.block.state.BlockState
 */
package com.mrh0.createaddition.blocks.modular_accumulator;

import com.jozufozu.flywheel.core.PartialModel;
import com.jozufozu.flywheel.util.transform.TransformStack;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mrh0.createaddition.blocks.modular_accumulator.ModularAccumulatorBlockEntity;
import com.mrh0.createaddition.index.CAPartials;
import com.simibubi.create.foundation.blockEntity.renderer.SafeBlockEntityRenderer;
import com.simibubi.create.foundation.render.CachedBufferer;
import com.simibubi.create.foundation.render.SuperByteBuffer;
import com.simibubi.create.foundation.utility.Iterate;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.state.BlockState;

public class ModularAccumulatorRenderer
extends SafeBlockEntityRenderer<ModularAccumulatorBlockEntity> {
    public ModularAccumulatorRenderer(BlockEntityRendererProvider.Context context) {
    }

    protected void renderSafe(ModularAccumulatorBlockEntity te, float partialTicks, PoseStack ms, MultiBufferSource buffer, int light, int overlay) {
        if (!te.isController()) {
            return;
        }
        this.renderDial(te, partialTicks, ms, buffer, light, overlay);
        te.observe();
    }

    protected void renderDial(ModularAccumulatorBlockEntity te, float partialTicks, PoseStack ms, MultiBufferSource buffer, int light, int overlay) {
        BlockState blockState = te.m_58900_();
        VertexConsumer vb = buffer.m_6299_(RenderType.m_110451_());
        ms.m_85836_();
        TransformStack msr = TransformStack.cast((PoseStack)ms);
        msr.translate((double)((float)te.width / 2.0f), (double)((float)te.height - 0.5f), (double)((float)te.width / 2.0f));
        float dialPivotY = 0.375f;
        float dialPivotZ = 0.5f;
        float progress = te.gauge.getValue(partialTicks);
        for (Direction d : Iterate.horizontalDirections) {
            ms.m_85836_();
            ((SuperByteBuffer)((SuperByteBuffer)CachedBufferer.partial((PartialModel)CAPartials.ACCUMULATOR_GUAGE, (BlockState)blockState).rotateY((double)d.m_122435_())).unCentre()).translate((double)((float)te.width / 2.0f - 0.375f), 0.0, 0.0).light(light).renderInto(ms, vb);
            ((SuperByteBuffer)((SuperByteBuffer)((SuperByteBuffer)CachedBufferer.partial((PartialModel)CAPartials.ACCUMULATOR_DIAL, (BlockState)blockState).rotateY((double)d.m_122435_())).unCentre()).translate((double)((float)te.width / 2.0f - 0.375f), 0.0, 0.0).translate(0.0, (double)dialPivotY, (double)dialPivotZ).rotateX((double)(-180.0f * progress))).translate(0.0, (double)(-dialPivotY), (double)(-dialPivotZ)).light(light).renderInto(ms, vb);
            ms.m_85849_();
        }
        ms.m_85849_();
    }

    public boolean shouldRenderOffScreen(ModularAccumulatorBlockEntity te) {
        return te.isController();
    }
}

