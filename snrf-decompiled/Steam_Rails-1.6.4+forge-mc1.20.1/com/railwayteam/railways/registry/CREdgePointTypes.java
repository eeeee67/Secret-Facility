/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.trains.graph.EdgePointType
 *  net.minecraft.resources.ResourceLocation
 */
package com.railwayteam.railways.registry;

import com.railwayteam.railways.Railways;
import com.railwayteam.railways.content.buffer.TrackBuffer;
import com.railwayteam.railways.content.coupling.coupler.TrackCoupler;
import com.railwayteam.railways.content.switches.TrackSwitch;
import com.simibubi.create.content.trains.graph.EdgePointType;
import net.minecraft.resources.ResourceLocation;

public class CREdgePointTypes {
    public static final EdgePointType<TrackCoupler> COUPLER = EdgePointType.register((ResourceLocation)Railways.asResource("coupler"), TrackCoupler::new);
    public static final EdgePointType<TrackSwitch> SWITCH = EdgePointType.register((ResourceLocation)Railways.asResource("switch"), TrackSwitch::new);
    public static final EdgePointType<TrackBuffer> BUFFER = EdgePointType.register((ResourceLocation)Railways.asResource("buffer"), TrackBuffer::new);

    public static void register() {
    }
}

