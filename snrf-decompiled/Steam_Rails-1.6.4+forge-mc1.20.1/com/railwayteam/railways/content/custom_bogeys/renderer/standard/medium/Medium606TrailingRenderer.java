/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.jozufozu.flywheel.api.MaterialManager
 *  com.jozufozu.flywheel.core.PartialModel
 *  com.mojang.blaze3d.vertex.PoseStack
 *  com.mojang.blaze3d.vertex.VertexConsumer
 *  com.simibubi.create.AllBlocks
 *  com.simibubi.create.content.kinetics.simpleRelays.ShaftBlock
 *  com.simibubi.create.content.trains.bogey.BogeyRenderer
 *  com.simibubi.create.content.trains.bogey.BogeyRenderer$BogeyModelData
 *  com.simibubi.create.content.trains.bogey.BogeySizes
 *  com.simibubi.create.content.trains.bogey.BogeySizes$BogeySize
 *  com.simibubi.create.content.trains.entity.CarriageBogey
 *  com.simibubi.create.foundation.utility.Iterate
 *  net.minecraft.core.Direction$Axis
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.block.state.properties.Property
 */
package com.railwayteam.railways.content.custom_bogeys.renderer.standard.medium;

import com.jozufozu.flywheel.api.MaterialManager;
import com.jozufozu.flywheel.core.PartialModel;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.railwayteam.railways.registry.CRBlockPartials;
import com.simibubi.create.AllBlocks;
import com.simibubi.create.content.kinetics.simpleRelays.ShaftBlock;
import com.simibubi.create.content.trains.bogey.BogeyRenderer;
import com.simibubi.create.content.trains.bogey.BogeySizes;
import com.simibubi.create.content.trains.entity.CarriageBogey;
import com.simibubi.create.foundation.utility.Iterate;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;

public class Medium606TrailingRenderer
extends BogeyRenderer {
    public void initialiseContraptionModelData(MaterialManager materialManager, CarriageBogey carriageBogey) {
        this.createModelInstance(materialManager, CRBlockPartials.MEDIUM_SHARED_WHEELS, 3);
        this.createModelInstance(materialManager, new PartialModel[]{CRBlockPartials.MEDIUM_6_0_6_TRAILING_FRAME});
        this.createModelInstance(materialManager, (BlockState)AllBlocks.SHAFT.getDefaultState().m_61124_((Property)ShaftBlock.AXIS, (Comparable)Direction.Axis.Z), 2);
    }

    public BogeySizes.BogeySize getSize() {
        return BogeySizes.SMALL;
    }

    public void render(CompoundTag bogeyData, float wheelAngle, PoseStack ms, int light, VertexConsumer vb, boolean inContraption) {
        boolean inInstancedContraption = vb == null;
        BogeyRenderer.BogeyModelData[] secondaryShafts = this.getTransform((BlockState)AllBlocks.SHAFT.getDefaultState().m_61124_((Property)ShaftBlock.AXIS, (Comparable)Direction.Axis.Z), ms, inInstancedContraption, 2);
        for (int i : Iterate.zeroAndOne) {
            ((BogeyRenderer.BogeyModelData)((BogeyRenderer.BogeyModelData)((BogeyRenderer.BogeyModelData)secondaryShafts[i].translate(-0.5, (double)0.31f, (double)(0.5f + (float)(i * -2))).centre()).rotateZ((double)wheelAngle)).unCentre()).render(ms, light, vb);
        }
        this.getTransform(CRBlockPartials.MEDIUM_6_0_6_TRAILING_FRAME, ms, inInstancedContraption).render(ms, light, vb);
        BogeyRenderer.BogeyModelData[] wheels = this.getTransform(CRBlockPartials.MEDIUM_SHARED_WHEELS, ms, inInstancedContraption, 3);
        for (int side = -1; side < 2; ++side) {
            if (!inInstancedContraption) {
                ms.m_85836_();
            }
            BogeyRenderer.BogeyModelData wheel = wheels[side + 1];
            ((BogeyRenderer.BogeyModelData)wheel.translate(0.0, 0.8125, (double)side * 1.5).rotateX((double)wheelAngle)).translate(0.0, -0.8125, 0.0).render(ms, light, vb);
            if (inInstancedContraption) continue;
            ms.m_85849_();
        }
    }
}

