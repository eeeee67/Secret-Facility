/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  journeymap.client.api.ClientPlugin
 *  journeymap.client.api.IClientAPI
 *  journeymap.client.api.IClientPlugin
 *  journeymap.client.api.event.ClientEvent
 *  journeymap.client.api.event.ClientEvent$Type
 *  org.jetbrains.annotations.NotNull
 */
package com.railwayteam.railways.compat.journeymap;

import com.railwayteam.railways.Railways;
import com.railwayteam.railways.compat.journeymap.JourneymapPlatformEventListener;
import com.railwayteam.railways.compat.journeymap.RailwayMarkerHandler;
import java.util.EnumSet;
import journeymap.client.api.ClientPlugin;
import journeymap.client.api.IClientAPI;
import journeymap.client.api.IClientPlugin;
import journeymap.client.api.event.ClientEvent;
import org.jetbrains.annotations.NotNull;

@ClientPlugin
public class RailwayMapPlugin
implements IClientPlugin {
    private IClientAPI api;
    private static final JourneymapPlatformEventListener listener = JourneymapPlatformEventListener.create();

    public void initialize(@NotNull IClientAPI api) {
        this.api = api;
        this.api.subscribe(this.getModId(), EnumSet.of(ClientEvent.Type.MAPPING_STOPPED));
        RailwayMarkerHandler.init(api);
    }

    public String getModId() {
        return "railways";
    }

    public void onEvent(@NotNull ClientEvent clientEvent) {
        if (clientEvent.type == ClientEvent.Type.MAPPING_STOPPED) {
            this.api.removeAll(this.getModId());
        }
    }

    public static void load() {
        Railways.LOGGER.info("Loaded JourneyMap plugin");
    }
}

