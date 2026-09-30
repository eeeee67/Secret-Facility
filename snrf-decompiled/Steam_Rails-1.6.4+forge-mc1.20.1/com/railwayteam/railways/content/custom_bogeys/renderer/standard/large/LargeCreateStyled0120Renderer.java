/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.jozufozu.flywheel.api.MaterialManager
 *  com.jozufozu.flywheel.core.PartialModel
 *  com.mojang.blaze3d.vertex.PoseStack
 *  com.mojang.blaze3d.vertex.VertexConsumer
 *  com.simibubi.create.AllBlocks
 *  com.simibubi.create.AllPartialModels
 *  com.simibubi.create.content.kinetics.simpleRelays.ShaftBlock
 *  com.simibubi.create.content.trains.bogey.BogeyRenderer
 *  com.simibubi.create.content.trains.bogey.BogeyRenderer$BogeyModelData
 *  com.simibubi.create.content.trains.bogey.BogeySizes
 *  com.simibubi.create.content.trains.bogey.BogeySizes$BogeySize
 *  com.simibubi.create.content.trains.entity.CarriageBogey
 *  com.simibubi.create.foundation.utility.AngleHelper
 *  com.simibubi.create.foundation.utility.Iterate
 *  net.minecraft.core.Direction$Axis
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.block.state.properties.Property
 */
package com.railwayteam.railways.content.custom_bogeys.renderer.standard.large;

import com.jozufozu.flywheel.api.MaterialManager;
import com.jozufozu.flywheel.core.PartialModel;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.railwayteam.railways.registry.CRBlockPartials;
import com.simibubi.create.AllBlocks;
import com.simibubi.create.AllPartialModels;
import com.simibubi.create.content.kinetics.simpleRelays.ShaftBlock;
import com.simibubi.create.content.trains.bogey.BogeyRenderer;
import com.simibubi.create.content.trains.bogey.BogeySizes;
import com.simibubi.create.content.trains.entity.CarriageBogey;
import com.simibubi.create.foundation.utility.AngleHelper;
import com.simibubi.create.foundation.utility.Iterate;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;

public class LargeCreateStyled0120Renderer
extends BogeyRenderer {
    public void initialiseContraptionModelData(MaterialManager materialManager, CarriageBogey carriageBogey) {
        this.createModelInstance(materialManager, new PartialModel[]{CRBlockPartials.LARGE_CREATE_STYLED_0_12_0_FRAME, CRBlockPartials.LARGE_CREATE_STYLED_0_12_0_PISTON});
        this.createModelInstance(materialManager, CRBlockPartials.LC_STYLE_FULL_BLIND_WHEELS, 2);
        this.createModelInstance(materialManager, CRBlockPartials.LC_STYLE_SEMI_BLIND_WHEELS, 2);
        this.createModelInstance(materialManager, AllPartialModels.LARGE_BOGEY_WHEELS, 2);
        this.createModelInstance(materialManager, AllPartialModels.BOGEY_PIN, 6);
        this.createModelInstance(materialManager, (BlockState)AllBlocks.SHAFT.getDefaultState().m_61124_((Property)ShaftBlock.AXIS, (Comparable)Direction.Axis.X), 2);
        this.createModelInstance(materialManager, (BlockState)AllBlocks.SHAFT.getDefaultState().m_61124_((Property)ShaftBlock.AXIS, (Comparable)Direction.Axis.Z), 6);
    }

    public BogeySizes.BogeySize getSize() {
        return BogeySizes.LARGE;
    }

    /*
     * WARNING - void declaration
     */
    public void render(CompoundTag bogeyData, float wheelAngle, PoseStack ms, int light, VertexConsumer vb, boolean inContraption) {
        void var14_23;
        boolean inInstancedContraption = vb == null;
        BogeyRenderer.BogeyModelData[] secondaryShafts = this.getTransform((BlockState)AllBlocks.SHAFT.getDefaultState().m_61124_((Property)ShaftBlock.AXIS, (Comparable)Direction.Axis.X), ms, inInstancedContraption, 2);
        BogeyRenderer.BogeyModelData[] middleShafts = this.getTransform((BlockState)AllBlocks.SHAFT.getDefaultState().m_61124_((Property)ShaftBlock.AXIS, (Comparable)Direction.Axis.Z), ms, inInstancedContraption, 6);
        for (int side : Iterate.positiveAndNegative) {
            BogeyRenderer.BogeyModelData bogeyModelData = secondaryShafts[(side + 1) / 2];
            ((BogeyRenderer.BogeyModelData)((BogeyRenderer.BogeyModelData)((BogeyRenderer.BogeyModelData)bogeyModelData.translate(-0.5, 0.25, -0.5 + (double)side * 5.364).centre()).rotateX((double)wheelAngle)).unCentre()).render(ms, light, vb);
        }
        for (int side = -3; side < 4; ++side) {
            if (side == 0) continue;
            int shaftNum = side > 0 ? side + 2 : side + 3;
            BogeyRenderer.BogeyModelData shaft = middleShafts[shaftNum];
            ((BogeyRenderer.BogeyModelData)((BogeyRenderer.BogeyModelData)((BogeyRenderer.BogeyModelData)shaft.translate(-0.5, 0.25, -0.5 + (double)side * -1.7).centre()).rotateZ((double)wheelAngle)).unCentre()).render(ms, light, vb);
        }
        this.getTransform(CRBlockPartials.LARGE_CREATE_STYLED_0_12_0_FRAME, ms, inInstancedContraption).render(ms, light, vb);
        this.getTransform(CRBlockPartials.LARGE_CREATE_STYLED_0_12_0_PISTON, ms, inInstancedContraption).translate(0.0, 0.0, 0.25 * Math.sin(AngleHelper.rad((double)wheelAngle))).render(ms, light, vb);
        BogeyRenderer.BogeyModelData[] fullBlindWheels = this.getTransform(CRBlockPartials.LC_STYLE_FULL_BLIND_WHEELS, ms, inInstancedContraption, 2);
        BogeyRenderer.BogeyModelData[] semiBlindWheels = this.getTransform(CRBlockPartials.LC_STYLE_SEMI_BLIND_WHEELS, ms, inInstancedContraption, 2);
        BogeyRenderer.BogeyModelData[] wheels = this.getTransform(AllPartialModels.LARGE_BOGEY_WHEELS, ms, inInstancedContraption, 2);
        BogeyRenderer.BogeyModelData[] pins = this.getTransform(AllPartialModels.BOGEY_PIN, ms, inInstancedContraption, 6);
        if (!inInstancedContraption) {
            ms.m_85836_();
        }
        for (int side : Iterate.positiveAndNegative) {
            BogeyRenderer.BogeyModelData fullBlindWheel = fullBlindWheels[(side + 1) / 2];
            ((BogeyRenderer.BogeyModelData)fullBlindWheel.translate(0.0, 1.0, (double)side * 0.8733).rotateX((double)wheelAngle)).translate(0.0, -1.0, 0.0).render(ms, light, vb);
            BogeyRenderer.BogeyModelData semiBlindWheel = semiBlindWheels[(side + 1) / 2];
            ((BogeyRenderer.BogeyModelData)semiBlindWheel.translate(0.0, 1.0, (double)side * 2.62).rotateX((double)wheelAngle)).translate(0.0, -1.0, 0.0).render(ms, light, vb);
            BogeyRenderer.BogeyModelData wheel = wheels[(side + 1) / 2];
            ((BogeyRenderer.BogeyModelData)wheel.translate(0.0, 1.0, (double)side * 4.3665).rotateX((double)wheelAngle)).render(ms, light, vb);
        }
        int n = -3;
        while (var14_23 < 3) {
            BogeyRenderer.BogeyModelData pin = pins[var14_23 + 3];
            ((BogeyRenderer.BogeyModelData)((BogeyRenderer.BogeyModelData)pin.translate(0.0, 1.0, (double)0.8733f + (double)var14_23 * 1.74657).rotateX((double)wheelAngle)).translate(0.0, 0.25, 0.0).rotateX((double)(-wheelAngle))).render(ms, light, vb);
            ++var14_23;
        }
        if (!inInstancedContraption) {
            ms.m_85849_();
        }
    }
}

