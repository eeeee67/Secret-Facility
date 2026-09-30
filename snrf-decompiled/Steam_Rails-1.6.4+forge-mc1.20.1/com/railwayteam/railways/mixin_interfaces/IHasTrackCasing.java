/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.trains.track.TrackBlock
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.block.SlabBlock
 *  net.minecraft.world.level.block.entity.BlockEntity
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.block.state.properties.Property
 *  org.jetbrains.annotations.Nullable
 */
package com.railwayteam.railways.mixin_interfaces;

import com.simibubi.create.content.trains.track.TrackBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import org.jetbrains.annotations.Nullable;

public interface IHasTrackCasing {
    @Nullable
    public SlabBlock getTrackCasing();

    public void setTrackCasing(@Nullable SlabBlock var1);

    default public boolean isAlternate() {
        return false;
    }

    default public void setAlternate(boolean alternate) {
    }

    @Nullable
    public static SlabBlock getTrackCasing(Level world, BlockPos pos) {
        BlockEntity blockEntity = world.m_7702_(pos);
        if (blockEntity instanceof IHasTrackCasing) {
            IHasTrackCasing te = (IHasTrackCasing)blockEntity;
            return te.getTrackCasing();
        }
        return null;
    }

    public static void setTrackCasing(Level world, BlockPos pos, @Nullable SlabBlock trackCasing) {
        BlockEntity blockEntity;
        BlockState state = world.m_8055_(pos);
        if (state.m_61138_((Property)TrackBlock.HAS_BE)) {
            world.m_46597_(pos, (BlockState)state.m_61124_((Property)TrackBlock.HAS_BE, (Comparable)Boolean.valueOf(true)));
        }
        if ((blockEntity = world.m_7702_(pos)) instanceof IHasTrackCasing) {
            IHasTrackCasing te = (IHasTrackCasing)blockEntity;
            te.setTrackCasing(trackCasing);
        }
    }

    public static boolean isAlternate(Level world, BlockPos pos) {
        BlockEntity blockEntity = world.m_7702_(pos);
        if (blockEntity instanceof IHasTrackCasing) {
            IHasTrackCasing te = (IHasTrackCasing)blockEntity;
            return te.isAlternate();
        }
        return false;
    }

    public static boolean setAlternateModel(Level world, BlockPos pos, boolean useAlternateModel) {
        BlockEntity blockEntity = world.m_7702_(pos);
        if (blockEntity instanceof IHasTrackCasing) {
            IHasTrackCasing te = (IHasTrackCasing)blockEntity;
            te.setAlternate(useAlternateModel);
            return true;
        }
        return false;
    }
}

