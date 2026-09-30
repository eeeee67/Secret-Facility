/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.network.syncher.EntityDataAccessor
 *  net.minecraft.network.syncher.EntityDataSerializer
 *  net.minecraft.network.syncher.EntityDataSerializers
 *  net.minecraft.network.syncher.SynchedEntityData
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.NeutralMob
 *  net.minecraft.world.entity.PathfinderMob
 *  net.minecraft.world.entity.monster.CrossbowAttackMob
 *  net.minecraft.world.entity.monster.RangedAttackMob
 *  net.minecraft.world.entity.projectile.Projectile
 *  net.minecraft.world.item.ItemStack
 */
package de.markusbordihn.easynpc.entity.easynpc.data;

import de.markusbordihn.easynpc.data.synched.SynchedDataIndex;
import de.markusbordihn.easynpc.entity.easynpc.EasyNPC;
import de.markusbordihn.easynpc.entity.easynpc.handlers.AttackHandler;
import java.util.EnumMap;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializer;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.NeutralMob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.monster.CrossbowAttackMob;
import net.minecraft.world.entity.monster.RangedAttackMob;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.ItemStack;

public interface AttackData<E extends PathfinderMob>
extends EasyNPC<E>,
NeutralMob,
RangedAttackMob,
CrossbowAttackMob {
    public static final String DATA_AGGRESSIVE_TAG = "Aggressive";

    public static void registerSyncedAttackData(EnumMap<SynchedDataIndex, EntityDataAccessor<?>> map, Class<? extends Entity> entityClass) {
        log.info("- Registering Synched Attack Data for {}.", (Object)entityClass.getSimpleName());
        map.put(SynchedDataIndex.ATTACK_IS_AGGRESSIVE, SynchedEntityData.m_135353_(entityClass, (EntityDataSerializer)EntityDataSerializers.f_135035_));
        map.put(SynchedDataIndex.ATTACK_IS_CHARGING_CROSSBOW, SynchedEntityData.m_135353_(entityClass, (EntityDataSerializer)EntityDataSerializers.f_135035_));
    }

    public int getAttackAnimationTick();

    default public boolean getDefaultAggression() {
        return false;
    }

    default public boolean isAggressive() {
        return (Boolean)this.getSynchedEntityData(SynchedDataIndex.ATTACK_IS_AGGRESSIVE);
    }

    default public void setAggressive(Boolean aggressive) {
        this.setSynchedEntityData(SynchedDataIndex.ATTACK_IS_AGGRESSIVE, aggressive);
    }

    default public boolean isChargingCrossbow() {
        return (Boolean)this.getSynchedEntityData(SynchedDataIndex.ATTACK_IS_CHARGING_CROSSBOW);
    }

    default public void m_6136_(boolean isCharging) {
        this.setSynchedEntityData(SynchedDataIndex.ATTACK_IS_CHARGING_CROSSBOW, isCharging);
    }

    default public void m_5811_(LivingEntity livingEntity, ItemStack itemStack, Projectile projectile, float rangeFactor) {
        this.m_32322_(this.getLivingEntity(), livingEntity, projectile, rangeFactor, 1.6f);
    }

    default public void m_6504_(LivingEntity livingEntity, float damage) {
        AttackHandler.performDefaultRangedAttack(this.getLivingEntity(), livingEntity, damage);
    }

    default public void defineSynchedAttackData() {
        this.defineSynchedEntityData(SynchedDataIndex.ATTACK_IS_AGGRESSIVE, this.getDefaultAggression());
        this.defineSynchedEntityData(SynchedDataIndex.ATTACK_IS_CHARGING_CROSSBOW, false);
    }

    default public void addAdditionalAttackData(CompoundTag compoundTag) {
        compoundTag.m_128379_(DATA_AGGRESSIVE_TAG, this.isAggressive());
    }

    default public void readAdditionalAttackData(CompoundTag compoundTag) {
        if (compoundTag.m_128441_(DATA_AGGRESSIVE_TAG)) {
            this.setAggressive(compoundTag.m_128471_(DATA_AGGRESSIVE_TAG));
        }
    }
}

