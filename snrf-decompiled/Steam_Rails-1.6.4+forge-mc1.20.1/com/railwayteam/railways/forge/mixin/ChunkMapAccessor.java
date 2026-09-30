/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.ints.Int2ObjectMap
 *  net.minecraft.server.level.ChunkMap
 *  net.minecraft.server.level.ChunkMap$TrackedEntity
 *  net.minecraft.server.network.ServerPlayerConnection
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.gen.Accessor
 */
package com.railwayteam.railways.forge.mixin;

import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import java.util.Set;
import net.minecraft.server.level.ChunkMap;
import net.minecraft.server.network.ServerPlayerConnection;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={ChunkMap.class})
public interface ChunkMapAccessor {
    @Accessor
    public Int2ObjectMap<ChunkMap.TrackedEntity> getEntityMap();

    @Mixin(value={ChunkMap.TrackedEntity.class})
    public static interface TrackedEntityAccessor {
        @Accessor
        public Set<ServerPlayerConnection> getSeenBy();
    }
}

