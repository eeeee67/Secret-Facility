/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dev.architectury.injectables.annotations.ExpectPlatform
 *  dev.architectury.injectables.annotations.ExpectPlatform$Transformed
 */
package com.railwayteam.railways.content.custom_tracks.narrow_gauge;

import com.railwayteam.railways.content.custom_tracks.CustomTrackBlockStateGenerator;
import com.railwayteam.railways.content.custom_tracks.narrow_gauge.forge.NarrowGaugeTrackBlockStateGeneratorImpl;
import dev.architectury.injectables.annotations.ExpectPlatform;

public abstract class NarrowGaugeTrackBlockStateGenerator
extends CustomTrackBlockStateGenerator {
    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static NarrowGaugeTrackBlockStateGenerator create() {
        return NarrowGaugeTrackBlockStateGeneratorImpl.create();
    }
}

