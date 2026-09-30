/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableSet
 *  com.mojang.serialization.Lifecycle
 *  net.minecraft.core.RegistryAccess
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.world.Difficulty
 *  net.minecraft.world.level.GameRules
 *  net.minecraft.world.level.GameType
 *  net.minecraft.world.level.LevelSettings
 *  net.minecraft.world.level.WorldDataConfiguration
 *  net.minecraft.world.level.dimension.end.EndDragonFight$Data
 *  net.minecraft.world.level.levelgen.WorldOptions
 *  net.minecraft.world.level.storage.ServerLevelData
 *  net.minecraft.world.level.storage.WorldData
 */
package org.embeddedt.modernfix.util;

import com.google.common.collect.ImmutableSet;
import com.mojang.serialization.Lifecycle;
import java.util.Collections;
import java.util.Set;
import net.minecraft.core.RegistryAccess;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.Difficulty;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.LevelSettings;
import net.minecraft.world.level.WorldDataConfiguration;
import net.minecraft.world.level.dimension.end.EndDragonFight;
import net.minecraft.world.level.levelgen.WorldOptions;
import net.minecraft.world.level.storage.ServerLevelData;
import net.minecraft.world.level.storage.WorldData;

public class DummyServerConfiguration
implements WorldData {
    public WorldDataConfiguration m_6645_() {
        return null;
    }

    public void m_245843_(WorldDataConfiguration arg) {
    }

    public Set<String> m_276907_() {
        return Collections.emptySet();
    }

    public boolean m_6565_() {
        return true;
    }

    public Set<String> m_6161_() {
        return ImmutableSet.of((Object)"forge");
    }

    public void m_7955_(String name, boolean isModded) {
    }

    public CompoundTag m_6587_() {
        return null;
    }

    public void m_5917_(CompoundTag nbt) {
    }

    public ServerLevelData m_5996_() {
        return null;
    }

    public LevelSettings m_5926_() {
        return null;
    }

    public CompoundTag m_6626_(RegistryAccess registries, CompoundTag hostPlayerNBT) {
        return null;
    }

    public boolean m_5466_() {
        return false;
    }

    public int m_6517_() {
        return 0;
    }

    public String m_5462_() {
        return null;
    }

    public GameType m_5464_() {
        return null;
    }

    public void m_5458_(GameType type) {
    }

    public boolean m_5468_() {
        return false;
    }

    public Difficulty m_5472_() {
        return null;
    }

    public void m_6166_(Difficulty difficulty) {
    }

    public boolean m_5474_() {
        return false;
    }

    public void m_5560_(boolean locked) {
    }

    public GameRules m_5470_() {
        return null;
    }

    public CompoundTag m_6614_() {
        return null;
    }

    public EndDragonFight.Data m_6564_() {
        return EndDragonFight.Data.f_289709_;
    }

    public void m_5915_(EndDragonFight.Data data) {
    }

    public WorldOptions m_246337_() {
        return null;
    }

    public boolean m_5961_() {
        return false;
    }

    public boolean m_7513_() {
        return false;
    }

    public Lifecycle m_5754_() {
        return Lifecycle.stable();
    }
}

