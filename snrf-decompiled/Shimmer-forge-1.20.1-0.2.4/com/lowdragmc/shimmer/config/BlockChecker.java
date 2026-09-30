/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.Pair
 *  net.minecraft.core.registries.BuiltInRegistries
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.level.block.Block
 */
package com.lowdragmc.shimmer.config;

import com.lowdragmc.shimmer.ShimmerConstants;
import com.lowdragmc.shimmer.config.Check;
import it.unimi.dsi.fastutil.Pair;
import java.util.Objects;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;

interface BlockChecker
extends Check {
    public String getBlockName();

    default public Pair<ResourceLocation, Block> block() {
        String blockName = this.getBlockName();
        Objects.requireNonNull(blockName);
        if (!ResourceLocation.m_135830_((String)blockName)) {
            ShimmerConstants.LOGGER.error("invalid block name " + blockName + " form" + this.getConfigSource());
            return null;
        }
        ResourceLocation blockLocation = new ResourceLocation(blockName);
        if (!BuiltInRegistries.f_256975_.m_7804_(blockLocation)) {
            ShimmerConstants.LOGGER.error("can't find block " + blockLocation + " from" + this.getConfigSource());
            return Pair.of((Object)blockLocation, null);
        }
        return Pair.of((Object)blockLocation, (Object)((Block)BuiltInRegistries.f_256975_.m_7745_(blockLocation)));
    }
}

