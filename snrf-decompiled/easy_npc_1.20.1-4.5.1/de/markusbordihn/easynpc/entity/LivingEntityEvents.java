/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.world.entity.LivingEntity
 */
package de.markusbordihn.easynpc.entity;

import de.markusbordihn.easynpc.entity.LivingEntityManager;
import de.markusbordihn.easynpc.entity.easynpc.EasyNPC;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;

public class LivingEntityEvents {
    protected LivingEntityEvents() {
    }

    public static void handleLivingEntityJoinEvent(LivingEntity livingEntity) {
        if (livingEntity == null) {
            return;
        }
        if (livingEntity instanceof EasyNPC) {
            EasyNPC easyNPC = (EasyNPC)livingEntity;
            LivingEntityManager.addEasyNPC(easyNPC);
        } else if (livingEntity instanceof ServerPlayer) {
            ServerPlayer serverPlayer = (ServerPlayer)livingEntity;
            LivingEntityManager.addServerPlayer(serverPlayer);
        } else {
            LivingEntityManager.addLivingEntity(livingEntity);
        }
    }

    public static void handleLivingEntityLeaveEvent(LivingEntity livingEntity) {
        if (livingEntity == null) {
            return;
        }
        if (livingEntity instanceof EasyNPC) {
            EasyNPC easyNPC = (EasyNPC)livingEntity;
            LivingEntityManager.removeEasyNPC(easyNPC);
        } else if (livingEntity instanceof ServerPlayer) {
            ServerPlayer serverPlayer = (ServerPlayer)livingEntity;
            LivingEntityManager.removeServerPlayer(serverPlayer);
        } else {
            LivingEntityManager.removeLivingEntity(livingEntity);
        }
    }
}

