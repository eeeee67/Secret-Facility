/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.AllPackets
 *  com.simibubi.create.content.trains.HonkPacket
 *  com.simibubi.create.content.trains.entity.Train
 *  com.simibubi.create.foundation.networking.SimplePacketBase
 *  net.minecraft.world.level.chunk.ChunkAccess
 *  net.minecraft.world.level.chunk.LevelChunk
 *  net.minecraftforge.common.MinecraftForge
 *  net.minecraftforge.event.level.ChunkEvent$Load
 *  net.minecraftforge.event.level.ChunkEvent$Unload
 *  net.minecraftforge.eventbus.api.Event
 *  net.minecraftforge.fml.loading.FMLLoader
 *  net.minecraftforge.fml.loading.FMLPaths
 *  net.minecraftforge.network.PacketDistributor
 */
package com.railwayteam.railways.util.forge;

import com.simibubi.create.AllPackets;
import com.simibubi.create.content.trains.HonkPacket;
import com.simibubi.create.content.trains.entity.Train;
import com.simibubi.create.foundation.networking.SimplePacketBase;
import java.nio.file.Path;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.level.ChunkEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.fml.loading.FMLLoader;
import net.minecraftforge.fml.loading.FMLPaths;
import net.minecraftforge.network.PacketDistributor;

public class UtilsImpl {
    public static Path configDir() {
        return FMLPaths.CONFIGDIR.get();
    }

    public static boolean isDevEnv() {
        return !FMLLoader.isProduction();
    }

    public static void sendCreatePacketToServer(SimplePacketBase packet) {
        AllPackets.getChannel().sendToServer((Object)packet);
    }

    public static void sendHonkPacket(Train train, boolean isHonk) {
        AllPackets.getChannel().send(PacketDistributor.ALL.noArg(), (Object)new HonkPacket(train, isHonk));
    }

    public static void postChunkEventClient(LevelChunk chunk, boolean load) {
        if (load) {
            MinecraftForge.EVENT_BUS.post((Event)new ChunkEvent.Load((ChunkAccess)chunk, false));
        } else {
            MinecraftForge.EVENT_BUS.post((Event)new ChunkEvent.Unload((ChunkAccess)chunk));
        }
    }

    public static Path modsDir() {
        return FMLPaths.MODSDIR.get();
    }
}

