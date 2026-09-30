/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.item.ItemStack
 *  net.minecraftforge.energy.IEnergyStorage
 */
package snownee.lightingwand.forge;

import net.minecraft.world.item.ItemStack;
import net.minecraftforge.energy.IEnergyStorage;
import snownee.lightingwand.CommonConfig;

public class EnergyRepair
implements IEnergyStorage {
    protected ItemStack container;

    public EnergyRepair(ItemStack container) {
        this.container = container;
    }

    public int receiveEnergy(int maxReceive, boolean simulate) {
        if (this.container.m_41619_() || !this.container.m_41768_() || maxReceive < CommonConfig.energyPerUse) {
            return 0;
        }
        if (!simulate) {
            this.container.m_41721_(this.container.m_41773_() - 1);
        }
        return CommonConfig.energyPerUse;
    }

    public int extractEnergy(int maxExtract, boolean simulate) {
        return 0;
    }

    public int getEnergyStored() {
        return Math.max((this.container.m_41776_() - this.container.m_41773_()) * CommonConfig.energyPerUse, 0);
    }

    public int getMaxEnergyStored() {
        return this.container.m_41776_() * CommonConfig.energyPerUse;
    }

    public boolean canExtract() {
        return false;
    }

    public boolean canReceive() {
        return true;
    }
}

