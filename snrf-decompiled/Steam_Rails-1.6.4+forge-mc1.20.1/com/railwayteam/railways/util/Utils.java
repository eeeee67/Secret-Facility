/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.trains.entity.Train
 *  com.simibubi.create.foundation.networking.SimplePacketBase
 *  dev.architectury.injectables.annotations.ExpectPlatform
 *  dev.architectury.injectables.annotations.ExpectPlatform$Transformed
 *  net.minecraft.world.level.chunk.LevelChunk
 *  org.jetbrains.annotations.Nullable
 */
package com.railwayteam.railways.util;

import com.railwayteam.railways.Railways;
import com.railwayteam.railways.util.forge.UtilsImpl;
import com.simibubi.create.content.trains.entity.Train;
import com.simibubi.create.foundation.networking.SimplePacketBase;
import dev.architectury.injectables.annotations.ExpectPlatform;
import java.nio.file.Path;
import java.util.Locale;
import net.minecraft.world.level.chunk.LevelChunk;
import org.jetbrains.annotations.Nullable;

public class Utils {
    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static Path configDir() {
        return UtilsImpl.configDir();
    }

    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static Path modsDir() {
        return UtilsImpl.modsDir();
    }

    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static boolean isDevEnv() {
        return UtilsImpl.isDevEnv();
    }

    public static boolean isEnvVarTrue(String name) {
        try {
            String result = System.getenv(name);
            return result != null && result.toLowerCase(Locale.ROOT).equals("true");
        }
        catch (SecurityException e) {
            Railways.LOGGER.warn("Caught a security exception while trying to access environment variable `{}`.", (Object)name);
            return false;
        }
    }

    @Nullable
    public static String getEnvVar(String name) {
        try {
            String result = System.getenv(name);
            return result != null && !result.isEmpty() ? result : null;
        }
        catch (SecurityException e) {
            Railways.LOGGER.warn("Caught a security exception while trying to access environment variable `{}`.", (Object)name);
            return null;
        }
    }

    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static void sendCreatePacketToServer(SimplePacketBase packet) {
        UtilsImpl.sendCreatePacketToServer(packet);
    }

    /*
     * WARNING - void declaration
     */
    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static void sendHonkPacket(Train train, boolean isHonk) {
        void var1_1;
        UtilsImpl.sendHonkPacket(train, (boolean)var1_1);
    }

    /*
     * WARNING - void declaration
     */
    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static void postChunkEventClient(LevelChunk chunk, boolean load) {
        void var1_1;
        UtilsImpl.postChunkEventClient(chunk, (boolean)var1_1);
    }
}

