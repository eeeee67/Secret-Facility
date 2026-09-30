/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.world.entity.MobCategory
 *  net.minecraft.world.entity.PathfinderMob
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.ItemStack
 */
package de.markusbordihn.easynpc.entity.easynpc.data;

import de.markusbordihn.easynpc.entity.easynpc.EasyNPC;
import de.markusbordihn.easynpc.entity.easynpc.data.ObjectiveData;
import de.markusbordihn.easynpc.entity.easynpc.data.OwnerData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

public interface SpawnData<T extends PathfinderMob>
extends EasyNPC<T> {
    public static final MobCategory CATEGORY = MobCategory.MISC;

    default public void onInitialSpawn(ServerLevel level, Player player, ItemStack itemStack) {
        ObjectiveData objectiveData;
        if (player != null) {
            log.debug("Set owner {} for {} ...", (Object)player, (Object)this);
            OwnerData ownerData = this.getEasyNPCOwnerData();
            if (ownerData != null) {
                ownerData.setOwnerUUID(player.m_20148_());
            }
        }
        if ((objectiveData = this.getEasyNPCObjectiveData()) != null) {
            objectiveData.registerStandardObjectives();
        }
    }
}

