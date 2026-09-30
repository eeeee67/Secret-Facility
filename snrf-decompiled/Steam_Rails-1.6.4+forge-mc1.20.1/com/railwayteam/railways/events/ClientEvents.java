/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.multiplayer.ClientLevel
 *  net.minecraft.world.level.Level
 *  org.jetbrains.annotations.ApiStatus$Internal
 */
package com.railwayteam.railways.events;

import com.railwayteam.railways.compat.journeymap.DummyRailwayMarkerHandler;
import com.railwayteam.railways.config.CRConfigs;
import com.railwayteam.railways.content.bogey_menu.handler.BogeyMenuEventsHandler;
import com.railwayteam.railways.content.conductor.ConductorPossessionController;
import com.railwayteam.railways.content.custom_tracks.phantom.PhantomSpriteManager;
import com.railwayteam.railways.content.cycle_menu.TagCycleHandlerClient;
import com.railwayteam.railways.content.qol.TrackEdgePointHighlighter;
import com.railwayteam.railways.registry.CRPackets;
import com.railwayteam.railways.util.packet.ConfigureDevCapeC2SPacket;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.ApiStatus;

public class ClientEvents {
    @ApiStatus.Internal
    public static boolean previousDevCapeSetting = false;

    public static void onClientTickStart(Minecraft mc) {
        long ticks;
        PhantomSpriteManager.tick(mc);
        ClientLevel level = mc.f_91073_;
        long l = ticks = level == null ? 1L : level.m_46467_();
        if (ticks % 40L == 0L && previousDevCapeSetting != (previousDevCapeSetting = ((Boolean)CRConfigs.client().useDevCape.get()).booleanValue())) {
            CRPackets.PACKETS.send(new ConfigureDevCapeC2SPacket(previousDevCapeSetting));
        }
        if (DummyRailwayMarkerHandler.getInstance() != null) {
            if (ticks % (long)((Integer)CRConfigs.client().journeymapRemoveObsoleteTicks.get()).intValue() == 0L) {
                DummyRailwayMarkerHandler.getInstance().removeObsolete();
                DummyRailwayMarkerHandler.getInstance().reloadMarkers();
            }
            if (ticks % (long)((Integer)CRConfigs.client().journeymapUpdateTicks.get()).intValue() == 0L) {
                DummyRailwayMarkerHandler.getInstance().runUpdates();
            }
        }
        if (ClientEvents.isGameActive()) {
            BogeyMenuEventsHandler.clientTick();
            TagCycleHandlerClient.clientTick();
            ConductorPossessionController.onClientTick(mc, true);
            TrackEdgePointHighlighter.clientTick(mc);
        }
    }

    public static void onClientTickEnd(Minecraft mc) {
        if (ClientEvents.isGameActive()) {
            ConductorPossessionController.onClientTick(mc, false);
        }
    }

    public static void onClientWorldLoad(Level level) {
        DummyRailwayMarkerHandler.getInstance().onJoinWorld();
        PhantomSpriteManager.firstRun = true;
    }

    protected static boolean isGameActive() {
        return Minecraft.m_91087_().f_91073_ != null && Minecraft.m_91087_().f_91074_ != null;
    }

    public static void onKeyInput(int key, boolean pressed) {
        if (Minecraft.m_91087_().f_91080_ != null) {
            return;
        }
        BogeyMenuEventsHandler.onKeyInput(key, pressed);
        if (Minecraft.m_91087_().f_91080_ != null) {
            return;
        }
        TagCycleHandlerClient.onKeyInput(key, pressed);
    }

    public static void onTagsUpdated() {
        TagCycleHandlerClient.onTagsUpdated();
    }
}

