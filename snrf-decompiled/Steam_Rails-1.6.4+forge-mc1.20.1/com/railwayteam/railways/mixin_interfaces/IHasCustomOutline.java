/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.PoseStack
 *  com.mojang.blaze3d.vertex.PoseStack$Pose
 *  com.mojang.blaze3d.vertex.VertexConsumer
 *  net.minecraft.core.Direction$Axis
 *  net.minecraft.util.Mth
 *  net.minecraft.world.level.block.state.BlockState
 */
package com.railwayteam.railways.mixin_interfaces;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.world.level.block.state.BlockState;

public interface IHasCustomOutline {
    public void customOutline(PoseStack var1, VertexConsumer var2, BlockState var3);

    public void matrixRotation(PoseStack var1, BlockState var2);

    default public void drawLine(VertexConsumer vb, PoseStack ms, double x1, double y1, double z1, double x2, double y2, double z2) {
        PoseStack.Pose transform = ms.m_85850_();
        float xDiff = (float)(x2 - x1);
        float yDiff = (float)(y2 - y1);
        float zDiff = (float)(z2 - z1);
        float length = Mth.m_14116_((float)(xDiff * xDiff + yDiff * yDiff + zDiff * zDiff));
        vb.m_252986_(transform.m_252922_(), (float)(x1 / 16.0), (float)(y1 / 16.0), (float)(z1 / 16.0)).m_85950_(0.0f, 0.0f, 0.0f, 0.4f).m_252939_(transform.m_252943_(), xDiff /= length, yDiff /= length, zDiff /= length).m_5752_();
        vb.m_252986_(transform.m_252922_(), (float)(x2 / 16.0), (float)(y2 / 16.0), (float)(z2 / 16.0)).m_85950_(0.0f, 0.0f, 0.0f, 0.4f).m_252939_(transform.m_252943_(), xDiff, yDiff, zDiff).m_5752_();
    }

    default public void drawLineWithAxisOffset(VertexConsumer vb, PoseStack ms, double x1, double y1, double z1, double x2, double y2, double z2, double offset, Direction.Axis axis) {
        switch (axis) {
            case X: {
                this.drawLine(vb, ms, x1 + offset, y1, z1, x2 + offset, y2, z2);
                break;
            }
            case Y: {
                this.drawLine(vb, ms, x1, y1 + offset, z1, x2, y2 + offset, z2);
                break;
            }
            case Z: {
                this.drawLine(vb, ms, x1, y1, z1 + offset, x2, y2, z2 + offset);
            }
        }
    }
}

