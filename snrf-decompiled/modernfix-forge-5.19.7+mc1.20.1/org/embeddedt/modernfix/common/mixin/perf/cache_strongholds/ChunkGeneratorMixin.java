/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.Util
 *  net.minecraft.core.Holder
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.world.level.ChunkPos
 *  net.minecraft.world.level.chunk.ChunkGeneratorStructureState
 *  net.minecraft.world.level.levelgen.structure.StructureSet
 *  net.minecraft.world.level.levelgen.structure.placement.ConcentricRingsStructurePlacement
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package org.embeddedt.modernfix.common.mixin.perf.cache_strongholds;

import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import net.minecraft.Util;
import net.minecraft.core.Holder;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.chunk.ChunkGeneratorStructureState;
import net.minecraft.world.level.levelgen.structure.StructureSet;
import net.minecraft.world.level.levelgen.structure.placement.ConcentricRingsStructurePlacement;
import org.embeddedt.modernfix.ModernFix;
import org.embeddedt.modernfix.duck.IChunkGenerator;
import org.embeddedt.modernfix.duck.IServerLevel;
import org.embeddedt.modernfix.world.StrongholdLocationCache;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={ChunkGeneratorStructureState.class})
public class ChunkGeneratorMixin
implements IChunkGenerator {
    private WeakReference<ServerLevel> mfix$serverLevel;

    @Override
    public void mfix$setAssociatedServerLevel(ServerLevel level) {
        this.mfix$serverLevel = new WeakReference<ServerLevel>(level);
    }

    @Inject(method={"generateRingPositions"}, at={@At(value="HEAD")}, cancellable=true)
    private void useCachedDataIfAvailable(Holder<StructureSet> structureSet, ConcentricRingsStructurePlacement placement, CallbackInfoReturnable<CompletableFuture<List<ChunkPos>>> cir) {
        if (placement.m_204967_() == 0) {
            return;
        }
        ServerLevel level = this.searchLevel();
        if (level == null) {
            return;
        }
        StrongholdLocationCache cache = ((IServerLevel)level).mfix$getStrongholdCache();
        List<ChunkPos> positions = cache.getChunkPosList();
        if (positions.isEmpty()) {
            return;
        }
        ModernFix.LOGGER.debug("Loaded stronghold cache for dimension {} with {} positions", (Object)level.m_46472_().m_135782_(), (Object)positions.size());
        cir.setReturnValue(CompletableFuture.completedFuture(positions));
    }

    private ServerLevel searchLevel() {
        if (this.mfix$serverLevel != null) {
            return (ServerLevel)this.mfix$serverLevel.get();
        }
        return null;
    }

    @Inject(method={"generateRingPositions"}, at={@At(value="RETURN")}, cancellable=true)
    private void saveCachedData(Holder<StructureSet> structureSet, ConcentricRingsStructurePlacement placement, CallbackInfoReturnable<CompletableFuture<List<ChunkPos>>> cir) {
        cir.setReturnValue((Object)((CompletableFuture)cir.getReturnValue()).thenApplyAsync(list -> {
            if (list.size() == 0) {
                return list;
            }
            ServerLevel level = this.searchLevel();
            if (level != null) {
                StrongholdLocationCache cache = ((IServerLevel)level).mfix$getStrongholdCache();
                cache.setChunkPosList((List<ChunkPos>)list);
                ModernFix.LOGGER.debug("Saved stronghold cache for dimension {}", (Object)level.m_46472_().m_135782_());
            }
            return list;
        }, (Executor)Util.m_183991_()));
    }
}

