/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  journeymap.client.api.event.forge.FullscreenDisplayEvent$AddonButtonDisplayEvent
 *  net.minecraftforge.common.MinecraftForge
 */
package com.railwayteam.railways.compat.journeymap.forge;

import com.railwayteam.railways.compat.journeymap.JourneymapPlatformEventListener;
import journeymap.client.api.event.forge.FullscreenDisplayEvent;
import net.minecraftforge.common.MinecraftForge;

public class JourneymapPlatformEventListenerImpl
extends JourneymapPlatformEventListener {
    public static JourneymapPlatformEventListener create() {
        JourneymapPlatformEventListenerImpl listener = new JourneymapPlatformEventListenerImpl();
        listener.register();
        return listener;
    }

    @Override
    public void register() {
        MinecraftForge.EVENT_BUS.addListener(this::onAddonButtonDisplayEvent);
    }

    private void onAddonButtonDisplayEvent(FullscreenDisplayEvent.AddonButtonDisplayEvent event) {
        this.onAddonButtonDisplay(event.getThemeButtonDisplay());
    }
}

