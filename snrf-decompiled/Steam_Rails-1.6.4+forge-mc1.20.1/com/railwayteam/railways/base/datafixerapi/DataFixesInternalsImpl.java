/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.DataFixer
 *  com.mojang.datafixers.schemas.Schema
 *  com.mojang.serialization.Dynamic
 *  com.mojang.serialization.DynamicOps
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.nbt.NbtOps
 *  net.minecraft.util.datafix.DataFixTypes
 *  org.jetbrains.annotations.ApiStatus$Internal
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  org.jetbrains.annotations.Range
 */
package com.railwayteam.railways.base.datafixerapi;

import com.mojang.datafixers.DataFixer;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.DynamicOps;
import com.railwayteam.railways.base.datafixerapi.DataFixesInternals;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.util.datafix.DataFixTypes;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.Range;

@ApiStatus.Internal
public final class DataFixesInternalsImpl
extends DataFixesInternals {
    @NotNull
    private final Schema latestVanillaSchema;
    private DataFixesInternals.DataFixerEntry dataFixer;

    public DataFixesInternalsImpl(@NotNull Schema latestVanillaSchema) {
        this.latestVanillaSchema = latestVanillaSchema;
        this.dataFixer = null;
    }

    @Override
    public void registerFixer(@Range(from=0L, to=0x7FFFFFFFL) int currentVersion, @NotNull DataFixer dataFixer) {
        if (this.dataFixer != null) {
            throw new IllegalArgumentException("Railways already has a registered data fixer");
        }
        this.dataFixer = new DataFixesInternals.DataFixerEntry(dataFixer, currentVersion);
    }

    @Override
    @Nullable
    public DataFixesInternals.DataFixerEntry getFixerEntry() {
        return this.dataFixer;
    }

    @Override
    @NotNull
    public Schema createBaseSchema() {
        return new Schema(0, this.latestVanillaSchema);
    }

    @Override
    @NotNull
    public CompoundTag updateWithAllFixers(@NotNull DataFixTypes dataFixTypes, @NotNull CompoundTag compound) {
        Dynamic current = new Dynamic((DynamicOps)NbtOps.f_128958_, (Object)compound);
        if (this.dataFixer != null) {
            int modDataVersion = DataFixesInternals.getModDataVersion(compound);
            current = dataFixTypes.m_264080_(this.dataFixer.dataFixer(), current, modDataVersion, this.dataFixer.currentVersion());
        }
        return (CompoundTag)current.getValue();
    }

    @Override
    @NotNull
    public CompoundTag addModDataVersions(@NotNull CompoundTag compound) {
        if (this.dataFixer != null) {
            compound.m_128405_("Railways_DataVersion", this.dataFixer.currentVersion());
        }
        return compound;
    }
}

