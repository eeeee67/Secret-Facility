/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.AllBlocks
 *  com.simibubi.create.foundation.ponder.PonderRegistry
 *  com.simibubi.create.infrastructure.ponder.AllPonderTags
 *  com.tterrag.registrate.util.entry.ItemProviderEntry
 */
package com.railwayteam.railways.registry;

import com.railwayteam.railways.registry.CRBlocks;
import com.simibubi.create.AllBlocks;
import com.simibubi.create.foundation.ponder.PonderRegistry;
import com.simibubi.create.infrastructure.ponder.AllPonderTags;
import com.tterrag.registrate.util.entry.ItemProviderEntry;

public class CRExtraDisplayTags {
    public static void register() {
        PonderRegistry.TAGS.forTag(AllPonderTags.DISPLAY_SOURCES).add((ItemProviderEntry)AllBlocks.TRACK_SIGNAL).add(CRBlocks.TRACK_COUPLER).add(CRBlocks.ANDESITE_SWITCH).add(CRBlocks.BRASS_SWITCH);
        PonderRegistry.TAGS.forTag(AllPonderTags.DISPLAY_TARGETS).add(CRBlocks.SEMAPHORE);
    }
}

