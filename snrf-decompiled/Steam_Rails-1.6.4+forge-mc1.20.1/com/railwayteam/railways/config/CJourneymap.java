/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.foundation.config.ConfigBase
 *  com.simibubi.create.foundation.config.ConfigBase$ConfigInt
 */
package com.railwayteam.railways.config;

import com.simibubi.create.foundation.config.ConfigBase;

public class CJourneymap
extends ConfigBase {
    public final ConfigBase.ConfigInt farTrainSyncTicks = this.i(200, 10, 600, "farTrainSyncTicks", new String[]{Comments.inTicks, Comments.farTrainSyncTicks});
    public final ConfigBase.ConfigInt nearTrainSyncTicks = this.i(5, 1, 600, "nearTrainSyncTicks", new String[]{Comments.inTicks, Comments.nearTrainSyncTicks});

    public String getName() {
        return "journeymap";
    }

    private static class Comments {
        static String inTicks = "[in Ticks]";
        static String farTrainSyncTicks = "Outside-of-render-distance train sync time";
        static String nearTrainSyncTicks = "In-render-distance train sync time";

        private Comments() {
        }
    }
}

