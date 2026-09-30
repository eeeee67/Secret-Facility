/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.ParametersAreNonnullByDefault
 *  net.minecraft.MethodsReturnNonnullByDefault
 *  net.minecraft.core.Direction
 *  net.minecraft.world.level.block.entity.BlockEntityType
 *  net.minecraft.world.level.block.state.BlockBehaviour$Properties
 *  net.minecraft.world.level.block.state.BlockState
 */
package com.railwayteam.railways.content.buffer;

import com.railwayteam.railways.content.buffer.TrackBufferBlock;
import com.railwayteam.railways.content.buffer.TrackBufferBlockEntity;
import com.railwayteam.railways.registry.CRBlockEntities;
import javax.annotation.ParametersAreNonnullByDefault;
import net.minecraft.MethodsReturnNonnullByDefault;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;

@ParametersAreNonnullByDefault
@MethodsReturnNonnullByDefault
public class WideTrackBufferBlock
extends TrackBufferBlock<TrackBufferBlockEntity> {
    public WideTrackBufferBlock(BlockBehaviour.Properties pProperties) {
        super(pProperties);
    }

    @Override
    public Class<TrackBufferBlockEntity> getBlockEntityClass() {
        return TrackBufferBlockEntity.class;
    }

    @Override
    public BlockEntityType<? extends TrackBufferBlockEntity> getBlockEntityType() {
        return (BlockEntityType)CRBlockEntities.TRACK_BUFFER.get();
    }

    @Override
    protected BlockState getCycledStyle(BlockState originalState, Direction targetedFace) {
        return originalState;
    }
}

