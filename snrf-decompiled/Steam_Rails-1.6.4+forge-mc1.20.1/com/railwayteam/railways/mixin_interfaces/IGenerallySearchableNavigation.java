/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.trains.graph.TrackEdge
 *  com.simibubi.create.content.trains.graph.TrackNode
 *  com.simibubi.create.content.trains.signal.TrackEdgePoint
 *  com.simibubi.create.foundation.utility.Couple
 *  com.simibubi.create.foundation.utility.Pair
 *  org.jetbrains.annotations.ApiStatus$Internal
 */
package com.railwayteam.railways.mixin_interfaces;

import com.railwayteam.railways.content.switches.TrackSwitch;
import com.railwayteam.railways.content.switches.TrackSwitchBlock;
import com.simibubi.create.content.trains.graph.TrackEdge;
import com.simibubi.create.content.trains.graph.TrackNode;
import com.simibubi.create.content.trains.signal.TrackEdgePoint;
import com.simibubi.create.foundation.utility.Couple;
import com.simibubi.create.foundation.utility.Pair;
import java.util.Map;
import java.util.Optional;
import org.jetbrains.annotations.ApiStatus;

public interface IGenerallySearchableNavigation {
    public void railways$searchGeneral(double var1, boolean var3, PointTest var4);

    public void railways$searchGeneral(double var1, double var3, boolean var5, PointTest var6);

    public Pair<TrackSwitch, Pair<Boolean, Optional<TrackSwitchBlock.SwitchState>>> railways$findNearestApproachableSwitch(boolean var1);

    @FunctionalInterface
    @ApiStatus.Internal
    public static interface PointTest {
        public boolean test(double var1, double var3, Map<TrackEdge, Pair<Boolean, Couple<TrackNode>>> var5, Pair<Couple<TrackNode>, TrackEdge> var6, TrackEdgePoint var7);
    }

    @ApiStatus.Internal
    public static class FrontierEntry
    implements Comparable<FrontierEntry> {
        public double distance;
        public int penalty;
        public TrackNode node1;
        public TrackNode node2;
        public TrackEdge edge;

        public FrontierEntry(double distance, int penalty, TrackNode node1, TrackNode node2, TrackEdge edge) {
            this.distance = distance;
            this.penalty = penalty;
            this.node1 = node1;
            this.node2 = node2;
            this.edge = edge;
        }

        @Override
        public int compareTo(FrontierEntry o) {
            return Double.compare(this.distance + (double)this.penalty, o.distance + (double)o.penalty);
        }
    }
}

