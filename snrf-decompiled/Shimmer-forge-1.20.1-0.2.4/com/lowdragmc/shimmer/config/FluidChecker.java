/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.Pair
 *  net.minecraft.core.registries.BuiltInRegistries
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.level.material.Fluid
 */
package com.lowdragmc.shimmer.config;

import com.lowdragmc.shimmer.ShimmerConstants;
import com.lowdragmc.shimmer.config.Check;
import it.unimi.dsi.fastutil.Pair;
import java.util.Objects;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.material.Fluid;

interface FluidChecker
extends Check {
    public String getFluidName();

    default public Pair<ResourceLocation, Fluid> fluid() {
        String fluidName = this.getFluidName();
        Objects.requireNonNull(fluidName);
        if (!ResourceLocation.m_135830_((String)fluidName)) {
            ShimmerConstants.LOGGER.error("invalid fluid name " + fluidName + " form" + this.getConfigSource());
            return null;
        }
        ResourceLocation fluidLocation = new ResourceLocation(fluidName);
        if (!BuiltInRegistries.f_257020_.m_7804_(fluidLocation)) {
            ShimmerConstants.LOGGER.error("can't find fluid " + fluidLocation + " from" + this.getConfigSource());
            return Pair.of((Object)fluidLocation, null);
        }
        Fluid fluid = (Fluid)BuiltInRegistries.f_257020_.m_7745_(fluidLocation);
        return Pair.of((Object)fluidLocation, (Object)fluid);
    }
}

