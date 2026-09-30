/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.trains.bogey.BogeySizes
 *  net.minecraft.world.level.block.state.BlockBehaviour$Properties
 *  net.minecraft.world.phys.Vec3
 */
package com.railwayteam.railways.content.custom_bogeys.blocks.standard.medium;

import com.railwayteam.railways.content.custom_bogeys.blocks.base.CRBogeyBlock;
import com.railwayteam.railways.registry.CRBogeyStyles;
import com.simibubi.create.content.trains.bogey.BogeySizes;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.phys.Vec3;

public class MediumQuadrupleWheelBogeyBlock
extends CRBogeyBlock {
    public MediumQuadrupleWheelBogeyBlock(BlockBehaviour.Properties props) {
        super(props, CRBogeyStyles.MEDIUM_QUADRUPLE_WHEEL, BogeySizes.SMALL);
    }

    @Override
    public Vec3 getConnectorAnchorOffset() {
        return new Vec3(0.0, 0.21875, 2.25);
    }

    @Override
    public double getWheelPointSpacing() {
        return 4.0;
    }
}

