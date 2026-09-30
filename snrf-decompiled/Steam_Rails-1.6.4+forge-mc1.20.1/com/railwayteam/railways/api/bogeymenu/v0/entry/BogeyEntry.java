/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.trains.bogey.BogeyStyle
 *  net.minecraft.resources.ResourceLocation
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.railwayteam.railways.api.bogeymenu.v0.entry;

import com.railwayteam.railways.api.bogeymenu.v0.entry.CategoryEntry;
import com.simibubi.create.content.trains.bogey.BogeyStyle;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public record BogeyEntry(@NotNull BogeyStyle bogeyStyle, @Nullable ResourceLocation iconLocation, float scale) {
    public static final Map<BogeyStyle, BogeyEntry> STYLE_TO_ENTRY = new HashMap<BogeyStyle, BogeyEntry>();

    public static BogeyEntry getOrCreate(@NotNull CategoryEntry categoryEntry, @NotNull BogeyStyle bogeyStyle, @Nullable ResourceLocation iconLocation, float scale) {
        BogeyEntry entry = BogeyEntry.getOrCreate(bogeyStyle, iconLocation, scale);
        categoryEntry.addToBogeyEntryList(entry);
        return entry;
    }

    public static BogeyEntry getOrCreate(@NotNull BogeyStyle bogeyStyle, @Nullable ResourceLocation iconLocation, float scale) {
        return STYLE_TO_ENTRY.computeIfAbsent(bogeyStyle, bs -> new BogeyEntry(bogeyStyle, iconLocation, scale));
    }
}

