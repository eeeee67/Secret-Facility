/*
 * Decompiled with CFR 0.152.
 */
package com.railwayteam.railways.compat.journeymap;

import com.railwayteam.railways.compat.journeymap.TrainMarkerData;
import java.util.UUID;

public interface IRailwayMarkerHandler {
    public void removeTrain(UUID var1);

    public void removeObsolete();

    public void runUpdates();

    public void registerData(UUID var1, TrainMarkerData var2);

    public void reloadMarkers();

    default public void onJoinWorld() {
    }

    default public void disable() {
    }

    default public void enable() {
    }

    default public boolean isEnabled() {
        return true;
    }
}

