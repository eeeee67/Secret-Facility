/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.server.MinecraftServer
 *  net.minecraft.server.level.ServerChunkCache
 *  net.minecraft.server.level.TicketType
 *  net.minecraft.world.level.ChunkPos
 *  net.minecraft.world.level.chunk.ChunkStatus
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Redirect
 */
package org.embeddedt.modernfix.common.mixin.perf.remove_spawn_chunks;

import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerChunkCache;
import net.minecraft.server.level.TicketType;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.chunk.ChunkStatus;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(value={MinecraftServer.class}, priority=1100)
public class MinecraftServerMixin {
    @Redirect(method={"prepareLevels"}, at=@At(value="INVOKE", target="Lnet/minecraft/server/level/ServerChunkCache;addRegionTicket(Lnet/minecraft/server/level/TicketType;Lnet/minecraft/world/level/ChunkPos;ILjava/lang/Object;)V"))
    private void addSpawnChunkTicket(ServerChunkCache cache, TicketType<?> type, ChunkPos pos, int distance, Object o) {
        cache.m_7587_(pos.f_45578_, pos.f_45579_, ChunkStatus.f_62326_, true);
    }

    @Redirect(method={"prepareLevels"}, at=@At(value="INVOKE", target="Lnet/minecraft/server/level/ServerChunkCache;getTickingGenerated()I"), require=0)
    private int getGenerated(ServerChunkCache cache) {
        return 441;
    }
}

