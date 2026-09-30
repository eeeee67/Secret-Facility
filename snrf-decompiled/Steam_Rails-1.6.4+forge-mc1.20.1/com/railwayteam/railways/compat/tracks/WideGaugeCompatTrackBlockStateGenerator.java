/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dev.architectury.injectables.annotations.ExpectPlatform
 *  dev.architectury.injectables.annotations.ExpectPlatform$Transformed
 */
package com.railwayteam.railways.compat.tracks;

import com.railwayteam.railways.compat.tracks.forge.WideGaugeCompatTrackBlockStateGeneratorImpl;
import com.railwayteam.railways.content.custom_tracks.CustomTrackBlockStateGenerator;
import dev.architectury.injectables.annotations.ExpectPlatform;

public abstract class WideGaugeCompatTrackBlockStateGenerator
extends CustomTrackBlockStateGenerator {
    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static WideGaugeCompatTrackBlockStateGenerator create() {
        return WideGaugeCompatTrackBlockStateGeneratorImpl.create();
    }
}

