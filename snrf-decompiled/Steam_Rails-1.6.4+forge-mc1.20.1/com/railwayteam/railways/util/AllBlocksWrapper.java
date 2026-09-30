/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.AllBlocks
 *  com.tterrag.registrate.util.entry.BlockEntry
 */
package com.railwayteam.railways.util;

import com.simibubi.create.AllBlocks;
import com.tterrag.registrate.util.entry.BlockEntry;

public interface AllBlocksWrapper {
    public static BlockEntry<?> metalGirder() {
        return AllBlocks.METAL_GIRDER;
    }

    public static BlockEntry<?> track() {
        return AllBlocks.TRACK;
    }
}

