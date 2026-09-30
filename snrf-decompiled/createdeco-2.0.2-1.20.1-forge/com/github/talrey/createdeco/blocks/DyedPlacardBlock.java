/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.decoration.placard.PlacardBlock
 *  com.simibubi.create.content.decoration.placard.PlacardBlockEntity
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.level.block.entity.BlockEntityType
 *  net.minecraft.world.level.block.state.BlockBehaviour$Properties
 *  net.minecraft.world.level.block.state.BlockState
 */
package com.github.talrey.createdeco.blocks;

import com.github.talrey.createdeco.BlockRegistry;
import com.simibubi.create.content.decoration.placard.PlacardBlock;
import com.simibubi.create.content.decoration.placard.PlacardBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;

public class DyedPlacardBlock
extends PlacardBlock {
    public DyedPlacardBlock(BlockBehaviour.Properties props) {
        super(props);
    }

    public BlockEntityType<? extends PlacardBlockEntity> getBlockEntityType() {
        return (BlockEntityType)BlockRegistry.PLACARD_ENTITIES.get();
    }

    public static class Entity
    extends PlacardBlockEntity {
        public Entity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
            super(type, pos, state);
        }
    }
}

