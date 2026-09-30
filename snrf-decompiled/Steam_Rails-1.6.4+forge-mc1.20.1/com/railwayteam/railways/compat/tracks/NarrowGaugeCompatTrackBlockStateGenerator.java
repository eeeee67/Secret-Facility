/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dev.architectury.injectables.annotations.ExpectPlatform
 *  dev.architectury.injectables.annotations.ExpectPlatform$Transformed
 */
package com.railwayteam.railways.compat.tracks;

import com.railwayteam.railways.compat.tracks.forge.NarrowGaugeCompatTrackBlockStateGeneratorImpl;
import com.railwayteam.railways.content.custom_tracks.CustomTrackBlockStateGenerator;
import dev.architectury.injectables.annotations.ExpectPlatform;

public abstract class NarrowGaugeCompatTrackBlockStateGenerator
extends CustomTrackBlockStateGenerator {
    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static NarrowGaugeCompatTrackBlockStateGenerator create() {
        return NarrowGaugeCompatTrackBlockStateGeneratorImpl.create();
    }
}

