/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.block.entity.BlockEntity
 *  net.minecraftforge.common.capabilities.ForgeCapabilities
 *  net.minecraftforge.common.util.LazyOptional
 *  net.minecraftforge.energy.IEnergyStorage
 */
package com.mrh0.createaddition.energy;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.energy.IEnergyStorage;

public class CreativeEnergyStorage
implements IEnergyStorage {
    public int receiveEnergy(int maxReceive, boolean simulate) {
        return 0;
    }

    public int extractEnergy(int maxExtract, boolean simulate) {
        return maxExtract;
    }

    public int getEnergyStored() {
        return Integer.MAX_VALUE;
    }

    public int getMaxEnergyStored() {
        return Integer.MAX_VALUE;
    }

    public boolean canExtract() {
        return true;
    }

    public boolean canReceive() {
        return false;
    }

    public void outputToSide(Level world, BlockPos pos, Direction side) {
        BlockEntity te = world.m_7702_(pos.m_121945_(side));
        if (te == null) {
            return;
        }
        LazyOptional opt = te.getCapability(ForgeCapabilities.ENERGY, side.m_122424_());
        IEnergyStorage ies = (IEnergyStorage)opt.orElse(null);
        if (ies == null) {
            return;
        }
        ies.receiveEnergy(Integer.MAX_VALUE, false);
    }
}

