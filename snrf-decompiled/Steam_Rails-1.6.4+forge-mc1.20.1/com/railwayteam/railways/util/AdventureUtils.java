/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.player.Player
 *  org.jetbrains.annotations.Nullable
 */
package com.railwayteam.railways.util;

import net.minecraft.world.entity.player.Player;
import org.jetbrains.annotations.Nullable;

public class AdventureUtils {
    public static boolean isAdventure(@Nullable Player player) {
        return player != null && !player.m_36326_() && !player.m_5833_();
    }
}

