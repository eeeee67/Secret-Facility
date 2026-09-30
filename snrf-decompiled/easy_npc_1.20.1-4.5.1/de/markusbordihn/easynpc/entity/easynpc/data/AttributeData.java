/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.nbt.Tag
 *  net.minecraft.network.syncher.EntityDataAccessor
 *  net.minecraft.network.syncher.EntityDataSerializer
 *  net.minecraft.network.syncher.EntityDataSerializers
 *  net.minecraft.network.syncher.SynchedEntityData
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.PathfinderMob
 *  net.minecraft.world.entity.ai.attributes.Attribute
 */
package de.markusbordihn.easynpc.entity.easynpc.data;

import de.markusbordihn.easynpc.data.synched.SynchedDataIndex;
import de.markusbordihn.easynpc.entity.easynpc.EasyNPC;
import java.util.EnumMap;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializer;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.Attribute;

public interface AttributeData<E extends PathfinderMob>
extends EasyNPC<E> {
    public static final String EASY_NPC_DATA_ATTRIBUTE_TAG = "EntityAttribute";
    public static final String EASY_NPC_DATA_ATTRIBUTE_CAN_BE_LEASHED_TAG = "CanBeLeashed";
    public static final String EASY_NPC_DATA_ATTRIBUTE_CAN_FLOAT_TAG = "CanFloat";
    public static final String EASY_NPC_DATA_ATTRIBUTE_CAN_CLOSE_DOOR_TAG = "CanCloseDoor";
    public static final String EASY_NPC_DATA_ATTRIBUTE_CAN_OPEN_DOOR_TAG = "CanOpenDoor";
    public static final String EASY_NPC_DATA_ATTRIBUTE_CAN_PASS_DOOR_TAG = "CanPassDoor";
    public static final String EASY_NPC_DATA_ATTRIBUTE_CAN_USE_NETHER_PORTAL_TAG = "CanUseNetherPortal";
    public static final String EASY_NPC_DATA_ATTRIBUTE_FREEFALL_TAG = "Freefall";
    public static final String EASY_NPC_DATA_ATTRIBUTE_IS_ATTACKABLE_TAG = "IsAttackable";
    public static final String EASY_NPC_DATA_ATTRIBUTE_IS_PUSHABLE_TAG = "IsPushable";
    public static final String EASY_NPC_DATA_ATTRIBUTE_PUSH_ENTITIES_TAG = "PushEntities";
    public static final String EASY_NPC_DATA_ATTRIBUTE_LIGHT_LEVEL_TAG = "LightLevel";

    public static void registerSyncedAttributeData(EnumMap<SynchedDataIndex, EntityDataAccessor<?>> map, Class<? extends Entity> entityClass) {
        log.info("- Registering Synched Attribute Data for {}.", (Object)entityClass.getSimpleName());
        map.put(SynchedDataIndex.ATTRIBUTE_DATA_LOADED, SynchedEntityData.m_135353_(entityClass, (EntityDataSerializer)EntityDataSerializers.f_135035_));
        map.put(SynchedDataIndex.ATTRIBUTE_CAN_BE_LEASHED, SynchedEntityData.m_135353_(entityClass, (EntityDataSerializer)EntityDataSerializers.f_135035_));
        map.put(SynchedDataIndex.ATTRIBUTE_CAN_FLOAT, SynchedEntityData.m_135353_(entityClass, (EntityDataSerializer)EntityDataSerializers.f_135035_));
        map.put(SynchedDataIndex.ATTRIBUTE_CAN_CLOSE_DOOR, SynchedEntityData.m_135353_(entityClass, (EntityDataSerializer)EntityDataSerializers.f_135035_));
        map.put(SynchedDataIndex.ATTRIBUTE_CAN_OPEN_DOOR, SynchedEntityData.m_135353_(entityClass, (EntityDataSerializer)EntityDataSerializers.f_135035_));
        map.put(SynchedDataIndex.ATTRIBUTE_CAN_PASS_DOOR, SynchedEntityData.m_135353_(entityClass, (EntityDataSerializer)EntityDataSerializers.f_135035_));
        map.put(SynchedDataIndex.ATTRIBUTE_CAN_USE_NETHER_PORTAL, SynchedEntityData.m_135353_(entityClass, (EntityDataSerializer)EntityDataSerializers.f_135035_));
        map.put(SynchedDataIndex.ATTRIBUTE_FREEFALL, SynchedEntityData.m_135353_(entityClass, (EntityDataSerializer)EntityDataSerializers.f_135035_));
        map.put(SynchedDataIndex.ATTRIBUTE_IS_ATTACKABLE, SynchedEntityData.m_135353_(entityClass, (EntityDataSerializer)EntityDataSerializers.f_135035_));
        map.put(SynchedDataIndex.ATTRIBUTE_IS_PUSHABLE, SynchedEntityData.m_135353_(entityClass, (EntityDataSerializer)EntityDataSerializers.f_135035_));
        map.put(SynchedDataIndex.ATTRIBUTE_PUSH_ENTITIES, SynchedEntityData.m_135353_(entityClass, (EntityDataSerializer)EntityDataSerializers.f_135035_));
        map.put(SynchedDataIndex.ATTRIBUTE_LIGHT_LEVEL, SynchedEntityData.m_135353_(entityClass, (EntityDataSerializer)EntityDataSerializers.f_135028_));
    }

    default public void setBaseAttribute(Attribute attribute, double value) {
        if (attribute == null || this.getLivingEntity().m_21051_(attribute) == null) {
            return;
        }
        this.getLivingEntity().m_21051_(attribute).m_22100_(value);
    }

    default public double getBaseAttribute(Attribute attribute) {
        if (attribute == null || this.getLivingEntity().m_21051_(attribute) == null) {
            return 0.0;
        }
        return this.getLivingEntity().m_21051_(attribute).m_22115_();
    }

    default public boolean getAttributeDataLoaded() {
        return (Boolean)this.getSynchedEntityData(SynchedDataIndex.ATTRIBUTE_DATA_LOADED);
    }

    default public void setAttributeDataLoaded(boolean loaded) {
        this.setSynchedEntityData(SynchedDataIndex.ATTRIBUTE_DATA_LOADED, loaded);
    }

    default public boolean getAttributeCanBeLeashed() {
        return (Boolean)this.getSynchedEntityData(SynchedDataIndex.ATTRIBUTE_CAN_BE_LEASHED);
    }

    default public void setAttributeCanBeLeashed(boolean canBeLeashed) {
        this.setSynchedEntityData(SynchedDataIndex.ATTRIBUTE_CAN_BE_LEASHED, canBeLeashed);
    }

    default public boolean getAttributeCanFloat() {
        return (Boolean)this.getSynchedEntityData(SynchedDataIndex.ATTRIBUTE_CAN_FLOAT);
    }

    default public void setAttributeCanFloat(boolean canFloat) {
        this.setSynchedEntityData(SynchedDataIndex.ATTRIBUTE_CAN_FLOAT, canFloat);
    }

    default public boolean getAttributeCanCloseDoor() {
        return (Boolean)this.getSynchedEntityData(SynchedDataIndex.ATTRIBUTE_CAN_CLOSE_DOOR);
    }

    default public void setAttributeCanCloseDoor(boolean canCloseDoor) {
        this.setSynchedEntityData(SynchedDataIndex.ATTRIBUTE_CAN_CLOSE_DOOR, canCloseDoor);
    }

    default public boolean getAttributeCanOpenDoor() {
        return (Boolean)this.getSynchedEntityData(SynchedDataIndex.ATTRIBUTE_CAN_OPEN_DOOR);
    }

    default public void setAttributeCanOpenDoor(boolean canOpenDoor) {
        this.setSynchedEntityData(SynchedDataIndex.ATTRIBUTE_CAN_OPEN_DOOR, canOpenDoor);
    }

    default public boolean getAttributeCanPassDoor() {
        return (Boolean)this.getSynchedEntityData(SynchedDataIndex.ATTRIBUTE_CAN_PASS_DOOR);
    }

    default public void setAttributeCanPassDoor(boolean canPassDoor) {
        this.setSynchedEntityData(SynchedDataIndex.ATTRIBUTE_CAN_PASS_DOOR, canPassDoor);
    }

    default public boolean getAttributeCanUseNetherPortal() {
        return (Boolean)this.getSynchedEntityData(SynchedDataIndex.ATTRIBUTE_CAN_USE_NETHER_PORTAL);
    }

    default public void setAttributeCanUseNetherPortal(boolean canUseNetherPortal) {
        this.setSynchedEntityData(SynchedDataIndex.ATTRIBUTE_CAN_USE_NETHER_PORTAL, canUseNetherPortal);
    }

    default public boolean getAttributeFreefall() {
        return (Boolean)this.getSynchedEntityData(SynchedDataIndex.ATTRIBUTE_FREEFALL);
    }

    default public void setAttributeFreefall(boolean freefall) {
        this.setSynchedEntityData(SynchedDataIndex.ATTRIBUTE_FREEFALL, freefall);
    }

    default public boolean getAttributeIsAttackable() {
        return (Boolean)this.getSynchedEntityData(SynchedDataIndex.ATTRIBUTE_IS_ATTACKABLE);
    }

    default public void setAttributeIsAttackable(boolean isAttackable) {
        this.setSynchedEntityData(SynchedDataIndex.ATTRIBUTE_IS_ATTACKABLE, isAttackable);
    }

    default public boolean getAttributeIsPushable() {
        return (Boolean)this.getSynchedEntityData(SynchedDataIndex.ATTRIBUTE_IS_PUSHABLE);
    }

    default public void setAttributeIsPushable(boolean isPushable) {
        this.setSynchedEntityData(SynchedDataIndex.ATTRIBUTE_IS_PUSHABLE, isPushable);
    }

    default public boolean getAttributePushEntities() {
        return (Boolean)this.getSynchedEntityData(SynchedDataIndex.ATTRIBUTE_PUSH_ENTITIES);
    }

    default public void setAttributePushEntities(boolean pushEntities) {
        this.setSynchedEntityData(SynchedDataIndex.ATTRIBUTE_PUSH_ENTITIES, pushEntities);
    }

    default public int getAttributeLightLevel() {
        return (Integer)this.getSynchedEntityData(SynchedDataIndex.ATTRIBUTE_LIGHT_LEVEL);
    }

    default public void setAttributeLightLevel(int lightLevel) {
        this.setSynchedEntityData(SynchedDataIndex.ATTRIBUTE_LIGHT_LEVEL, lightLevel);
    }

    default public boolean getAttributeSilent() {
        return this.getEntity().m_20067_();
    }

    default public void setAttributeSilent(boolean silent) {
        this.getEntity().m_20225_(silent);
    }

    default public void registerDefaultAttributeData(Enum<?> variant) {
        this.setAttributeDataLoaded(true);
    }

    default public void defineSynchedAttributeData() {
        this.defineSynchedEntityData(SynchedDataIndex.ATTRIBUTE_DATA_LOADED, false);
        this.defineSynchedEntityData(SynchedDataIndex.ATTRIBUTE_CAN_BE_LEASHED, false);
        this.defineSynchedEntityData(SynchedDataIndex.ATTRIBUTE_CAN_FLOAT, false);
        this.defineSynchedEntityData(SynchedDataIndex.ATTRIBUTE_CAN_CLOSE_DOOR, false);
        this.defineSynchedEntityData(SynchedDataIndex.ATTRIBUTE_CAN_OPEN_DOOR, false);
        this.defineSynchedEntityData(SynchedDataIndex.ATTRIBUTE_CAN_PASS_DOOR, false);
        this.defineSynchedEntityData(SynchedDataIndex.ATTRIBUTE_CAN_USE_NETHER_PORTAL, false);
        this.defineSynchedEntityData(SynchedDataIndex.ATTRIBUTE_FREEFALL, false);
        this.defineSynchedEntityData(SynchedDataIndex.ATTRIBUTE_IS_ATTACKABLE, false);
        this.defineSynchedEntityData(SynchedDataIndex.ATTRIBUTE_IS_PUSHABLE, false);
        this.defineSynchedEntityData(SynchedDataIndex.ATTRIBUTE_PUSH_ENTITIES, false);
        this.defineSynchedEntityData(SynchedDataIndex.ATTRIBUTE_LIGHT_LEVEL, 7);
    }

    default public void addAdditionalAttributeData(CompoundTag compoundTag) {
        CompoundTag attributeTag = new CompoundTag();
        attributeTag.m_128379_(EASY_NPC_DATA_ATTRIBUTE_CAN_BE_LEASHED_TAG, this.getAttributeCanBeLeashed());
        attributeTag.m_128379_(EASY_NPC_DATA_ATTRIBUTE_CAN_FLOAT_TAG, this.getAttributeCanFloat());
        attributeTag.m_128379_(EASY_NPC_DATA_ATTRIBUTE_CAN_CLOSE_DOOR_TAG, this.getAttributeCanCloseDoor());
        attributeTag.m_128379_(EASY_NPC_DATA_ATTRIBUTE_CAN_OPEN_DOOR_TAG, this.getAttributeCanOpenDoor());
        attributeTag.m_128379_(EASY_NPC_DATA_ATTRIBUTE_CAN_PASS_DOOR_TAG, this.getAttributeCanPassDoor());
        attributeTag.m_128379_(EASY_NPC_DATA_ATTRIBUTE_CAN_USE_NETHER_PORTAL_TAG, this.getAttributeCanUseNetherPortal());
        attributeTag.m_128379_(EASY_NPC_DATA_ATTRIBUTE_FREEFALL_TAG, this.getAttributeFreefall());
        attributeTag.m_128379_(EASY_NPC_DATA_ATTRIBUTE_IS_ATTACKABLE_TAG, this.getAttributeIsAttackable());
        attributeTag.m_128379_(EASY_NPC_DATA_ATTRIBUTE_IS_PUSHABLE_TAG, this.getAttributeIsPushable());
        attributeTag.m_128379_(EASY_NPC_DATA_ATTRIBUTE_PUSH_ENTITIES_TAG, this.getAttributePushEntities());
        attributeTag.m_128405_(EASY_NPC_DATA_ATTRIBUTE_LIGHT_LEVEL_TAG, this.getAttributeLightLevel());
        compoundTag.m_128365_(EASY_NPC_DATA_ATTRIBUTE_TAG, (Tag)attributeTag);
    }

    default public void readAdditionalAttributeData(CompoundTag compoundTag) {
        if (!compoundTag.m_128441_(EASY_NPC_DATA_ATTRIBUTE_TAG)) {
            return;
        }
        CompoundTag attributeTag = compoundTag.m_128469_(EASY_NPC_DATA_ATTRIBUTE_TAG);
        this.setAttributeCanBeLeashed(attributeTag.m_128471_(EASY_NPC_DATA_ATTRIBUTE_CAN_BE_LEASHED_TAG));
        this.setAttributeCanFloat(attributeTag.m_128471_(EASY_NPC_DATA_ATTRIBUTE_CAN_FLOAT_TAG));
        this.setAttributeCanCloseDoor(attributeTag.m_128471_(EASY_NPC_DATA_ATTRIBUTE_CAN_CLOSE_DOOR_TAG));
        this.setAttributeCanOpenDoor(attributeTag.m_128471_(EASY_NPC_DATA_ATTRIBUTE_CAN_OPEN_DOOR_TAG));
        this.setAttributeCanPassDoor(attributeTag.m_128471_(EASY_NPC_DATA_ATTRIBUTE_CAN_PASS_DOOR_TAG));
        this.setAttributeCanUseNetherPortal(attributeTag.m_128471_(EASY_NPC_DATA_ATTRIBUTE_CAN_USE_NETHER_PORTAL_TAG));
        this.setAttributeFreefall(attributeTag.m_128471_(EASY_NPC_DATA_ATTRIBUTE_FREEFALL_TAG));
        this.setAttributeIsAttackable(attributeTag.m_128471_(EASY_NPC_DATA_ATTRIBUTE_IS_ATTACKABLE_TAG));
        this.setAttributeIsPushable(attributeTag.m_128471_(EASY_NPC_DATA_ATTRIBUTE_IS_PUSHABLE_TAG));
        this.setAttributePushEntities(attributeTag.m_128471_(EASY_NPC_DATA_ATTRIBUTE_PUSH_ENTITIES_TAG));
        this.setAttributeLightLevel(attributeTag.m_128451_(EASY_NPC_DATA_ATTRIBUTE_LIGHT_LEVEL_TAG));
        this.setAttributeDataLoaded(true);
    }
}

