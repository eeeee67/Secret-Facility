/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.trains.schedule.Schedule
 *  com.simibubi.create.content.trains.schedule.condition.ScheduleWaitCondition
 *  com.simibubi.create.foundation.utility.Pair
 */
package com.mrh0.createaddition.trains.schedule;

import com.mrh0.createaddition.CreateAddition;
import com.mrh0.createaddition.trains.schedule.condition.EnergyThresholdCondition;
import com.simibubi.create.content.trains.schedule.Schedule;
import com.simibubi.create.content.trains.schedule.condition.ScheduleWaitCondition;
import com.simibubi.create.foundation.utility.Pair;
import java.util.function.Supplier;

public class CASchedule {
    private static void registerCondition(String name, Supplier<? extends ScheduleWaitCondition> factory) {
        Schedule.CONDITION_TYPES.add(Pair.of((Object)CreateAddition.asResource(name), factory));
    }

    public static void register() {
    }

    static {
        CASchedule.registerCondition("energy_threshold", EnergyThresholdCondition::new);
    }
}

