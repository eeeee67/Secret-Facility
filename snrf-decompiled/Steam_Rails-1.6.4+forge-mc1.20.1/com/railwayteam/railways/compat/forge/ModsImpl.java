/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraftforge.fml.loading.LoadingModList
 *  net.minecraftforge.fml.loading.moddiscovery.ModInfo
 *  org.jetbrains.annotations.Nullable
 */
package com.railwayteam.railways.compat.forge;

import java.util.List;
import net.minecraftforge.fml.loading.LoadingModList;
import net.minecraftforge.fml.loading.moddiscovery.ModInfo;
import org.jetbrains.annotations.Nullable;

public class ModsImpl {
    public static boolean isModLoaded(String id, @Nullable String fabricId) {
        List mods = LoadingModList.get().getMods();
        for (ModInfo mod : mods) {
            if (!mod.getModId().equals(id)) continue;
            return true;
        }
        return false;
    }
}

