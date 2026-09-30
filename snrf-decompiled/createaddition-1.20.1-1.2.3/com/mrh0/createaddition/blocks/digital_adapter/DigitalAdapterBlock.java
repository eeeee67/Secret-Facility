/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.equipment.wrench.IWrenchable
 *  com.simibubi.create.foundation.block.IBE
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.entity.BlockEntity
 *  net.minecraft.world.level.block.entity.BlockEntityType
 *  net.minecraft.world.level.block.state.BlockBehaviour$Properties
 *  net.minecraft.world.level.block.state.BlockState
 */
package com.mrh0.createaddition.blocks.digital_adapter;

import com.mrh0.createaddition.blocks.digital_adapter.DigitalAdapterBlockEntity;
import com.mrh0.createaddition.index.CABlockEntities;
import com.simibubi.create.content.equipment.wrench.IWrenchable;
import com.simibubi.create.foundation.block.IBE;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;

public class DigitalAdapterBlock
extends Block
implements IBE<DigitalAdapterBlockEntity>,
IWrenchable {
    public DigitalAdapterBlock(BlockBehaviour.Properties props) {
        super(props);
    }

    public Class<DigitalAdapterBlockEntity> getBlockEntityClass() {
        return DigitalAdapterBlockEntity.class;
    }

    public BlockEntityType<? extends DigitalAdapterBlockEntity> getBlockEntityType() {
        return (BlockEntityType)CABlockEntities.DIGITAL_ADAPTER.get();
    }

    public BlockEntity m_142194_(BlockPos pos, BlockState state) {
        return CABlockEntities.DIGITAL_ADAPTER.create(pos, state);
    }
}

