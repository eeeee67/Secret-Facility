/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.trains.entity.Train
 */
package com.railwayteam.railways.mixin_interfaces;

import com.railwayteam.railways.mixin_interfaces.ILimited;
import com.simibubi.create.content.trains.entity.Train;

public interface ILimitedGlobalStation
extends ILimited {
    public boolean isStationEnabled();

    public Train getDisablingTrain();

    public Train orDisablingTrain(Train var1, Train var2);
}

