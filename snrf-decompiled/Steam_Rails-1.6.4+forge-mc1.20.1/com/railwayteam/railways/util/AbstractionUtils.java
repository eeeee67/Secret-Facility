/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.tterrag.registrate.util.entry.BlockEntry
 *  dev.architectury.injectables.annotations.ExpectPlatform
 *  dev.architectury.injectables.annotations.ExpectPlatform$Transformed
 *  net.minecraft.world.level.block.entity.BlockEntity
 *  net.minecraft.world.level.block.state.BlockState
 */
package com.railwayteam.railways.util;

import com.railwayteam.railways.util.forge.AbstractionUtilsImpl;
import com.tterrag.registrate.util.entry.BlockEntry;
import dev.architectury.injectables.annotations.ExpectPlatform;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class AbstractionUtils {
    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static BlockEntry<?> getFluidTankBlockEntry() {
        return AbstractionUtilsImpl.getFluidTankBlockEntry();
    }

    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static boolean isInstanceOfFuelTankBlockEntity(BlockEntity blockEntity) {
        return AbstractionUtilsImpl.isInstanceOfFuelTankBlockEntity(blockEntity);
    }

    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static BlockEntry<?> getPortableFuelInterfaceBlockEntry() {
        return AbstractionUtilsImpl.getPortableFuelInterfaceBlockEntry();
    }

    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static boolean portableFuelInterfaceBlockHasState(BlockState state) {
        return AbstractionUtilsImpl.portableFuelInterfaceBlockHasState(state);
    }
}

