/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.api.connectivity.ConnectivityHandler
 *  com.simibubi.create.foundation.block.connected.HorizontalCTBehaviour
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.world.level.BlockAndTintGetter
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.block.state.BlockState
 */
package com.mrh0.createaddition.blocks.modular_accumulator;

import com.mrh0.createaddition.index.CASpriteShifts;
import com.simibubi.create.api.connectivity.ConnectivityHandler;
import com.simibubi.create.foundation.block.connected.HorizontalCTBehaviour;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;

public class ModularAccumulatorCTBehaviour
extends HorizontalCTBehaviour {
    public ModularAccumulatorCTBehaviour() {
        super(CASpriteShifts.ACCUMULATOR, CASpriteShifts.ACCUMULATOR_TOP);
    }

    public boolean connectsTo(BlockState state, BlockState other, BlockAndTintGetter reader, BlockPos pos, BlockPos otherPos, Direction face) {
        return state.m_60734_() == other.m_60734_() && ConnectivityHandler.isConnected((BlockGetter)reader, (BlockPos)pos, (BlockPos)otherPos);
    }
}

