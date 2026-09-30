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
 *  com.simibubi.create.foundation.utility.AngleHelper
 *  com.simibubi.create.foundation.utility.Iterate
 *  net.minecraft.core.Direction$Axis
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.block.state.properties.Property
 */
package com.railwayteam.railways.content.custom_bogeys.renderer.narrow;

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
import com.simibubi.create.foundation.utility.AngleHelper;
import com.simibubi.create.foundation.utility.Iterate;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;

public class NarrowDoubleScotchYokeBogeyRenderer
extends BogeyRenderer {
    public void initialiseContraptionModelData(MaterialManager materialManager, CarriageBogey carriageBogey) {
        this.createModelInstance(materialManager, new PartialModel[]{CRBlockPartials.NARROW_DOUBLE_SCOTCH_FRAME, CRBlockPartials.NARROW_DOUBLE_SCOTCH_PISTONS});
        this.createModelInstance(materialManager, CRBlockPartials.NARROW_SCOTCH_WHEELS, 2);
        this.createModelInstance(materialManager, CRBlockPartials.NARROW_SCOTCH_WHEEL_PINS, 2);
        this.createModelInstance(materialManager, (BlockState)AllBlocks.SHAFT.getDefaultState().m_61124_((Property)ShaftBlock.AXIS, (Comparable)Direction.Axis.Z), 2);
        this.createModelInstance(materialManager, (BlockState)AllBlocks.SHAFT.getDefaultState().m_61124_((Property)ShaftBlock.AXIS, (Comparable)Direction.Axis.X), 2);
    }

    public BogeySizes.BogeySize getSize() {
        return BogeySizes.LARGE;
    }

    public void render(CompoundTag bogeyData, float wheelAngle, PoseStack ms, int light, VertexConsumer vb, boolean inContraption) {
        boolean inInstancedContraption = vb == null;
        BogeyRenderer.BogeyModelData[] primaryShafts = this.getTransform((BlockState)AllBlocks.SHAFT.getDefaultState().m_61124_((Property)ShaftBlock.AXIS, (Comparable)Direction.Axis.Z), ms, inInstancedContraption, 2);
        for (int i : Iterate.zeroAndOne) {
            ((BogeyRenderer.BogeyModelData)((BogeyRenderer.BogeyModelData)((BogeyRenderer.BogeyModelData)primaryShafts[i].translate(-0.5, 0.0625, 0.4375 + (double)i * -1.875).centre()).rotateZ((double)wheelAngle)).unCentre()).render(ms, light, vb);
        }
        BogeyRenderer.BogeyModelData[] secondaryShafts = this.getTransform((BlockState)AllBlocks.SHAFT.getDefaultState().m_61124_((Property)ShaftBlock.AXIS, (Comparable)Direction.Axis.X), ms, inInstancedContraption, 2);
        for (int i : Iterate.zeroAndOne) {
            ((BogeyRenderer.BogeyModelData)((BogeyRenderer.BogeyModelData)((BogeyRenderer.BogeyModelData)secondaryShafts[i].translate(-0.5, 0.375, 1.125 + (double)i * -3.25).centre()).rotateX((double)wheelAngle)).unCentre()).render(ms, light, vb);
        }
        this.getTransform(CRBlockPartials.NARROW_DOUBLE_SCOTCH_FRAME, ms, inInstancedContraption).translate(0.0, 0.3125, 0.0).render(ms, light, vb);
        this.getTransform(CRBlockPartials.NARROW_DOUBLE_SCOTCH_PISTONS, ms, inInstancedContraption).translate(0.0, 0.875, 0.25 * Math.sin(AngleHelper.rad((double)wheelAngle))).render(ms, light, vb);
        BogeyRenderer.BogeyModelData[] wheels = this.getTransform(CRBlockPartials.NARROW_SCOTCH_WHEELS, ms, inInstancedContraption, 2);
        BogeyRenderer.BogeyModelData[] pins = this.getTransform(CRBlockPartials.NARROW_SCOTCH_WHEEL_PINS, ms, inInstancedContraption, 2);
        for (int side : Iterate.positiveAndNegative) {
            if (!inInstancedContraption) {
                ms.m_85836_();
            }
            ((BogeyRenderer.BogeyModelData)wheels[(side + 1) / 2].translate(0.0, 0.875, (double)side * 0.75).rotateX((double)wheelAngle)).translate(0.0, 0.0, 0.0).render(ms, light, vb);
            ((BogeyRenderer.BogeyModelData)((BogeyRenderer.BogeyModelData)pins[(side + 1) / 2].translate(0.0, 0.875, (double)side * 0.75).rotateX((double)wheelAngle)).translate(0.0, 0.25, 0.0).rotateX((double)(-wheelAngle))).render(ms, light, vb);
            if (inInstancedContraption) continue;
            ms.m_85849_();
        }
    }
}

