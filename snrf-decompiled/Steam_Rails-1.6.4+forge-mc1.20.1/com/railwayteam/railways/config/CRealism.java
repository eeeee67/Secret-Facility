/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.foundation.config.ConfigBase
 *  com.simibubi.create.foundation.config.ConfigBase$ConfigBool
 */
package com.railwayteam.railways.config;

import com.simibubi.create.foundation.config.ConfigBase;

public class CRealism
extends ConfigBase {
    public final ConfigBase.ConfigBool realisticTrains = this.b(false, "realisticTrains", new String[]{Comments.realisticTrains});
    public final ConfigBase.ConfigBool realisticFuelTanks = this.b(true, "realisticFuelTanks", new String[]{Comments.realisticFuelTanks});

    public String getName() {
        return "realism";
    }

    private static class Comments {
        static String realisticTrains = "Make trains require fuel to run (either from fuel tanks or solid fuels in chests/barrels)";
        static String realisticFuelTanks = "Make fuel tanks only accept proper liquid fuels (so water etc can't go into them)";

        private Comments() {
        }
    }
}

