/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dev.architectury.injectables.annotations.ExpectPlatform
 *  dev.architectury.injectables.annotations.ExpectPlatform$Transformed
 *  net.minecraft.world.level.block.entity.BlockEntity
 *  net.minecraft.world.level.material.Fluid
 */
package com.railwayteam.railways.util;

import com.railwayteam.railways.util.forge.FluidUtilsImpl;
import dev.architectury.injectables.annotations.ExpectPlatform;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.material.Fluid;

public class FluidUtils {
    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static boolean canUseAsFuelStorage(BlockEntity be) {
        return FluidUtilsImpl.canUseAsFuelStorage(be);
    }

    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static Fluid getFluid(Object o) {
        return FluidUtilsImpl.getFluid(o);
    }
}

