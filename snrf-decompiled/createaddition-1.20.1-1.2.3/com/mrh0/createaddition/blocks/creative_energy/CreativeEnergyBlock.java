/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.logistics.crate.CrateBlock
 *  com.simibubi.create.foundation.block.IBE
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.entity.BlockEntity
 *  net.minecraft.world.level.block.entity.BlockEntityType
 *  net.minecraft.world.level.block.state.BlockBehaviour$Properties
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.phys.shapes.CollisionContext
 *  net.minecraft.world.phys.shapes.VoxelShape
 */
package com.mrh0.createaddition.blocks.creative_energy;

import com.mrh0.createaddition.blocks.creative_energy.CreativeEnergyBlockEntity;
import com.mrh0.createaddition.index.CABlockEntities;
import com.mrh0.createaddition.shapes.CAShapes;
import com.simibubi.create.content.logistics.crate.CrateBlock;
import com.simibubi.create.foundation.block.IBE;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class CreativeEnergyBlock
extends CrateBlock
implements IBE<CreativeEnergyBlockEntity> {
    public static final VoxelShape CREATIVE_ENERGY_SHAPE = CAShapes.shape(1.0, 0.0, 1.0, 15.0, 16.0, 15.0).add(0.0, 2.0, 0.0, 16.0, 14.0, 16.0).build();

    public CreativeEnergyBlock(BlockBehaviour.Properties props) {
        super(props);
    }

    public VoxelShape m_5940_(BlockState state, BlockGetter worldIn, BlockPos pos, CollisionContext context) {
        return CREATIVE_ENERGY_SHAPE;
    }

    public Class<CreativeEnergyBlockEntity> getBlockEntityClass() {
        return CreativeEnergyBlockEntity.class;
    }

    public BlockEntityType<? extends CreativeEnergyBlockEntity> getBlockEntityType() {
        return (BlockEntityType)CABlockEntities.CREATIVE_ENERGY.get();
    }

    public void m_6861_(BlockState state, Level worldIn, BlockPos pos, Block blockIn, BlockPos fromPos, boolean isMoving) {
        BlockEntity tileentity;
        BlockEntity blockEntity = tileentity = state.m_155947_() ? worldIn.m_7702_(pos) : null;
        if (tileentity != null && tileentity instanceof CreativeEnergyBlockEntity) {
            ((CreativeEnergyBlockEntity)tileentity).updateCache();
        }
    }

    public BlockEntity m_142194_(BlockPos pos, BlockState state) {
        return CABlockEntities.CREATIVE_ENERGY.create(pos, state);
    }
}

