/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.trains.bogey.BogeySizes$BogeySize
 *  com.simibubi.create.content.trains.bogey.BogeyStyle
 *  net.minecraft.world.level.block.state.BlockBehaviour$Properties
 */
package com.railwayteam.railways.content.custom_bogeys.blocks.base.size;

import com.railwayteam.railways.content.custom_bogeys.blocks.base.CRBogeyBlock;
import com.simibubi.create.content.trains.bogey.BogeySizes;
import com.simibubi.create.content.trains.bogey.BogeyStyle;
import net.minecraft.world.level.block.state.BlockBehaviour;

public class LargeBogeyBlock
extends CRBogeyBlock {
    protected LargeBogeyBlock(BlockBehaviour.Properties props, BogeyStyle defaultStyle, BogeySizes.BogeySize size) {
        super(props, defaultStyle, size);
    }

    @Override
    public double getWheelRadius() {
        return 0.78125;
    }
}

