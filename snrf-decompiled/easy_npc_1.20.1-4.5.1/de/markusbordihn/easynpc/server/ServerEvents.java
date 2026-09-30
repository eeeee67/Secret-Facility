/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.server.MinecraftServer
 *  net.minecraft.world.level.storage.LevelResource
 */
package de.markusbordihn.easynpc.server;

import de.markusbordihn.easynpc.Constants;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.level.storage.LevelResource;

public class ServerEvents {
    private ServerEvents() {
    }

    public static void handleServerStarting(MinecraftServer minecraftServer) {
        if (minecraftServer == null) {
            return;
        }
        Constants.WORLD_DIR = minecraftServer.m_129843_(LevelResource.f_78182_);
    }
}

