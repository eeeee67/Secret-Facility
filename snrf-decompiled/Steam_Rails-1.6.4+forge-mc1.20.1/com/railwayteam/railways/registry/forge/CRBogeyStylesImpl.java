/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraftforge.common.MinecraftForge
 *  net.minecraftforge.eventbus.api.Event
 */
package com.railwayteam.railways.registry.forge;

import com.railwayteam.railways.api.bogeymenu.v0.BogeyMenuEvents;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.Event;

public class CRBogeyStylesImpl {
    public static void fireReadyForRegistrationEvent() {
        MinecraftForge.EVENT_BUS.post((Event)new BogeyMenuEvents.EntryRegistrationEvent());
    }
}

