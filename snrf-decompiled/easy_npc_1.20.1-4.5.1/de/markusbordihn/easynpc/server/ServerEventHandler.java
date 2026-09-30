/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraftforge.event.server.ServerStartingEvent
 *  net.minecraftforge.eventbus.api.SubscribeEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 */
package de.markusbordihn.easynpc.server;

import de.markusbordihn.easynpc.server.ServerEvents;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber
public class ServerEventHandler {
    private ServerEventHandler() {
    }

    @SubscribeEvent
    public static void handleServerAboutToStartEvent(ServerStartingEvent event) {
        ServerEvents.handleServerStarting(event.getServer());
    }
}

