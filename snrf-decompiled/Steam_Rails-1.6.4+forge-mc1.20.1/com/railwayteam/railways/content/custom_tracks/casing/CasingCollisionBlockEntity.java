/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.foundation.blockEntity.SyncedBlockEntity
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.level.block.entity.BlockEntityType
 *  net.minecraft.world.level.block.state.BlockState
 */
package com.railwayteam.railways.content.custom_tracks.casing;

import com.simibubi.create.foundation.blockEntity.SyncedBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class CasingCollisionBlockEntity
extends SyncedBlockEntity {
    int keepAlive;

    public CasingCollisionBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    public void randomTick() {
        --this.keepAlive;
        if (this.keepAlive > 0 || this.f_58857_ == null) {
            return;
        }
        this.f_58857_.m_7471_(this.f_58858_, false);
    }

    public void keepAlive() {
        this.keepAlive = 3;
    }
}

