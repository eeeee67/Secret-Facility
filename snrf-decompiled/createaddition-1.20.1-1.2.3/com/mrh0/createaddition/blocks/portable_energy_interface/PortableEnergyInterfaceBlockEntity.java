/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.contraptions.Contraption
 *  com.simibubi.create.content.contraptions.actors.psi.PortableStorageInterfaceBlockEntity
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.level.block.entity.BlockEntityType
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraftforge.common.capabilities.Capability
 *  net.minecraftforge.common.capabilities.ForgeCapabilities
 *  net.minecraftforge.common.util.LazyOptional
 *  net.minecraftforge.energy.EnergyStorage
 *  net.minecraftforge.energy.IEnergyStorage
 *  org.jetbrains.annotations.NotNull
 */
package com.mrh0.createaddition.blocks.portable_energy_interface;

import com.mrh0.createaddition.CreateAddition;
import com.mrh0.createaddition.blocks.portable_energy_interface.PortableEnergyManager;
import com.mrh0.createaddition.compat.computercraft.Peripherals;
import com.mrh0.createaddition.compat.computercraft.PortableEnergyInterfacePeripheral;
import com.mrh0.createaddition.config.Config;
import com.simibubi.create.content.contraptions.Contraption;
import com.simibubi.create.content.contraptions.actors.psi.PortableStorageInterfaceBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.energy.EnergyStorage;
import net.minecraftforge.energy.IEnergyStorage;
import org.jetbrains.annotations.NotNull;

public class PortableEnergyInterfaceBlockEntity
extends PortableStorageInterfaceBlockEntity {
    protected LazyOptional<IEnergyStorage> capability = this.createEmptyHandler();
    protected LazyOptional<PortableEnergyInterfacePeripheral> peripheral;

    public PortableEnergyInterfaceBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
        if (CreateAddition.CC_ACTIVE) {
            this.peripheral = LazyOptional.of(() -> Peripherals.createPortableEnergyInterfacePeripheral(this));
        }
    }

    public void startTransferringTo(Contraption contraption, float distance) {
        LazyOptional<IEnergyStorage> oldcap = this.capability;
        this.capability = LazyOptional.of(() -> new InterfaceEnergyHandler(PortableEnergyManager.get(contraption)));
        oldcap.invalidate();
        super.startTransferringTo(contraption, distance);
    }

    protected void invalidateCapability() {
        this.capability.invalidate();
    }

    protected void stopTransferring() {
        LazyOptional<IEnergyStorage> oldcap = this.capability;
        this.capability = this.createEmptyHandler();
        oldcap.invalidate();
        super.stopTransferring();
    }

    private LazyOptional<IEnergyStorage> createEmptyHandler() {
        return LazyOptional.of(() -> new InterfaceEnergyHandler((IEnergyStorage)new EnergyStorage(0)));
    }

    @NotNull
    public <T> LazyOptional<T> getCapability(@NotNull Capability<T> cap, Direction side) {
        if (cap == ForgeCapabilities.ENERGY) {
            return this.capability.cast();
        }
        if (CreateAddition.CC_ACTIVE && Peripherals.isPeripheral(cap)) {
            return this.peripheral.cast();
        }
        return super.getCapability(cap, side);
    }

    public boolean isConnected() {
        int timeUnit = this.getTransferTimeout();
        return this.transferTimer >= 4 && this.transferTimer <= timeUnit + 4;
    }

    protected float getExtensionDistance(float partialTicks) {
        return (float)(Math.pow(this.connectionAnimation.getValue(partialTicks), 2.0) * (double)this.distance / 2.0);
    }

    protected float getConnectionDistance() {
        return this.distance;
    }

    protected Entity getConnectedEntity() {
        return this.connectedEntity;
    }

    protected int getTransferTimer() {
        return this.transferTimer;
    }

    public int getEnergy() {
        return this.capability.map(IEnergyStorage::getEnergyStored).orElse(-1);
    }

    public int getCapacity() {
        return this.capability.map(IEnergyStorage::getMaxEnergyStored).orElse(-1);
    }

    public class InterfaceEnergyHandler
    implements IEnergyStorage {
        private final IEnergyStorage wrapped;

        public InterfaceEnergyHandler(IEnergyStorage wrapped) {
            this.wrapped = wrapped;
        }

        public int receiveEnergy(int maxReceive, boolean simulate) {
            if (!PortableEnergyInterfaceBlockEntity.this.canTransfer()) {
                return 0;
            }
            maxReceive = Math.min(maxReceive, (Integer)Config.PEI_MAX_INPUT.get());
            if (this.wrapped == null) {
                return 0;
            }
            int received = this.wrapped.receiveEnergy(maxReceive, simulate);
            if (received != 0 && !simulate) {
                this.keepAlive();
            }
            return received;
        }

        public int extractEnergy(int maxExtract, boolean simulate) {
            if (!PortableEnergyInterfaceBlockEntity.this.canTransfer()) {
                return 0;
            }
            maxExtract = Math.min(maxExtract, (Integer)Config.PEI_MAX_OUTPUT.get());
            if (this.wrapped == null) {
                return 0;
            }
            int extracted = this.wrapped.extractEnergy(maxExtract, simulate);
            if (extracted != 0 && !simulate) {
                this.keepAlive();
            }
            return extracted;
        }

        public int getEnergyStored() {
            if (this.wrapped == null) {
                return 0;
            }
            return this.wrapped.getEnergyStored();
        }

        public int getMaxEnergyStored() {
            if (this.wrapped == null) {
                return 0;
            }
            return this.wrapped.getMaxEnergyStored();
        }

        public boolean canExtract() {
            return true;
        }

        public boolean canReceive() {
            return true;
        }

        public void keepAlive() {
            PortableEnergyInterfaceBlockEntity.this.onContentTransferred();
        }
    }
}

