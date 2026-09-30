/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.trains.schedule.destination.DestinationInstruction
 *  net.minecraft.resources.ResourceLocation
 */
package com.railwayteam.railways.content.schedule;

import com.railwayteam.railways.Railways;
import com.simibubi.create.content.trains.schedule.destination.DestinationInstruction;
import net.minecraft.resources.ResourceLocation;

public class WaypointDestinationInstruction
extends DestinationInstruction {
    public boolean supportsConditions() {
        return false;
    }

    public ResourceLocation getId() {
        return Railways.asResource("waypoint_destination");
    }
}

