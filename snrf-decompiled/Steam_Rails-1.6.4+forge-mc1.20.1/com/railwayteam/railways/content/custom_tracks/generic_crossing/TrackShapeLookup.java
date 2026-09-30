/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.trains.track.TrackMaterial
 *  com.simibubi.create.content.trains.track.TrackShape
 *  com.simibubi.create.foundation.utility.Couple
 *  com.simibubi.create.foundation.utility.Pair
 *  org.jetbrains.annotations.Nullable
 */
package com.railwayteam.railways.content.custom_tracks.generic_crossing;

import com.simibubi.create.content.trains.track.TrackMaterial;
import com.simibubi.create.content.trains.track.TrackShape;
import com.simibubi.create.foundation.utility.Couple;
import com.simibubi.create.foundation.utility.Pair;
import java.util.HashMap;
import java.util.Map;
import org.jetbrains.annotations.Nullable;

public class TrackShapeLookup {
    private static final Map<Couple<TrackShape>, TrackShape> MERGE = new HashMap<Couple<TrackShape>, TrackShape>();
    private static final Map<TrackShape, Couple<TrackShape>> UNMERGE = new HashMap<TrackShape, Couple<TrackShape>>();

    private static void i(TrackShape a, TrackShape b, TrackShape merged) {
        if (a.ordinal() > b.ordinal()) {
            TrackShape tmp = a;
            a = b;
            b = tmp;
        }
        MERGE.put((Couple<TrackShape>)Couple.create((Object)a, (Object)b), merged);
        UNMERGE.put(merged, (Couple<TrackShape>)Couple.create((Object)a, (Object)b));
    }

    @Nullable
    public static Pair<TrackShape, Boolean> getMerged(TrackShape a, TrackShape b) {
        Couple key = Couple.create((Object)a, (Object)b);
        if (MERGE.containsKey(key)) {
            return Pair.of((Object)MERGE.get(key), (Object)false);
        }
        key = Couple.create((Object)b, (Object)a);
        if (MERGE.containsKey(key)) {
            return Pair.of((Object)MERGE.get(key), (Object)true);
        }
        return null;
    }

    @Nullable
    public static Couple<TrackShape> getUnmerged(TrackShape merged) {
        return UNMERGE.get(merged);
    }

    static {
        TrackShapeLookup.i(TrackShape.XO, TrackShape.ZO, TrackShape.CR_O);
        TrackShapeLookup.i(TrackShape.PD, TrackShape.ND, TrackShape.CR_D);
        TrackShapeLookup.i(TrackShape.XO, TrackShape.PD, TrackShape.CR_PDX);
        TrackShapeLookup.i(TrackShape.XO, TrackShape.ND, TrackShape.CR_NDX);
        TrackShapeLookup.i(TrackShape.ZO, TrackShape.PD, TrackShape.CR_PDZ);
        TrackShapeLookup.i(TrackShape.ZO, TrackShape.ND, TrackShape.CR_NDZ);
    }

    public record GenericCrossingData(Pair<TrackShape, Boolean> merged, TrackMaterial existingMaterial, TrackMaterial overlayMaterial) {
    }
}

