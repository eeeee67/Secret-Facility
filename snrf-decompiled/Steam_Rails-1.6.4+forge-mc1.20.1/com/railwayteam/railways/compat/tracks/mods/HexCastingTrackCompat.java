/*
 * Decompiled with CFR 0.152.
 */
package com.railwayteam.railways.compat.tracks.mods;

import com.railwayteam.railways.Railways;
import com.railwayteam.railways.compat.Mods;
import com.railwayteam.railways.compat.tracks.GenericTrackCompat;

public class HexCastingTrackCompat
extends GenericTrackCompat {
    private static boolean registered = false;

    HexCastingTrackCompat() {
        super(Mods.HEXCASTING);
    }

    public static void register() {
        if (registered) {
            Railways.LOGGER.error("Duplicate registration of Hex Casting track compat");
            return;
        }
        registered = true;
        Railways.LOGGER.info("Registering tracks for Hex Casting");
        new HexCastingTrackCompat().register("edified");
    }
}

