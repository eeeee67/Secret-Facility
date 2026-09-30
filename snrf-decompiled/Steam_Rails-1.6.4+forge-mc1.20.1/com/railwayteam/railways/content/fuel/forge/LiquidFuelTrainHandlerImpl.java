/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.foundation.fluid.CombinedTankWrapper
 *  net.minecraftforge.fluids.FluidStack
 *  net.minecraftforge.fluids.capability.IFluidHandler$FluidAction
 */
package com.railwayteam.railways.content.fuel.forge;

import com.railwayteam.railways.content.fuel.LiquidFuelTrainHandler;
import com.simibubi.create.foundation.fluid.CombinedTankWrapper;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.IFluidHandler;

public class LiquidFuelTrainHandlerImpl {
    public static int handleFuelDraining(CombinedTankWrapper fuelFluids) {
        for (int tanks = 0; tanks < fuelFluids.getTanks(); ++tanks) {
            int burnTime;
            FluidStack fluidStack = fuelFluids.drain(100, IFluidHandler.FluidAction.SIMULATE);
            if (fluidStack.getAmount() != 100 || (burnTime = LiquidFuelTrainHandler.handleFuelChecking(fluidStack)) <= 0) continue;
            fuelFluids.drain(100, IFluidHandler.FluidAction.EXECUTE);
            return burnTime;
        }
        return 0;
    }
}

