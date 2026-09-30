/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.network.chat.Component
 *  net.minecraft.network.chat.MutableComponent
 *  net.minecraft.util.StringRepresentable
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.block.entity.BlockEntity
 *  net.minecraftforge.common.capabilities.ForgeCapabilities
 *  net.minecraftforge.common.util.LazyOptional
 *  net.minecraftforge.energy.IEnergyStorage
 */
package com.mrh0.createaddition.blocks.connector.base;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.energy.IEnergyStorage;

public enum ConnectorMode implements StringRepresentable
{
    Push("push"),
    Pull("pull"),
    None("none"),
    Passive("passive");

    private String name;

    private ConnectorMode(String name) {
        this.name = name;
    }

    public String m_7912_() {
        return this.name;
    }

    public ConnectorMode getNext() {
        switch (this) {
            case None: {
                return Pull;
            }
            case Pull: {
                return Push;
            }
            case Push: {
                return None;
            }
        }
        return None;
    }

    public MutableComponent getTooltip() {
        switch (this) {
            case Passive: {
                return Component.m_237115_((String)"createaddition.tooltip.energy.passive");
            }
            case None: {
                return Component.m_237115_((String)"createaddition.tooltip.energy.none");
            }
            case Pull: {
                return Component.m_237115_((String)"createaddition.tooltip.energy.pull");
            }
            case Push: {
                return Component.m_237115_((String)"createaddition.tooltip.energy.push");
            }
        }
        return Component.m_237115_((String)"createaddition.tooltip.energy.none");
    }

    public boolean isActive() {
        return this == Push || this == Pull;
    }

    public static ConnectorMode test(Level level, BlockPos pos, Direction face) {
        BlockEntity be = level.m_7702_(pos);
        if (be == null) {
            return None;
        }
        LazyOptional optional = be.getCapability(ForgeCapabilities.ENERGY, face);
        if (!optional.isPresent()) {
            optional = be.getCapability(ForgeCapabilities.ENERGY);
        }
        if (!optional.isPresent()) {
            return None;
        }
        if (optional.orElse(null) == null) {
            return None;
        }
        IEnergyStorage e = (IEnergyStorage)optional.orElse(null);
        if (e.canExtract()) {
            return Pull;
        }
        if (e.canReceive()) {
            return Push;
        }
        return None;
    }
}

