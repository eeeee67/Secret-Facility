/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.logging.LogUtils
 *  net.minecraft.DefaultUncaughtExceptionHandlerWithName
 *  net.minecraft.Util
 *  net.minecraft.server.MinecraftServer
 *  org.slf4j.Logger
 */
package org.embeddedt.modernfix.world;

import com.mojang.logging.LogUtils;
import java.lang.ref.WeakReference;
import java.util.OptionalLong;
import net.minecraft.DefaultUncaughtExceptionHandlerWithName;
import net.minecraft.Util;
import net.minecraft.server.MinecraftServer;
import org.embeddedt.modernfix.duck.ITimeTrackingServer;
import org.embeddedt.modernfix.world.ThreadDumper;
import org.slf4j.Logger;

public class IntegratedWatchdog
extends Thread {
    private static final Logger LOGGER = LogUtils.getLogger();
    private final WeakReference<MinecraftServer> server;
    private static final long MAX_TICK_DELTA = 40000L;

    public IntegratedWatchdog(MinecraftServer server) {
        this.server = new WeakReference<MinecraftServer>(server);
        this.setDaemon(true);
        this.setUncaughtExceptionHandler((Thread.UncaughtExceptionHandler)new DefaultUncaughtExceptionHandlerWithName(LOGGER));
        this.setName("ModernFix integrated server watchdog");
    }

    private OptionalLong getLastTickStart() {
        MinecraftServer server = (MinecraftServer)this.server.get();
        if (server == null || !server.m_130010_()) {
            return OptionalLong.empty();
        }
        return OptionalLong.of(((ITimeTrackingServer)server).mfix$getLastTickStartTime());
    }

    @Override
    public void run() {
        OptionalLong lastTickStart;
        while ((lastTickStart = this.getLastTickStart()).isPresent()) {
            if (lastTickStart.getAsLong() < 0L) {
                try {
                    Thread.sleep(10000L);
                }
                catch (InterruptedException interruptedException) {}
                continue;
            }
            long curTime = Util.m_137550_();
            long delta = curTime - lastTickStart.getAsLong();
            if (delta > 40000L) {
                LOGGER.error("A single server tick has taken {}, more than {} milliseconds", (Object)delta, (Object)40000L);
                LOGGER.error(ThreadDumper.obtainThreadDump());
                delta = 0L;
            }
            try {
                Thread.sleep(40000L - delta);
            }
            catch (InterruptedException interruptedException) {
            }
        }
        return;
    }
}

