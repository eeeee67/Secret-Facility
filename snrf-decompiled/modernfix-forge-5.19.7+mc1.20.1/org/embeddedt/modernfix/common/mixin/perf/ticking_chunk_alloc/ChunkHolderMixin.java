/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.util.Either
 *  net.minecraft.server.level.ChunkHolder
 *  net.minecraft.server.level.ChunkHolder$ChunkLoadingFailure
 *  net.minecraft.world.level.chunk.LevelChunk
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Overwrite
 *  org.spongepowered.asm.mixin.Shadow
 */
package org.embeddedt.modernfix.common.mixin.perf.ticking_chunk_alloc;

import com.mojang.datafixers.util.Either;
import java.util.concurrent.CompletableFuture;
import net.minecraft.server.level.ChunkHolder;
import net.minecraft.world.level.chunk.LevelChunk;
import org.embeddedt.modernfix.util.EitherUtil;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(value={ChunkHolder.class}, priority=500)
public abstract class ChunkHolderMixin {
    @Shadow
    public abstract CompletableFuture<Either<LevelChunk, ChunkHolder.ChunkLoadingFailure>> m_140026_();

    @Shadow
    public abstract CompletableFuture<Either<LevelChunk, ChunkHolder.ChunkLoadingFailure>> m_140082_();

    @Overwrite
    public LevelChunk m_140085_() {
        CompletableFuture<Either<LevelChunk, ChunkHolder.ChunkLoadingFailure>> completableFuture = this.m_140026_();
        Either either = completableFuture.getNow(null);
        return either == null ? null : (LevelChunk)EitherUtil.leftOrNull(either);
    }

    @Overwrite
    public LevelChunk m_212234_() {
        CompletableFuture<Either<LevelChunk, ChunkHolder.ChunkLoadingFailure>> completableFuture = this.m_140082_();
        Either either = completableFuture.getNow(null);
        return either == null ? null : (LevelChunk)EitherUtil.leftOrNull(either);
    }
}

