/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.vehicle.AbstractMinecart
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.state.BlockState
 *  org.jetbrains.annotations.NotNull
 */
package com.railwayteam.railways.content.minecarts;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.vehicle.AbstractMinecart;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;

public abstract class MinecartBlock
extends AbstractMinecart {
    protected BlockState content;

    public MinecartBlock(EntityType<?> type, Level level, Block content) {
        super(type, level);
        this.content = content.m_49966_();
    }

    public MinecartBlock(EntityType<?> type, Level level, double x, double y, double z, Block content) {
        super(type, level, x, y, z);
        this.content = content.m_49966_();
    }

    public BlockState m_38178_() {
        return this.content;
    }

    @NotNull
    protected Item m_213728_() {
        return this.content.m_60734_().m_5456_();
    }
}

