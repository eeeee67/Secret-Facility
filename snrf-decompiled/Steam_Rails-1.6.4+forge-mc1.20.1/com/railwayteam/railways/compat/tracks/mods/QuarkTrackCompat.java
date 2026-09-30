/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 *  net.minecraft.resources.ResourceLocation
 */
package com.railwayteam.railways.compat.tracks.mods;

import com.google.common.collect.ImmutableMap;
import com.railwayteam.railways.Railways;
import com.railwayteam.railways.compat.Mods;
import com.railwayteam.railways.compat.tracks.GenericTrackCompat;
import java.util.Map;
import net.minecraft.resources.ResourceLocation;

public class QuarkTrackCompat
extends GenericTrackCompat {
    private static final Map<String, String> slab_map = ImmutableMap.of((Object)"blossom", (Object)"blossom_planks_slab", (Object)"ancient", (Object)"ancient_planks_slab", (Object)"azalea", (Object)"azalea_planks_slab");
    private static final Map<String, String> lang_map = ImmutableMap.of((Object)"blossom", (Object)"Trumpet", (Object)"ancient", (Object)"Ashen");
    private static boolean registered = false;

    QuarkTrackCompat() {
        super(Mods.QUARK);
    }

    @Override
    protected ResourceLocation getSlabLocation(String name) {
        if (slab_map.containsKey(name)) {
            return this.asResource(slab_map.get(name));
        }
        return super.getSlabLocation(name);
    }

    @Override
    protected String getLang(String name) {
        if (lang_map.containsKey(name)) {
            return lang_map.get(name);
        }
        return super.getLang(name);
    }

    public static void register() {
        if (registered) {
            Railways.LOGGER.error("Duplicate registration of Quark track compat");
            return;
        }
        registered = true;
        Railways.LOGGER.info("Registering tracks for Quark");
        new QuarkTrackCompat().register("blossom", "ancient", "azalea");
    }
}

