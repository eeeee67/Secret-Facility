/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.LevelAccessor
 *  net.minecraft.world.level.block.SimpleWaterloggedBlock
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.block.state.properties.BlockStateProperties
 *  net.minecraft.world.level.block.state.properties.Property
 *  net.minecraft.world.level.material.Fluid
 *  net.minecraft.world.level.material.FluidState
 */
package snownee.kiwi.customization.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.SimpleWaterloggedBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;

public interface CheckedWaterloggedBlock
extends SimpleWaterloggedBlock {
    default public boolean m_6044_(BlockGetter pLevel, BlockPos pPos, BlockState pState, Fluid pFluid) {
        return pState.m_61138_((Property)BlockStateProperties.f_61362_) && super.m_6044_(pLevel, pPos, pState, pFluid);
    }

    default public boolean m_7361_(LevelAccessor pLevel, BlockPos pPos, BlockState pState, FluidState pFluidState) {
        return pState.m_61138_((Property)BlockStateProperties.f_61362_) && super.m_7361_(pLevel, pPos, pState, pFluidState);
    }

    default public ItemStack m_142598_(LevelAccessor pLevel, BlockPos pPos, BlockState pState) {
        if (!pState.m_61138_((Property)BlockStateProperties.f_61362_)) {
            return ItemStack.f_41583_;
        }
        return super.m_142598_(pLevel, pPos, pState);
    }
}

