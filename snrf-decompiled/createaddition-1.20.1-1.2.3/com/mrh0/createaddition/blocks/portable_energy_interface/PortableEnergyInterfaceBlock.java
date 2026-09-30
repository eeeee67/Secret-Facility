/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.AllShapes
 *  com.simibubi.create.content.contraptions.actors.psi.PortableStorageInterfaceBlockEntity
 *  com.simibubi.create.foundation.block.IBE
 *  com.simibubi.create.foundation.block.WrenchableDirectionalBlock
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.world.item.context.BlockPlaceContext
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.entity.BlockEntity
 *  net.minecraft.world.level.block.entity.BlockEntityType
 *  net.minecraft.world.level.block.state.BlockBehaviour$Properties
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.block.state.properties.Property
 *  net.minecraft.world.phys.shapes.CollisionContext
 *  net.minecraft.world.phys.shapes.VoxelShape
 */
package com.mrh0.createaddition.blocks.portable_energy_interface;

import com.mrh0.createaddition.blocks.portable_energy_interface.PortableEnergyInterfaceBlockEntity;
import com.mrh0.createaddition.index.CABlockEntities;
import com.simibubi.create.AllShapes;
import com.simibubi.create.content.contraptions.actors.psi.PortableStorageInterfaceBlockEntity;
import com.simibubi.create.foundation.block.IBE;
import com.simibubi.create.foundation.block.WrenchableDirectionalBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class PortableEnergyInterfaceBlock
extends WrenchableDirectionalBlock
implements IBE<PortableEnergyInterfaceBlockEntity> {
    public PortableEnergyInterfaceBlock(BlockBehaviour.Properties properties) {
        super(properties);
    }

    public void m_6861_(BlockState state, Level world, BlockPos pos, Block p_220069_4_, BlockPos p_220069_5_, boolean p_220069_6_) {
        this.withBlockEntityDo((BlockGetter)world, pos, PortableStorageInterfaceBlockEntity::neighbourChanged);
    }

    public BlockState m_5573_(BlockPlaceContext context) {
        Direction direction = context.m_7820_();
        if (context.m_43723_() != null && context.m_43723_().m_20161_()) {
            direction = direction.m_122424_();
        }
        return (BlockState)this.m_49966_().m_61124_((Property)f_52588_, (Comparable)direction.m_122424_());
    }

    public VoxelShape m_5940_(BlockState state, BlockGetter worldIn, BlockPos pos, CollisionContext context) {
        return AllShapes.PORTABLE_STORAGE_INTERFACE.get((Direction)state.m_61143_((Property)f_52588_));
    }

    public boolean m_7278_(BlockState state) {
        return true;
    }

    public int m_6782_(BlockState blockState, Level worldIn, BlockPos pos) {
        return this.getBlockEntityOptional((BlockGetter)worldIn, pos).map(te -> te.isConnected() ? 15 : 0).orElse(0);
    }

    public Class<PortableEnergyInterfaceBlockEntity> getBlockEntityClass() {
        return PortableEnergyInterfaceBlockEntity.class;
    }

    public BlockEntityType<? extends PortableEnergyInterfaceBlockEntity> getBlockEntityType() {
        return (BlockEntityType)CABlockEntities.PORTABLE_ENERGY_INTERFACE.get();
    }

    public BlockEntity m_142194_(BlockPos pos, BlockState state) {
        return CABlockEntities.PORTABLE_ENERGY_INTERFACE.create(pos, state);
    }
}

