/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.SectionPos
 *  net.minecraft.network.protocol.game.ClientboundLevelChunkWithLightPacket
 *  net.minecraft.server.level.ChunkMap
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.level.ChunkPos
 *  net.minecraft.world.level.entity.EntityAccess
 *  org.apache.commons.lang3.mutable.MutableObject
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.Redirect
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package com.railwayteam.railways.mixin.conductor_possession;

import com.railwayteam.railways.content.conductor.ConductorEntity;
import com.railwayteam.railways.content.conductor.ConductorPossessionController;
import net.minecraft.core.SectionPos;
import net.minecraft.network.protocol.game.ClientboundLevelChunkWithLightPacket;
import net.minecraft.server.level.ChunkMap;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.entity.EntityAccess;
import org.apache.commons.lang3.mutable.MutableObject;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={ChunkMap.class}, priority=1200)
public abstract class ChunkMapMixin {
    @Shadow
    int f_140126_;

    @Shadow
    protected abstract void m_183754_(ServerPlayer var1, ChunkPos var2, MutableObject<ClientboundLevelChunkWithLightPacket> var3, boolean var4, boolean var5);

    @Redirect(method={"getPlayers", "lambda$setViewDistance$0", "m_ntjylyau", "method_17219"}, at=@At(value="INVOKE", target="Lnet/minecraft/server/level/ServerPlayer;getLastSectionPos()Lnet/minecraft/core/SectionPos;"))
    private SectionPos securitycraft$getCameraSectionPos(ServerPlayer player) {
        if (ConductorPossessionController.isPossessingConductor((Entity)player) || player.m_8954_().getClass().getName().equals("net.geforcemods.securitycraft.entity.camera.SecurityCamera")) {
            return SectionPos.m_235861_((EntityAccess)player.m_8954_());
        }
        return player.m_8965_();
    }

    @Inject(method={"move"}, at={@At(value="TAIL")})
    private void securitycraft$trackCameraLoadedChunks(ServerPlayer player, CallbackInfo callback) {
        Entity entity = player.m_8954_();
        if (entity instanceof ConductorEntity) {
            ConductorEntity camera = (ConductorEntity)entity;
            if (!camera.hasSentChunks()) {
                SectionPos pos;
                SectionPos oldPos = camera.oldSectionPos;
                camera.oldSectionPos = pos = SectionPos.m_235861_((EntityAccess)camera);
                for (int i = pos.m_123170_() - this.f_140126_ - 1; i <= pos.m_123170_() + this.f_140126_ + 1; ++i) {
                    for (int j = pos.m_123222_() - this.f_140126_ - 1; j <= pos.m_123222_() + this.f_140126_ + 1; ++j) {
                        if (oldPos != null) {
                            this.m_183754_(player, new ChunkPos(i, j), (MutableObject<ClientboundLevelChunkWithLightPacket>)new MutableObject(), ChunkMap.m_200878_((int)i, (int)j, (int)oldPos.m_123170_(), (int)oldPos.m_123222_(), (int)this.f_140126_), ChunkMap.m_200878_((int)i, (int)j, (int)pos.m_123170_(), (int)pos.m_123222_(), (int)this.f_140126_));
                            continue;
                        }
                        if (!ChunkMap.m_200878_((int)i, (int)j, (int)pos.m_123170_(), (int)pos.m_123222_(), (int)this.f_140126_)) continue;
                        this.m_183754_(player, new ChunkPos(i, j), (MutableObject<ClientboundLevelChunkWithLightPacket>)new MutableObject(), false, true);
                    }
                }
                camera.setHasSentChunks(true);
            }
        } else if (ConductorEntity.hasRecentlyDismounted((Player)player)) {
            SectionPos pos = player.m_8965_();
            for (int i = pos.m_123170_() - this.f_140126_; i <= pos.m_123170_() + this.f_140126_; ++i) {
                for (int j = pos.m_123222_() - this.f_140126_; j <= pos.m_123222_() + this.f_140126_; ++j) {
                    this.m_183754_(player, new ChunkPos(i, j), (MutableObject<ClientboundLevelChunkWithLightPacket>)new MutableObject(), false, true);
                }
            }
        }
    }
}

