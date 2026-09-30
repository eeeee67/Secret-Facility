/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dev.architectury.injectables.annotations.ExpectPlatform
 *  dev.architectury.injectables.annotations.ExpectPlatform$Transformed
 */
package com.railwayteam.railways.content.custom_tracks.monorail;

import com.railwayteam.railways.content.custom_tracks.CustomTrackBlockStateGenerator;
import com.railwayteam.railways.content.custom_tracks.monorail.forge.MonorailBlockStateGeneratorImpl;
import dev.architectury.injectables.annotations.ExpectPlatform;

public abstract class MonorailBlockStateGenerator
extends CustomTrackBlockStateGenerator {
    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static MonorailBlockStateGenerator create() {
        return MonorailBlockStateGeneratorImpl.create();
    }
}

