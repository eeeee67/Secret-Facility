/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.trains.entity.Carriage
 *  com.simibubi.create.content.trains.entity.Train
 *  com.simibubi.create.content.trains.graph.TrackNode
 *  com.simibubi.create.content.trains.signal.SingleBlockEntityEdgePoint
 */
package com.railwayteam.railways.content.buffer;

import com.railwayteam.railways.mixin_interfaces.ICarriageBufferDistanceTracker;
import com.simibubi.create.content.trains.entity.Carriage;
import com.simibubi.create.content.trains.entity.Train;
import com.simibubi.create.content.trains.graph.TrackNode;
import com.simibubi.create.content.trains.signal.SingleBlockEntityEdgePoint;

public class TrackBuffer
extends SingleBlockEntityEdgePoint {
    public boolean canNavigateVia(TrackNode side) {
        return true;
    }

    public static int getBufferRoom(Train train) {
        return TrackBuffer.getBufferRoom(train, train.navigation.destinationBehindTrain);
    }

    public static int getBufferRoom(Train train, boolean backwards) {
        Carriage leadingCarriage;
        Carriage carriage = leadingCarriage = backwards ? (Carriage)train.carriages.get(train.carriages.size() - 1) : (Carriage)train.carriages.get(0);
        if (leadingCarriage instanceof ICarriageBufferDistanceTracker) {
            Integer distance;
            ICarriageBufferDistanceTracker bufferDistanceTracker = (ICarriageBufferDistanceTracker)leadingCarriage;
            Integer n = distance = backwards ? bufferDistanceTracker.railways$getTrailingDistance() : bufferDistanceTracker.railways$getLeadingDistance();
            if (distance != null) {
                return distance + 1;
            }
        }
        return 1;
    }
}

