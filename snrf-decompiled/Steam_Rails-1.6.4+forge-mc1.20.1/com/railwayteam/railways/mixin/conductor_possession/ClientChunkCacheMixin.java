/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.multiplayer.ClientChunkCache
 *  net.minecraft.client.multiplayer.ClientChunkCache$Storage
 *  net.minecraft.client.multiplayer.ClientLevel
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.network.FriendlyByteBuf
 *  net.minecraft.network.protocol.game.ClientboundLevelChunkPacketData$BlockEntityTagOutput
 *  net.minecraft.world.level.ChunkPos
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.chunk.ChunkStatus
 *  net.minecraft.world.level.chunk.LevelChunk
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.Slice
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package com.railwayteam.railways.mixin.conductor_possession;

import com.railwayteam.railways.content.conductor.ClientHandler;
import com.railwayteam.railways.content.conductor.ConductorPossessionController;
import com.railwayteam.railways.util.Utils;
import java.util.Objects;
import java.util.function.Consumer;
import net.minecraft.client.multiplayer.ClientChunkCache;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.protocol.game.ClientboundLevelChunkPacketData;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.chunk.ChunkStatus;
import net.minecraft.world.level.chunk.LevelChunk;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Slice;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={ClientChunkCache.class}, priority=1200)
public abstract class ClientChunkCacheMixin {
    @Shadow
    volatile ClientChunkCache.Storage f_104410_;
    @Shadow
    @Final
    ClientLevel f_104411_;

    private ClientChunkCache.Storage newStorage(int viewDistance) {
        ClientChunkCacheMixin clientChunkCacheMixin = this;
        if (clientChunkCacheMixin instanceof ClientChunkCache) {
            ClientChunkCache cache;
            ClientChunkCache clientChunkCache = cache = (ClientChunkCache)clientChunkCacheMixin;
            Objects.requireNonNull(clientChunkCache);
            return new ClientChunkCache.Storage(clientChunkCache, viewDistance);
        }
        return null;
    }

    @Shadow
    private static boolean m_104438_(LevelChunk chunk, int x, int z) {
        throw new IllegalStateException("Shadowing isValidChunk did not work!");
    }

    @Inject(method={"<init>"}, at={@At(value="TAIL")})
    public void railways$securitycraft$onInit(ClientLevel level, int viewDistance, CallbackInfo ci) {
        ConductorPossessionController.setCameraStorage(this.newStorage(Math.max(2, viewDistance) + 3));
    }

    @Inject(method={"updateViewRadius"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/multiplayer/ClientChunkCache$Storage;<init>(Lnet/minecraft/client/multiplayer/ClientChunkCache;I)V")})
    public void railways$securitycraft$onUpdateViewRadius(int viewDistance, CallbackInfo ci) {
        ClientChunkCache.Storage oldStorage = ConductorPossessionController.getCameraStorage();
        ClientChunkCache.Storage newStorage = this.newStorage(Math.max(2, viewDistance) + 3);
        newStorage.f_104469_ = oldStorage.f_104469_;
        newStorage.f_104470_ = oldStorage.f_104470_;
        for (int i = 0; i < oldStorage.f_104466_.length(); ++i) {
            LevelChunk chunk = (LevelChunk)oldStorage.f_104466_.get(i);
            if (chunk == null) continue;
            ChunkPos pos = chunk.m_7697_();
            if (!newStorage.m_104500_(pos.f_45578_, pos.f_45579_)) continue;
            newStorage.m_104484_(newStorage.m_104481_(pos.f_45578_, pos.f_45579_), chunk);
        }
        ConductorPossessionController.setCameraStorage(newStorage);
    }

    @Inject(method={"drop"}, at={@At(value="HEAD")})
    public void railways$securitycraft$onDrop(int x, int z, CallbackInfo ci) {
        int i;
        LevelChunk chunk;
        ClientChunkCache.Storage cameraStorage = ConductorPossessionController.getCameraStorage();
        if (cameraStorage.m_104500_(x, z) && (chunk = cameraStorage.m_104479_(i = cameraStorage.m_104481_(x, z))) != null && chunk.m_7697_().f_45578_ == x && chunk.m_7697_().f_45579_ == z) {
            Utils.postChunkEventClient(chunk, false);
            cameraStorage.m_104487_(i, chunk, null);
        }
    }

    @Inject(method={"replaceWithPacketData"}, at={@At(value="HEAD")}, cancellable=true)
    private void railways$securitycraft$onReplace(int x, int z, FriendlyByteBuf buffer, CompoundTag chunkTag, Consumer<ClientboundLevelChunkPacketData.BlockEntityTagOutput> tagOutputConsumer, CallbackInfoReturnable<LevelChunk> callback) {
        ClientChunkCache.Storage cameraStorage = ConductorPossessionController.getCameraStorage();
        if (ClientHandler.isPlayerMountedOnCamera() && cameraStorage.m_104500_(x, z)) {
            int index = cameraStorage.m_104481_(x, z);
            LevelChunk chunk = cameraStorage.m_104479_(index);
            ChunkPos chunkPos = new ChunkPos(x, z);
            if (!ClientChunkCacheMixin.m_104438_(chunk, x, z)) {
                chunk = new LevelChunk((Level)this.f_104411_, chunkPos);
                chunk.m_187971_(buffer, chunkTag, tagOutputConsumer);
                cameraStorage.m_104484_(index, chunk);
            } else {
                chunk.m_187971_(buffer, chunkTag, tagOutputConsumer);
            }
            this.f_104411_.m_171649_(chunkPos);
            Utils.postChunkEventClient(chunk, true);
            callback.setReturnValue((Object)chunk);
        }
    }

    @Inject(method={"getChunk(IILnet/minecraft/world/level/chunk/ChunkStatus;Z)Lnet/minecraft/world/level/chunk/LevelChunk;"}, slice={@Slice(from=@At(value="RETURN", ordinal=1))}, at={@At(value="RETURN")}, cancellable=true)
    private void railways$securitycraft$onGetChunk(int x, int z, ChunkStatus requiredStatus, boolean load, CallbackInfoReturnable<LevelChunk> callback) {
        LevelChunk chunk;
        if (ClientHandler.isPlayerMountedOnCamera() && ConductorPossessionController.getCameraStorage().m_104500_(x, z) && (chunk = ConductorPossessionController.getCameraStorage().m_104479_(ConductorPossessionController.getCameraStorage().m_104481_(x, z))) != null && chunk.m_7697_().f_45578_ == x && chunk.m_7697_().f_45579_ == z) {
            callback.setReturnValue((Object)chunk);
        }
    }
}

