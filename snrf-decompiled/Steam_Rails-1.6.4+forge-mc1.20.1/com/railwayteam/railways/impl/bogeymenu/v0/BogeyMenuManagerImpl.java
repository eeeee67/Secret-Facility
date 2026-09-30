/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.trains.bogey.BogeySizes$BogeySize
 *  com.simibubi.create.content.trains.bogey.BogeyStyle
 *  com.simibubi.create.foundation.utility.Pair
 *  net.minecraft.network.chat.Component
 *  net.minecraft.resources.ResourceLocation
 *  org.jetbrains.annotations.ApiStatus$Internal
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.railwayteam.railways.impl.bogeymenu.v0;

import com.railwayteam.railways.api.bogeymenu.v0.BogeyMenuManager;
import com.railwayteam.railways.api.bogeymenu.v0.entry.BogeyEntry;
import com.railwayteam.railways.api.bogeymenu.v0.entry.CategoryEntry;
import com.simibubi.create.content.trains.bogey.BogeySizes;
import com.simibubi.create.content.trains.bogey.BogeyStyle;
import com.simibubi.create.foundation.utility.Pair;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.Internal
public class BogeyMenuManagerImpl
implements BogeyMenuManager {
    @ApiStatus.Internal
    public static final List<CategoryEntry> CATEGORIES = new ArrayList<CategoryEntry>();
    @ApiStatus.Internal
    public static final Map<Pair<BogeyStyle, BogeySizes.BogeySize>, Float> SIZES_TO_SCALE = new HashMap<Pair<BogeyStyle, BogeySizes.BogeySize>, Float>();
    public static final float defaultScale = 23.0f;

    @Override
    public CategoryEntry registerCategory(@NotNull Component name, @NotNull ResourceLocation id) {
        CategoryEntry entry = new CategoryEntry(name, id);
        CATEGORIES.add(CATEGORIES.size() - 1, entry);
        return entry;
    }

    @Override
    @Nullable
    public CategoryEntry getCategoryById(@NotNull ResourceLocation id) {
        for (CategoryEntry categoryEntry : CATEGORIES) {
            if (!categoryEntry.getId().equals((Object)id)) continue;
            return categoryEntry;
        }
        return null;
    }

    @Override
    public BogeyEntry addToCategory(@NotNull CategoryEntry categoryEntry, @NotNull BogeyStyle bogeyStyle, @Nullable ResourceLocation iconLocation) {
        return this.addToCategory(categoryEntry, bogeyStyle, iconLocation, 23.0f);
    }

    @Override
    public BogeyEntry addToCategory(@NotNull CategoryEntry categoryEntry, @NotNull BogeyStyle bogeyStyle, @Nullable ResourceLocation iconLocation, float scale) {
        return BogeyEntry.getOrCreate(categoryEntry, bogeyStyle, iconLocation, scale);
    }

    @Override
    public void setScalesForBogeySizes(BogeyStyle style, BogeySizes.BogeySize size, float scale) {
        SIZES_TO_SCALE.put((Pair<BogeyStyle, BogeySizes.BogeySize>)Pair.of((Object)style, (Object)size), Float.valueOf(scale));
    }

    static {
        CATEGORIES.add(CategoryEntry.FavoritesCategory.INSTANCE);
    }
}

