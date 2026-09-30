/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.ParametersAreNonnullByDefault
 *  net.minecraft.MethodsReturnNonnullByDefault
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.block.entity.BlockEntity
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.material.FluidState
 *  net.minecraft.world.level.material.Fluids
 *  org.jetbrains.annotations.Nullable
 */
package com.railwayteam.railways.util.client;

import java.util.HashMap;
import java.util.Map;
import javax.annotation.ParametersAreNonnullByDefault;
import net.minecraft.MethodsReturnNonnullByDefault;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import org.jetbrains.annotations.Nullable;

@ParametersAreNonnullByDefault
@MethodsReturnNonnullByDefault
public class OcclusionTestWorld
implements BlockGetter {
    private final Map<BlockPos, BlockState> blocks = new HashMap<BlockPos, BlockState>();

    public void setBlock(BlockPos pos, BlockState state) {
        this.blocks.put(pos.m_7949_(), state);
    }

    public void clear() {
        this.blocks.clear();
    }

    @Nullable
    public BlockEntity m_7702_(BlockPos pos) {
        return null;
    }

    public BlockState m_8055_(BlockPos pos) {
        return this.blocks.get(pos);
    }

    public FluidState m_6425_(BlockPos pos) {
        return Fluids.f_76191_.m_76145_();
    }

    public int m_141928_() {
        return 256;
    }

    public int m_141937_() {
        return 0;
    }
}

