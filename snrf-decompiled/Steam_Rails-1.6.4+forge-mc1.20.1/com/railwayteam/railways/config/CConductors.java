/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.foundation.config.ConfigBase
 *  com.simibubi.create.foundation.config.ConfigBase$ConfigBool
 *  com.simibubi.create.foundation.config.ConfigBase$ConfigInt
 */
package com.railwayteam.railways.config;

import com.simibubi.create.foundation.config.ConfigBase;

public class CConductors
extends ConfigBase {
    public final ConfigBase.ConfigBool whistleRequiresOwning = this.b(false, "mustOwnBoundTrain", new String[]{Comments.whistleRequiresOwning});
    public final ConfigBase.ConfigInt maxVentLength = this.i(64, 1, Integer.MAX_VALUE, "maxConductorVentLength", new String[]{Comments.maxVentLength});
    public final ConfigBase.ConfigInt whistleRebindRate = this.i(10, 1, 600, "whistleRebindRate", new String[]{Comments.whistleRebindRate});

    public String getName() {
        return "conductors";
    }

    private static class Comments {
        static String whistleRequiresOwning = "Conductor whistle is limited to the owner of a train";
        static String maxVentLength = "Maximum length of conductor vents";
        static String whistleRebindRate = "How often a conductor whistle updates the train of the bound conductor";

        private Comments() {
        }
    }
}

