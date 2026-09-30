/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.foundation.config.ConfigBase
 *  com.simibubi.create.foundation.config.ConfigBase$ConfigBool
 */
package com.railwayteam.railways.config;

import com.simibubi.create.foundation.config.ConfigBase;

public class CSemaphores
extends ConfigBase {
    public final ConfigBase.ConfigBool simplifiedPlacement = this.b(true, "simplifiedPlacement", new String[]{Comments.simplifiedPlacement});
    public final ConfigBase.ConfigBool flipYellowOrder = this.b(false, "flipYellowOrder", new String[]{Comments.flipYellowOrder});

    public String getName() {
        return "semaphores";
    }

    private static class Comments {
        static String simplifiedPlacement = "Simplified semaphore placement (no upside-down placement)";
        static String flipYellowOrder = "Whether semaphore color order is reversed when the semaphores are oriented upside-down";

        private Comments() {
        }
    }
}

