/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.foundation.config.ConfigBase
 *  com.simibubi.create.foundation.config.ConfigBase$ConfigBool
 *  com.simibubi.create.foundation.config.ui.ConfigAnnotations$RequiresRestart
 */
package com.railwayteam.railways.config;

import com.simibubi.create.foundation.config.ConfigBase;
import com.simibubi.create.foundation.config.ui.ConfigAnnotations;

public class CCommon
extends ConfigBase {
    public final ConfigBase.ConfigBool registerMissingTracks = this.b(false, "registerMissingTracks", new String[]{Comments.registerMissingTracks, ConfigAnnotations.RequiresRestart.BOTH.asComment()});
    public final ConfigBase.ConfigBool disableDatafixer = this.b(false, "disableDatafixer", new String[]{Comments.disableDatafixer, ConfigAnnotations.RequiresRestart.BOTH.asComment()});

    public String getName() {
        return "common";
    }

    private static class Comments {
        static String registerMissingTracks = "Register integration tracks for mods that are not present";
        static String disableDatafixer = "Disable Steam 'n' Rails datafixers. Do not enable this config if your world contains pre-Create 0.5.1 monobogeys, because then they will be destroyed";

        private Comments() {
        }
    }
}

