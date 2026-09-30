/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 *  javax.annotation.Nullable
 *  net.minecraft.resources.ResourceKey
 *  net.minecraft.world.level.Level
 *  net.minecraftforge.common.MinecraftForge
 *  net.minecraftforge.event.TickEvent$LevelTickEvent
 *  net.minecraftforge.event.TickEvent$Phase
 *  net.minecraftforge.event.level.LevelEvent$Unload
 *  net.minecraftforge.eventbus.api.SubscribeEvent
 */
package snownee.kiwi.schedule.impl;

import com.google.common.collect.Maps;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.level.LevelEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import snownee.kiwi.schedule.ITicker;
import snownee.kiwi.schedule.Scheduler;

public class LevelTicker
implements ITicker {
    private static final Map<ResourceKey<Level>, LevelTicker[]> tickers = Maps.newHashMap();
    @Nullable
    private Level level;
    private final ResourceKey<Level> dimension;

    public static LevelTicker get(Level level, TickEvent.Phase phase) {
        return LevelTicker.get((ResourceKey<Level>)level.m_46472_(), phase);
    }

    public static LevelTicker get(ResourceKey<Level> dimension, TickEvent.Phase phase) {
        LevelTicker[] pair = tickers.computeIfAbsent(dimension, $ -> new LevelTicker[2]);
        LevelTicker ticker = pair[phase.ordinal()];
        if (ticker == null) {
            pair[phase.ordinal()] = ticker = new LevelTicker(dimension);
        }
        return ticker;
    }

    @SubscribeEvent
    public static void onTick(TickEvent.LevelTickEvent event) {
        LevelTicker[] pair = tickers.get(event.level.m_46472_());
        if (pair == null) {
            return;
        }
        LevelTicker ticker = pair[event.phase.ordinal()];
        if (ticker == null) {
            return;
        }
        ticker.level = event.level;
        Scheduler.tick(ticker);
    }

    @SubscribeEvent
    public static void unloadLevel(LevelEvent.Unload event) {
        if (!(event.getLevel() instanceof Level)) {
            return;
        }
        LevelTicker[] pair = tickers.get(((Level)event.getLevel()).m_46472_());
        if (pair == null) {
            return;
        }
        if (pair[0] != null) {
            pair[0].level = null;
        }
        if (pair[1] != null) {
            pair[1].level = null;
        }
    }

    private LevelTicker(ResourceKey<Level> dimension) {
        this.dimension = dimension;
    }

    @Nullable
    public Level getLevel() {
        return this.level;
    }

    @Override
    public void destroy() {
        LevelTicker[] pair = tickers.get(this.dimension);
        if (pair != null) {
            if (pair[0] == this) {
                pair[0] = null;
            }
            if (pair[1] == this) {
                pair[1] = null;
            }
        }
        this.level = null;
    }

    static {
        MinecraftForge.EVENT_BUS.register(LevelTicker.class);
    }
}

