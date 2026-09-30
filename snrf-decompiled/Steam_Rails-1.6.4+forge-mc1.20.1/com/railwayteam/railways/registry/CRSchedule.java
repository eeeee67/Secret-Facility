/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.trains.schedule.Schedule
 *  com.simibubi.create.content.trains.schedule.condition.ScheduleWaitCondition
 *  com.simibubi.create.content.trains.schedule.destination.ScheduleInstruction
 *  com.simibubi.create.foundation.utility.Pair
 */
package com.railwayteam.railways.registry;

import com.railwayteam.railways.Railways;
import com.railwayteam.railways.content.schedule.RedstoneLinkInstruction;
import com.railwayteam.railways.content.schedule.StationLoadedCondition;
import com.railwayteam.railways.content.schedule.WaypointDestinationInstruction;
import com.simibubi.create.content.trains.schedule.Schedule;
import com.simibubi.create.content.trains.schedule.condition.ScheduleWaitCondition;
import com.simibubi.create.content.trains.schedule.destination.ScheduleInstruction;
import com.simibubi.create.foundation.utility.Pair;
import java.util.function.Supplier;

public class CRSchedule {
    private static void registerInstruction(String name, Supplier<? extends ScheduleInstruction> factory) {
        Schedule.INSTRUCTION_TYPES.add(Pair.of((Object)Railways.asResource(name), factory));
    }

    private static void registerCondition(String name, Supplier<? extends ScheduleWaitCondition> factory) {
        Schedule.CONDITION_TYPES.add(Pair.of((Object)Railways.asResource(name), factory));
    }

    public static void register() {
    }

    static {
        CRSchedule.registerInstruction("redstone_link", RedstoneLinkInstruction::new);
        CRSchedule.registerInstruction("waypoint_destination", WaypointDestinationInstruction::new);
        CRSchedule.registerCondition("loaded", StationLoadedCondition::new);
    }
}

