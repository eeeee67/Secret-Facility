/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.foundation.block.IBE
 *  com.simibubi.create.foundation.item.ItemHelper
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.item.context.BlockPlaceContext
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraftforge.common.capabilities.ForgeCapabilities
 */
package com.github.talrey.createdeco.forge;

import com.simibubi.create.foundation.block.IBE;
import com.simibubi.create.foundation.item.ItemHelper;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.common.capabilities.ForgeCapabilities;

public class LoaderUtilImpl {
    public static int getSignal(IBE<?> be, BlockState pState, Level pLevel, BlockPos pPos) {
        return be.getBlockEntityOptional((BlockGetter)pLevel, pPos).map(vte -> vte.getCapability(ForgeCapabilities.ITEM_HANDLER)).map(lo -> lo.map(ItemHelper::calcRedstoneFromInventory).orElse(0)).orElse(0);
    }

    public static boolean checkPlacingNbt(BlockPlaceContext ctx) {
        return true;
    }
}

