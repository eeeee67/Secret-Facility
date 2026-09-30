/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.trains.entity.Train
 *  com.simibubi.create.content.trains.schedule.condition.ScheduleWaitCondition
 *  com.simibubi.create.content.trains.station.GlobalStation
 *  com.simibubi.create.foundation.utility.Components
 *  com.simibubi.create.foundation.utility.Pair
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.network.chat.Component
 *  net.minecraft.network.chat.MutableComponent
 *  net.minecraft.resources.ResourceKey
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.server.MinecraftServer
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.Level
 */
package com.railwayteam.railways.content.schedule;

import com.railwayteam.railways.Railways;
import com.simibubi.create.content.trains.entity.Train;
import com.simibubi.create.content.trains.schedule.condition.ScheduleWaitCondition;
import com.simibubi.create.content.trains.station.GlobalStation;
import com.simibubi.create.foundation.utility.Components;
import com.simibubi.create.foundation.utility.Pair;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class StationLoadedCondition
extends ScheduleWaitCondition {
    public Pair<ItemStack, Component> getSummary() {
        return Pair.of((Object)ItemStack.f_41583_, (Object)Components.translatable((String)"railways.schedule.condition.loaded"));
    }

    public boolean tickCompletion(Level level, Train train, CompoundTag context) {
        GlobalStation currentStation = train.getCurrentStation();
        if (currentStation == null) {
            return false;
        }
        ResourceKey stationDim = currentStation.getBlockEntityDimension();
        MinecraftServer server = level.m_7654_();
        if (server == null) {
            return false;
        }
        ServerLevel stationLevel = server.m_129880_(stationDim);
        if (stationLevel == null) {
            return false;
        }
        return stationLevel.m_143340_(currentStation.getBlockEntityPos());
    }

    protected void writeAdditional(CompoundTag tag) {
    }

    protected void readAdditional(CompoundTag tag) {
    }

    public ResourceLocation getId() {
        return Railways.asResource("loaded");
    }

    public MutableComponent getWaitingStatus(Level level, Train train, CompoundTag tag) {
        return Components.translatable((String)"railways.schedule.condition.unloaded.status");
    }
}

