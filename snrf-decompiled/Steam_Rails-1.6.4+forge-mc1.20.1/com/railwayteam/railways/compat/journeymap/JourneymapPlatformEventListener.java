/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dev.architectury.injectables.annotations.ExpectPlatform
 *  dev.architectury.injectables.annotations.ExpectPlatform$Transformed
 *  journeymap.client.api.display.ThemeButtonDisplay
 */
package com.railwayteam.railways.compat.journeymap;

import com.railwayteam.railways.compat.journeymap.DummyRailwayMarkerHandler;
import com.railwayteam.railways.compat.journeymap.IJourneymapPlatformEventListener;
import com.railwayteam.railways.compat.journeymap.forge.JourneymapPlatformEventListenerImpl;
import dev.architectury.injectables.annotations.ExpectPlatform;
import journeymap.client.api.display.ThemeButtonDisplay;

public abstract class JourneymapPlatformEventListener
implements IJourneymapPlatformEventListener {
    protected void onAddonButtonDisplay(ThemeButtonDisplay buttonDisplay) {
        buttonDisplay.addThemeToggleButton("railways.journeymap.train_marker_toggle", "journeymap_train", DummyRailwayMarkerHandler.getInstance().isEnabled(), button -> {
            if (!DummyRailwayMarkerHandler.getInstance().isEnabled()) {
                DummyRailwayMarkerHandler.getInstance().enable();
            } else {
                DummyRailwayMarkerHandler.getInstance().disable();
            }
        });
    }

    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static JourneymapPlatformEventListener create() {
        return JourneymapPlatformEventListenerImpl.create();
    }
}

