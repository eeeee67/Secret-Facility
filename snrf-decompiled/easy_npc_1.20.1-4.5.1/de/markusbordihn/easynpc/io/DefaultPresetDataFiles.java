/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.server.MinecraftServer
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package de.markusbordihn.easynpc.io;

import java.util.stream.Stream;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class DefaultPresetDataFiles {
    protected static final Logger log = LogManager.getLogger((String)"Easy NPC");

    private DefaultPresetDataFiles() {
    }

    public static Stream<ResourceLocation> getPresetResourceLocations(MinecraftServer minecraftServer) {
        try {
            return minecraftServer.m_177941_().m_214159_("default_preset", resourceLocation -> resourceLocation.toString().endsWith(".npc.nbt")).keySet().stream();
        }
        catch (Exception e) {
            log.error("Could not get default preset resource locations!", (Throwable)e);
            return Stream.empty();
        }
    }
}

