/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.injector.ModifyExpressionValue
 *  net.minecraft.core.BlockPos
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.server.level.TicketType
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.level.ChunkPos
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 */
package org.embeddedt.modernfix.common.mixin.perf.remove_spawn_chunks;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.TicketType;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.ChunkPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value={Entity.class})
public class EntityMixin {
    @ModifyExpressionValue(method={"findDimensionEntryPoint"}, at={@At(value="INVOKE", target="Lnet/minecraft/server/level/ServerLevel;getSharedSpawnPos()Lnet/minecraft/core/BlockPos;")}, require=0)
    private BlockPos mfix$triggerChunkloadAtSpawnPos(BlockPos spawnPos, ServerLevel destination) {
        if (destination.m_46472_() == ServerLevel.f_46428_ && !destination.m_7232_(spawnPos.m_123341_() >> 4, spawnPos.m_123343_() >> 4)) {
            BlockPos key = spawnPos.m_7949_();
            destination.m_7726_().m_8387_(TicketType.f_9447_, new ChunkPos(key), 3, (Object)key);
            destination.m_46865_(key);
        }
        return spawnPos;
    }
}

