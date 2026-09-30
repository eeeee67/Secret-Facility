/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.jozufozu.flywheel.core.PartialModel
 *  com.mojang.blaze3d.vertex.PoseStack
 *  com.mojang.blaze3d.vertex.VertexConsumer
 *  com.simibubi.create.AllPartialModels
 *  com.simibubi.create.content.trains.bogey.AbstractBogeyBlock
 *  com.simibubi.create.content.trains.bogey.StandardBogeyBlockEntity
 *  com.simibubi.create.foundation.render.CachedBufferer
 *  com.simibubi.create.foundation.render.SuperByteBuffer
 *  com.simibubi.create.foundation.utility.AngleHelper
 *  net.minecraft.client.renderer.MultiBufferSource
 *  net.minecraft.client.renderer.RenderType
 *  net.minecraft.core.Direction
 *  net.minecraft.core.Vec3i
 *  net.minecraft.util.Mth
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.phys.Vec3
 */
package com.railwayteam.railways.content.coupling;

import com.jozufozu.flywheel.core.PartialModel;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.simibubi.create.AllPartialModels;
import com.simibubi.create.content.trains.bogey.AbstractBogeyBlock;
import com.simibubi.create.content.trains.bogey.StandardBogeyBlockEntity;
import com.simibubi.create.foundation.render.CachedBufferer;
import com.simibubi.create.foundation.render.SuperByteBuffer;
import com.simibubi.create.foundation.utility.AngleHelper;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.minecraft.util.Mth;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

public final class VirtualCouplerRendering {
    private VirtualCouplerRendering() {
    }

    public static void renderCoupler(Direction direction, double couplingDistance, boolean front, float partialTicks, PoseStack ms, MultiBufferSource buffer, int light, int overlay, StandardBogeyBlockEntity te) {
        VertexConsumer vb = buffer.m_6299_(RenderType.m_110451_());
        BlockState air = Blocks.f_50016_.m_49966_();
        Block block = te.m_58900_().m_60734_();
        if (block instanceof AbstractBogeyBlock) {
            AbstractBogeyBlock bogeyBlock = (AbstractBogeyBlock)block;
            Vec3 anchor = bogeyBlock.getConnectorAnchorOffset(false).m_82542_(front ? -1.0 : 1.0, 1.0, front ? -1.0 : 1.0);
            Vec3 anchor2 = anchor.m_82549_(Vec3.m_82528_((Vec3i)direction.m_122436_()).m_82490_(couplingDistance));
            double diffX = anchor2.f_82479_ - anchor.f_82479_;
            double diffY = anchor2.f_82480_ - anchor.f_82480_;
            double diffZ = anchor2.f_82481_ - anchor.f_82481_;
            float yRot = AngleHelper.deg((double)Mth.m_14136_((double)diffZ, (double)diffX)) + 90.0f;
            float xRot = AngleHelper.deg((double)Math.atan2(diffY, Math.sqrt(diffX * diffX + diffZ * diffZ)));
            ms.m_85836_();
            ms.m_85836_();
            ms.m_85837_(anchor.f_82479_, anchor.f_82480_, anchor.f_82481_);
            ((SuperByteBuffer)((SuperByteBuffer)CachedBufferer.partial((PartialModel)AllPartialModels.TRAIN_COUPLING_HEAD, (BlockState)air).rotateY((double)(-yRot))).rotateX((double)xRot)).light(light).renderInto(ms, vb);
            float margin = 0.1875f;
            int couplingSegments = (int)Math.round(couplingDistance * 4.0);
            double stretch = 1.0;
            for (int j = 0; j < couplingSegments; ++j) {
                ((SuperByteBuffer)((SuperByteBuffer)CachedBufferer.partial((PartialModel)AllPartialModels.TRAIN_COUPLING_CABLE, (BlockState)air).rotateY((double)(-yRot + 180.0f))).rotateX((double)(-xRot))).translate(0.0, 0.0, (double)(margin + 0.125f)).scale(1.0f, 1.0f, (float)stretch).translate(0.0, 0.0, (double)((float)j / 4.0f)).light(light).renderInto(ms, vb);
            }
            ms.m_85849_();
            ms.m_85836_();
            ms.m_85837_(anchor2.f_82479_, anchor2.f_82480_, anchor2.f_82481_);
            ((SuperByteBuffer)((SuperByteBuffer)CachedBufferer.partial((PartialModel)AllPartialModels.TRAIN_COUPLING_HEAD, (BlockState)air).rotateY((double)(-yRot + 180.0f))).rotateX((double)(-xRot))).light(light).renderInto(ms, vb);
            ms.m_85849_();
            ms.m_85849_();
        }
    }
}

