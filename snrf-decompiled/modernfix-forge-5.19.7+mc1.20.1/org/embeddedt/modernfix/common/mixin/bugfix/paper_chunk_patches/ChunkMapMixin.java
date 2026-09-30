/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.util.Either
 *  net.minecraft.server.level.ChunkHolder
 *  net.minecraft.server.level.ChunkHolder$ChunkLoadingFailure
 *  net.minecraft.server.level.ChunkMap
 *  net.minecraft.server.level.ChunkMap$DistanceManager
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.server.level.ThreadedLevelLightEngine
 *  net.minecraft.server.level.TicketType
 *  net.minecraft.server.level.progress.ChunkProgressListener
 *  net.minecraft.util.thread.BlockableEventLoop
 *  net.minecraft.world.level.ChunkPos
 *  net.minecraft.world.level.chunk.ChunkAccess
 *  net.minecraft.world.level.chunk.ChunkStatus
 *  net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplateManager
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.ModifyArg
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package org.embeddedt.modernfix.common.mixin.bugfix.paper_chunk_patches;

import com.mojang.datafixers.util.Either;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import net.minecraft.server.level.ChunkHolder;
import net.minecraft.server.level.ChunkMap;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ThreadedLevelLightEngine;
import net.minecraft.server.level.TicketType;
import net.minecraft.server.level.progress.ChunkProgressListener;
import net.minecraft.util.thread.BlockableEventLoop;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.ChunkStatus;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplateManager;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={ChunkMap.class})
public abstract class ChunkMapMixin {
    @Shadow
    @Final
    private BlockableEventLoop<Runnable> f_140135_;
    @Shadow
    @Final
    private ChunkMap.DistanceManager f_140145_;
    @Shadow
    @Final
    private ServerLevel f_140133_;
    @Shadow
    @Final
    private ThreadedLevelLightEngine f_140134_;
    @Shadow
    @Final
    private ChunkProgressListener f_140144_;
    @Shadow
    @Final
    private StructureTemplateManager f_214833_;

    @Shadow
    protected abstract CompletableFuture<Either<ChunkAccess, ChunkHolder.ChunkLoadingFailure>> m_140383_(ChunkHolder var1);

    @Shadow
    protected abstract CompletableFuture<Either<ChunkAccess, ChunkHolder.ChunkLoadingFailure>> m_140360_(ChunkHolder var1, ChunkStatus var2);

    @ModifyArg(method={"prepareAccessibleChunk"}, at=@At(value="INVOKE", target="Ljava/util/concurrent/CompletableFuture;thenApplyAsync(Ljava/util/function/Function;Ljava/util/concurrent/Executor;)Ljava/util/concurrent/CompletableFuture;"), index=1)
    private Executor useMainThreadExecutor(Executor executor) {
        return this.f_140135_;
    }

    @Inject(method={"schedule"}, at={@At(value="HEAD")}, cancellable=true)
    private void useLegacySchedulingLogic(ChunkHolder holder, ChunkStatus requiredStatus, CallbackInfoReturnable<CompletableFuture<Either<ChunkAccess, ChunkHolder.ChunkLoadingFailure>>> cir) {
        if (requiredStatus != ChunkStatus.f_62314_ && !requiredStatus.m_280148_()) {
            ChunkPos chunkpos = holder.m_140092_();
            CompletableFuture future = holder.m_140049_(requiredStatus.m_62482_(), (ChunkMap)this);
            cir.setReturnValue((Object)((CompletableFuture)future.thenComposeAsync(either -> {
                Optional optional = either.left();
                if (requiredStatus == ChunkStatus.f_62323_) {
                    this.f_140145_.m_140792_(TicketType.f_9446_, chunkpos, 33 + ChunkStatus.m_62370_((ChunkStatus)ChunkStatus.f_62323_), (Object)chunkpos);
                }
                if (optional.isPresent() && ((ChunkAccess)optional.get()).m_6415_().m_62427_(requiredStatus)) {
                    CompletableFuture completablefuture = requiredStatus.m_223244_(this.f_140133_, this.f_214833_, this.f_140134_, arg2 -> this.m_140383_(holder), (ChunkAccess)optional.get());
                    this.f_140144_.m_5511_(chunkpos, requiredStatus);
                    return completablefuture;
                }
                return this.m_140360_(holder, requiredStatus);
            }, (Executor)this.f_140135_)).thenComposeAsync(CompletableFuture::completedFuture, (Executor)this.f_140135_));
        }
    }
}

