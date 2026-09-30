/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.Holder
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.world.level.ChunkPos
 *  net.minecraft.world.level.dimension.DimensionType
 *  net.minecraft.world.level.saveddata.SavedData
 */
package org.embeddedt.modernfix.world;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.core.Holder;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.saveddata.SavedData;

public class StrongholdLocationCache
extends SavedData {
    private List<ChunkPos> chunkPosList = new ArrayList<ChunkPos>();

    public List<ChunkPos> getChunkPosList() {
        return new ArrayList<ChunkPos>(this.chunkPosList);
    }

    public void setChunkPosList(List<ChunkPos> positions) {
        this.chunkPosList = new ArrayList<ChunkPos>(positions);
        this.m_77762_();
    }

    public static StrongholdLocationCache load(CompoundTag arg) {
        StrongholdLocationCache cache = new StrongholdLocationCache();
        if (arg.m_128425_("Positions", 12)) {
            long[] positions;
            for (long position : positions = arg.m_128467_("Positions")) {
                cache.chunkPosList.add(new ChunkPos(position));
            }
        }
        return cache;
    }

    public CompoundTag m_7176_(CompoundTag compoundTag) {
        long[] serialized = new long[this.chunkPosList.size()];
        for (int i = 0; i < this.chunkPosList.size(); ++i) {
            ChunkPos thePos = this.chunkPosList.get(i);
            serialized[i] = thePos.m_45588_();
        }
        compoundTag.m_128388_("Positions", serialized);
        return compoundTag;
    }

    public static String getFileId(Holder<DimensionType> dimensionType) {
        return "mfix_strongholds";
    }
}

