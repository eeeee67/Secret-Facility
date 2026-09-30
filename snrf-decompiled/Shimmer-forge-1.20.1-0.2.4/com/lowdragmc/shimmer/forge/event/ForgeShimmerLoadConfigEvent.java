/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraftforge.eventbus.api.Event
 *  net.minecraftforge.fml.event.IModBusEvent
 */
package com.lowdragmc.shimmer.forge.event;

import com.lowdragmc.shimmer.event.ShimmerLoadConfigEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.fml.event.IModBusEvent;

public class ForgeShimmerLoadConfigEvent
extends Event
implements IModBusEvent {
    public final ShimmerLoadConfigEvent event;

    public ForgeShimmerLoadConfigEvent(ShimmerLoadConfigEvent event) {
        this.event = event;
    }
}

