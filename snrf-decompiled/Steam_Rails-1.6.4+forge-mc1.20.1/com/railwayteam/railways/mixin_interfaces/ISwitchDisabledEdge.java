/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.trains.graph.TrackEdge
 */
package com.railwayteam.railways.mixin_interfaces;

import com.simibubi.create.content.trains.graph.TrackEdge;

public interface ISwitchDisabledEdge {
    public void setEnabled(boolean var1);

    public boolean isEnabled();

    public void setAutomatic(boolean var1);

    public boolean isAutomatic();

    public void setAutomaticallySelected();

    public int getAutomaticallySelectedPriority();

    public boolean isAutomaticallySelected();

    public void ackAutomaticSelection();

    public static boolean isEnabled(TrackEdge edge) {
        return ((ISwitchDisabledEdge)edge.getEdgeData()).isEnabled();
    }

    public static boolean isDisabled(TrackEdge edge) {
        return !ISwitchDisabledEdge.isEnabled(edge);
    }

    public static boolean isAutomatic(TrackEdge edge) {
        return ((ISwitchDisabledEdge)edge.getEdgeData()).isAutomatic();
    }

    public static void automaticallySelect(TrackEdge edge) {
        ((ISwitchDisabledEdge)edge.getEdgeData()).setAutomaticallySelected();
    }
}

