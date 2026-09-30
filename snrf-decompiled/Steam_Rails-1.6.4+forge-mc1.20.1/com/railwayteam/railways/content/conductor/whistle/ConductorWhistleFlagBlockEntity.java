/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.Create
 *  com.simibubi.create.content.contraptions.ITransformableBlockEntity
 *  com.simibubi.create.content.contraptions.StructureTransform
 *  com.simibubi.create.content.trains.entity.Train
 *  com.simibubi.create.content.trains.graph.EdgePointType
 *  com.simibubi.create.content.trains.schedule.Schedule
 *  com.simibubi.create.content.trains.schedule.ScheduleEntry
 *  com.simibubi.create.content.trains.schedule.destination.DestinationInstruction
 *  com.simibubi.create.content.trains.schedule.destination.ScheduleInstruction
 *  com.simibubi.create.content.trains.station.GlobalStation
 *  com.simibubi.create.content.trains.track.TrackTargetingBehaviour
 *  com.simibubi.create.foundation.blockEntity.SmartBlockEntity
 *  com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour
 *  net.minecraft.core.BlockPos
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.world.item.DyeColor
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraft.world.level.block.entity.BlockEntityType
 *  net.minecraft.world.level.block.state.BlockState
 */
package com.railwayteam.railways.content.conductor.whistle;

import com.railwayteam.railways.content.conductor.ConductorEntity;
import com.simibubi.create.Create;
import com.simibubi.create.content.contraptions.ITransformableBlockEntity;
import com.simibubi.create.content.contraptions.StructureTransform;
import com.simibubi.create.content.trains.entity.Train;
import com.simibubi.create.content.trains.graph.EdgePointType;
import com.simibubi.create.content.trains.schedule.Schedule;
import com.simibubi.create.content.trains.schedule.ScheduleEntry;
import com.simibubi.create.content.trains.schedule.destination.DestinationInstruction;
import com.simibubi.create.content.trains.schedule.destination.ScheduleInstruction;
import com.simibubi.create.content.trains.station.GlobalStation;
import com.simibubi.create.content.trains.track.TrackTargetingBehaviour;
import com.simibubi.create.foundation.blockEntity.SmartBlockEntity;
import com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class ConductorWhistleFlagBlockEntity
extends SmartBlockEntity
implements ITransformableBlockEntity {
    public TrackTargetingBehaviour<GlobalStation> station;
    private boolean tickedOnce = false;
    private DyeColor color = DyeColor.RED;

    public ConductorWhistleFlagBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
        this.setLazyTickRate(100);
    }

    protected String targetStationName() {
        return "<ConductorFlag>" + this.m_58899_().m_123344_();
    }

    DyeColor getColor() {
        return this.color;
    }

    public void lazyTick() {
        super.lazyTick();
        if (this.f_58857_.f_46443_) {
            return;
        }
        if (this.station.getEdgePoint() == null) {
            this.station.tick();
        }
        if (this.station.getEdgePoint() != null) {
            ((GlobalStation)this.station.getEdgePoint()).name = this.targetStationName();
        }
        if (this.tickedOnce) {
            boolean found = false;
            for (Train train : Create.RAILWAYS.trains.values()) {
                DestinationInstruction destInst;
                ScheduleInstruction scheduleInstruction;
                Schedule schedule = train.runtime == null ? null : train.runtime.getSchedule();
                if (schedule == null || schedule.entries.size() != 1 || !((scheduleInstruction = ((ScheduleEntry)schedule.entries.get((int)0)).instruction) instanceof DestinationInstruction) || (destInst = (DestinationInstruction)scheduleInstruction).getData() == null || !destInst.getData().m_128461_("Text").equals(this.targetStationName())) continue;
                if (!train.runtime.completed) {
                    found = true;
                    break;
                }
                train.runtime.discardSchedule();
            }
            if (!found) {
                this.f_58857_.m_7731_(this.m_58899_(), Blocks.f_50016_.m_49966_(), 3);
                return;
            }
        } else {
            this.tickedOnce = true;
        }
    }

    public void transform(StructureTransform transform) {
        this.station.transform(transform);
    }

    public void addBehaviours(List<BlockEntityBehaviour> behaviours) {
        this.station = new TrackTargetingBehaviour((SmartBlockEntity)this, EdgePointType.STATION);
        behaviours.add((BlockEntityBehaviour)this.station);
    }

    protected void write(CompoundTag tag, boolean clientPacket) {
        super.write(tag, clientPacket);
        tag.m_128344_("SelectedColor", ConductorEntity.idFrom(this.color));
    }

    protected void read(CompoundTag tag, boolean clientPacket) {
        super.read(tag, clientPacket);
        this.color = ConductorEntity.colorFrom(tag.m_128445_("SelectedColor"));
    }
}

