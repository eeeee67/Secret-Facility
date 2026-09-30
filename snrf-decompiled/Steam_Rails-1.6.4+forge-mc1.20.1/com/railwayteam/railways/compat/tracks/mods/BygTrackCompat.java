/*
 * Decompiled with CFR 0.152.
 */
package com.railwayteam.railways.compat.tracks.mods;

import com.railwayteam.railways.Railways;
import com.railwayteam.railways.compat.Mods;
import com.railwayteam.railways.compat.tracks.GenericTrackCompat;

public class BygTrackCompat
extends GenericTrackCompat {
    private static boolean registered = false;

    BygTrackCompat() {
        super(Mods.BYG);
    }

    public static void register() {
        if (registered) {
            Railways.LOGGER.error("Duplicate registration of BYG track compat");
            return;
        }
        registered = true;
        Railways.LOGGER.info("Registering tracks for Oh The Biomes You'll Go");
        new BygTrackCompat().register("aspen", "baobab", "blue_enchanted", "bulbis", "cika", "cypress", "ebony", "embur", "ether", "fir", "green_enchanted", "holly", "imparius", "jacaranda", "lament", "mahogany", "maple", "nightshade", "palm", "pine", "rainbow_eucalyptus", "redwood", "skyris", "sythian", "white_mangrove", "willow", "witch_hazel", "zelkova");
    }
}

