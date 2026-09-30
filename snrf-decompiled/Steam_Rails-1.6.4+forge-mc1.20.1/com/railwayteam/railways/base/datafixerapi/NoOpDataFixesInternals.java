/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.DataFixer
 *  com.mojang.datafixers.schemas.Schema
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.util.datafix.DataFixTypes
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  org.jetbrains.annotations.Range
 */
package com.railwayteam.railways.base.datafixerapi;

import com.mojang.datafixers.DataFixer;
import com.mojang.datafixers.schemas.Schema;
import com.railwayteam.railways.base.datafixerapi.DataFixesInternals;
import com.railwayteam.railways.base.datafixerapi.EmptySchema;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.util.datafix.DataFixTypes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.Range;

public class NoOpDataFixesInternals
extends DataFixesInternals {
    private final Schema schema = new EmptySchema(0);

    @Override
    public void registerFixer(@Range(from=0L, to=0x7FFFFFFFL) int currentVersion, @NotNull DataFixer dataFixer) {
    }

    @Override
    @Nullable
    public DataFixesInternals.DataFixerEntry getFixerEntry() {
        return null;
    }

    @Override
    @NotNull
    public Schema createBaseSchema() {
        return this.schema;
    }

    @Override
    @NotNull
    public CompoundTag updateWithAllFixers(@NotNull DataFixTypes dataFixTypes, @NotNull CompoundTag compound) {
        return compound.m_6426_();
    }

    @Override
    @NotNull
    public CompoundTag addModDataVersions(@NotNull CompoundTag compound) {
        return compound;
    }
}

