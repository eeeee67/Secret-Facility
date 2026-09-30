/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.level.block.entity.BlockEntity
 *  net.minecraft.world.level.material.Fluid
 *  net.minecraftforge.fluids.FluidStack
 */
package com.railwayteam.railways.util.forge;

import com.railwayteam.railways.content.fuel.tank.FuelTankBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.material.Fluid;
import net.minecraftforge.fluids.FluidStack;

public class FluidUtilsImpl {
    public static boolean canUseAsFuelStorage(BlockEntity be) {
        if (be instanceof FuelTankBlockEntity) {
            FuelTankBlockEntity fuelTankBlockEntity = (FuelTankBlockEntity)be;
            return fuelTankBlockEntity.isController();
        }
        return false;
    }

    public static Fluid getFluid(Object o) {
        if (!(o instanceof FluidStack)) {
            throw new IllegalArgumentException("FluidUtils#getFluid expected to get a FluidStack but got " + o.getClass().getName());
        }
        FluidStack fluidStack = (FluidStack)o;
        return fluidStack.getFluid();
    }
}

