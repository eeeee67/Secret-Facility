/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.trains.bogey.BogeySizes$BogeySize
 *  com.simibubi.create.content.trains.bogey.BogeyStyle
 *  net.minecraft.network.chat.Component
 *  net.minecraft.resources.ResourceLocation
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.railwayteam.railways.api.bogeymenu.v0;

import com.railwayteam.railways.api.bogeymenu.v0.entry.BogeyEntry;
import com.railwayteam.railways.api.bogeymenu.v0.entry.CategoryEntry;
import com.railwayteam.railways.impl.bogeymenu.v0.BogeyMenuManagerImpl;
import com.simibubi.create.content.trains.bogey.BogeySizes;
import com.simibubi.create.content.trains.bogey.BogeyStyle;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface BogeyMenuManager {
    public static final BogeyMenuManager INSTANCE = new BogeyMenuManagerImpl();

    public CategoryEntry registerCategory(@NotNull Component var1, @NotNull ResourceLocation var2);

    @Nullable
    public CategoryEntry getCategoryById(@NotNull ResourceLocation var1);

    public BogeyEntry addToCategory(@NotNull CategoryEntry var1, @NotNull BogeyStyle var2, @Nullable ResourceLocation var3);

    public BogeyEntry addToCategory(@NotNull CategoryEntry var1, @NotNull BogeyStyle var2, @Nullable ResourceLocation var3, float var4);

    public void setScalesForBogeySizes(BogeyStyle var1, BogeySizes.BogeySize var2, float var3);
}

