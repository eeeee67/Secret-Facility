/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.contraptions.behaviour.MovementBehaviour
 *  com.simibubi.create.content.contraptions.behaviour.MovementContext
 *  net.minecraft.nbt.CompoundTag
 */
package com.mrh0.createaddition.blocks.modular_accumulator;

import com.mrh0.createaddition.blocks.portable_energy_interface.PortableEnergyManager;
import com.simibubi.create.content.contraptions.behaviour.MovementBehaviour;
import com.simibubi.create.content.contraptions.behaviour.MovementContext;
import net.minecraft.nbt.CompoundTag;

public class ModularAccumulatorMovement
implements MovementBehaviour {
    public static final int TICK_DELAY = 20;

    public void tick(MovementContext context) {
        if (context.contraption.entity == null) {
            return;
        }
        if (context.world.f_46443_) {
            return;
        }
        TemporaryData data = (TemporaryData)context.temporaryData;
        if (data == null) {
            data = new TemporaryData();
            context.temporaryData = data;
            CompoundTag nbt = context.blockEntityData;
            data.controller = nbt.m_128441_("EnergyContent");
            data.tick = 20;
        }
        if (!data.controller) {
            return;
        }
        if (data.tick >= 20) {
            data.tick = 0;
            PortableEnergyManager.track(context);
        } else {
            ++data.tick;
        }
    }

    public void startMoving(MovementContext context) {
        if (context.contraption.entity == null) {
            return;
        }
        if (context.world.f_46443_) {
            return;
        }
        if (!context.blockEntityData.m_128441_("EnergyContent")) {
            return;
        }
        context.temporaryData = new TemporaryData(true);
        PortableEnergyManager.track(context);
    }

    public void stopMoving(MovementContext context) {
        if (context.contraption.entity == null) {
            return;
        }
        if (context.world.f_46443_) {
            return;
        }
        PortableEnergyManager.untrack(context);
    }

    public boolean renderAsNormalBlockEntity() {
        return true;
    }

    private static class TemporaryData {
        public boolean controller = false;
        private int tick = 0;

        public TemporaryData(boolean controller) {
            this.controller = controller;
        }

        public TemporaryData() {
        }
    }
}

