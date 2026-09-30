/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.trains.schedule.ScheduleRuntime
 *  com.simibubi.create.content.trains.station.GlobalStation
 */
package com.railwayteam.railways.mixin_interfaces;

import com.simibubi.create.content.trains.schedule.ScheduleRuntime;
import com.simibubi.create.content.trains.station.GlobalStation;

public interface ICustomExecutableInstruction {
    public void execute(ScheduleRuntime var1);

    default public GlobalStation executeWithStation(ScheduleRuntime runtime) {
        this.execute(runtime);
        return null;
    }
}

