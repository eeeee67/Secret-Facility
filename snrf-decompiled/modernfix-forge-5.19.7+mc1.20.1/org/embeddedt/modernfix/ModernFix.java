/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.SharedConstants
 *  net.minecraft.Util
 *  net.minecraft.server.MinecraftServer
 *  net.minecraft.server.level.ChunkMap
 *  net.minecraft.server.level.ServerLevel
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package org.embeddedt.modernfix;

import java.lang.management.ManagementFactory;
import java.util.concurrent.ExecutorService;
import net.minecraft.SharedConstants;
import net.minecraft.Util;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ChunkMap;
import net.minecraft.server.level.ServerLevel;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.embeddedt.modernfix.command.ModernFixCommands;
import org.embeddedt.modernfix.core.ModernFixMixinPlugin;
import org.embeddedt.modernfix.platform.ModernFixPlatformHooks;
import org.embeddedt.modernfix.resources.ReloadExecutor;
import org.embeddedt.modernfix.util.ClassInfoManager;

public class ModernFix {
    public static final Logger LOGGER = LogManager.getLogger((String)"ModernFix");
    public static final String MODID = "modernfix";
    public static String NAME = "ModernFix";
    public static ModernFix INSTANCE;
    public static boolean runningFirstInjection;
    private static ExecutorService resourceReloadService;

    public static ExecutorService resourceReloadExecutor() {
        return resourceReloadService;
    }

    public ModernFix() {
        INSTANCE = this;
        if (ModernFixMixinPlugin.instance.isOptionEnabled("feature.snapshot_easter_egg.NameChange") && !SharedConstants.m_183709_().m_132498_()) {
            NAME = "PreemptiveFix";
        }
        ModernFixPlatformHooks.INSTANCE.onServerCommandRegister(ModernFixCommands::register);
    }

    public void onServerStarted() {
        if (ModernFixPlatformHooks.INSTANCE.isDedicatedServer()) {
            float gameStartTime = (float)ManagementFactory.getRuntimeMXBean().getUptime() / 1000.0f;
            if (ModernFixMixinPlugin.instance.isOptionEnabled("feature.measure_time.ServerLoad")) {
                LOGGER.warn("Dedicated server took " + gameStartTime + " seconds to load");
            }
            ModernFixPlatformHooks.INSTANCE.onLaunchComplete();
        }
        ClassInfoManager.clear();
    }

    public void onServerDead(MinecraftServer server) {
        try {
            for (ServerLevel level : server.m_129785_()) {
                ChunkMap chunkMap = level.m_7726_().f_8325_;
                if (chunkMap.f_140129_ != null) {
                    chunkMap.f_140129_.clear();
                }
                if (chunkMap.f_140130_ != null) {
                    chunkMap.f_140130_.clear();
                }
                if (chunkMap.f_140131_ == null) continue;
                chunkMap.f_140131_.clear();
            }
        }
        catch (RuntimeException e) {
            LOGGER.error("Couldn't clear chunk data", (Throwable)e);
        }
    }

    static {
        runningFirstInjection = false;
        resourceReloadService = null;
        resourceReloadService = ModernFixMixinPlugin.instance.isOptionEnabled("perf.dedicated_reload_executor.ReloadExecutor") ? ReloadExecutor.createCustomResourceReloadExecutor() : Util.m_183991_();
    }
}

