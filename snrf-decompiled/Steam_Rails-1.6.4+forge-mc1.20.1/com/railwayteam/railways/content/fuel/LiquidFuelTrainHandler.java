/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.foundation.fluid.CombinedTankWrapper
 *  dev.architectury.injectables.annotations.ExpectPlatform
 *  dev.architectury.injectables.annotations.ExpectPlatform$Transformed
 *  net.minecraft.world.level.material.Fluid
 */
package com.railwayteam.railways.content.fuel;

import com.railwayteam.railways.config.CRConfigs;
import com.railwayteam.railways.content.fuel.LiquidFuelManager;
import com.railwayteam.railways.content.fuel.LiquidFuelType;
import com.railwayteam.railways.content.fuel.forge.LiquidFuelTrainHandlerImpl;
import com.railwayteam.railways.multiloader.PlatformAbstractionHelper;
import com.railwayteam.railways.util.FluidUtils;
import com.simibubi.create.foundation.fluid.CombinedTankWrapper;
import dev.architectury.injectables.annotations.ExpectPlatform;
import net.minecraft.world.level.material.Fluid;

public class LiquidFuelTrainHandler {
    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static int handleFuelDraining(CombinedTankWrapper fuelFluids) {
        return LiquidFuelTrainHandlerImpl.handleFuelDraining(fuelFluids);
    }

    public static int handleFuelChecking(Object o) {
        int burnTime;
        Fluid fluid = FluidUtils.getFluid(o);
        LiquidFuelType fuelType = LiquidFuelTrainHandler.getType(fluid);
        if (fuelType != null) {
            burnTime = fuelType.getInvalid() ? 0 : fuelType.getFuelTicks();
        } else {
            int bucketBurnTime = PlatformAbstractionHelper.getBurnTime(fluid.m_6859_());
            burnTime = bucketBurnTime / 10 / 4;
        }
        return burnTime;
    }

    public static boolean isFuel(Fluid fluid) {
        if (((Boolean)CRConfigs.server().realism.realisticFuelTanks.get()).booleanValue()) {
            LiquidFuelType fuelType = LiquidFuelTrainHandler.getType(fluid);
            if (fuelType != null) {
                return true;
            }
            return PlatformAbstractionHelper.getBurnTime(fluid.m_6859_()) > 0;
        }
        return true;
    }

    public static LiquidFuelType getType(Fluid fluid) {
        LiquidFuelType fuelType = LiquidFuelManager.isInTag(fluid);
        if (fuelType == null) {
            fuelType = LiquidFuelManager.getTypeForFluid(fluid);
        }
        return fuelType;
    }
}

