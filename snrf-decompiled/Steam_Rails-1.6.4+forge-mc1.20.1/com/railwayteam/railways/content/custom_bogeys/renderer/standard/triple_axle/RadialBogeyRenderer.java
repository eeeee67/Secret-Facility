/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.jozufozu.flywheel.api.MaterialManager
 *  com.jozufozu.flywheel.core.PartialModel
 *  com.mojang.blaze3d.vertex.PoseStack
 *  com.mojang.blaze3d.vertex.VertexConsumer
 *  com.simibubi.create.content.trains.bogey.BogeyRenderer
 *  com.simibubi.create.content.trains.bogey.BogeyRenderer$BogeyModelData
 *  com.simibubi.create.content.trains.bogey.BogeySizes
 *  com.simibubi.create.content.trains.bogey.BogeySizes$BogeySize
 *  com.simibubi.create.content.trains.entity.CarriageBogey
 *  net.minecraft.nbt.CompoundTag
 */
package com.railwayteam.railways.content.custom_bogeys.renderer.standard.triple_axle;

import com.jozufozu.flywheel.api.MaterialManager;
import com.jozufozu.flywheel.core.PartialModel;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.railwayteam.railways.registry.CRBlockPartials;
import com.simibubi.create.content.trains.bogey.BogeyRenderer;
import com.simibubi.create.content.trains.bogey.BogeySizes;
import com.simibubi.create.content.trains.entity.CarriageBogey;
import net.minecraft.nbt.CompoundTag;

public class RadialBogeyRenderer
extends BogeyRenderer {
    public void initialiseContraptionModelData(MaterialManager materialManager, CarriageBogey carriageBogey) {
        this.createModelInstance(materialManager, CRBlockPartials.CR_BOGEY_WHEELS, 3);
        this.createModelInstance(materialManager, new PartialModel[]{CRBlockPartials.RADIAL_FRAME});
    }

    public BogeySizes.BogeySize getSize() {
        return BogeySizes.SMALL;
    }

    public void render(CompoundTag bogeyData, float wheelAngle, PoseStack ms, int light, VertexConsumer vb, boolean inContraption) {
        boolean inInstancedContraption = vb == null;
        this.getTransform(CRBlockPartials.RADIAL_FRAME, ms, inInstancedContraption).translate(0.0, 0.3125, 0.0).render(ms, light, vb);
        BogeyRenderer.BogeyModelData[] wheels = this.getTransform(CRBlockPartials.CR_BOGEY_WHEELS, ms, inInstancedContraption, 3);
        for (int side = -1; side < 2; ++side) {
            if (!inInstancedContraption) {
                ms.m_85836_();
            }
            BogeyRenderer.BogeyModelData wheel = wheels[side + 1];
            ((BogeyRenderer.BogeyModelData)wheel.translate(0.0, 0.75, (double)side * 1.5).rotateX((double)wheelAngle)).translate(0.0, -0.4375, 0.0).render(ms, light, vb);
            if (inInstancedContraption) continue;
            ms.m_85849_();
        }
    }
}

