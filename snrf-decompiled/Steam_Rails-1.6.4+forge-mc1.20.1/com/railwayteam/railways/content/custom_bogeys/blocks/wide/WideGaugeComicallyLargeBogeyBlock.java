/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.trains.bogey.BogeySizes
 *  com.simibubi.create.content.trains.bogey.BogeySizes$BogeySize
 *  com.simibubi.create.content.trains.bogey.BogeyStyle
 *  net.minecraft.world.level.block.state.BlockBehaviour$Properties
 *  net.minecraft.world.phys.Vec3
 */
package com.railwayteam.railways.content.custom_bogeys.blocks.wide;

import com.railwayteam.railways.content.custom_bogeys.blocks.wide.WideGaugeBogeyBlock;
import com.railwayteam.railways.registry.CRBogeyStyles;
import com.simibubi.create.content.trains.bogey.BogeySizes;
import com.simibubi.create.content.trains.bogey.BogeyStyle;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.phys.Vec3;

public class WideGaugeComicallyLargeBogeyBlock
extends WideGaugeBogeyBlock {
    public WideGaugeComicallyLargeBogeyBlock(BlockBehaviour.Properties props) {
        this(props, CRBogeyStyles.WIDE_COMICALLY_LARGE, BogeySizes.LARGE);
    }

    protected WideGaugeComicallyLargeBogeyBlock(BlockBehaviour.Properties props, BogeyStyle style, BogeySizes.BogeySize size) {
        super(props, style, size);
    }

    @Override
    public Vec3 getConnectorAnchorOffset() {
        return new Vec3(0.0, 0.21875, 1.125);
    }

    @Override
    public double getWheelRadius() {
        return 1.40625;
    }
}

