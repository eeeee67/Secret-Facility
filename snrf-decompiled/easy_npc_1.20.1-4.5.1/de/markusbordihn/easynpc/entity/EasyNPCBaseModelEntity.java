/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.world.entity.EntityDimensions
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.PathfinderMob
 *  net.minecraft.world.entity.Pose
 *  net.minecraft.world.level.Level
 */
package de.markusbordihn.easynpc.entity;

import de.markusbordihn.easynpc.entity.EasyNPCBaseEntity;
import de.markusbordihn.easynpc.entity.easynpc.EasyNPCBaseModel;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.level.Level;

public class EasyNPCBaseModelEntity<E extends PathfinderMob>
extends EasyNPCBaseEntity<E>
implements EasyNPCBaseModel<E> {
    public EasyNPCBaseModelEntity(EntityType<? extends PathfinderMob> entityType, Level level, Enum<?> variant) {
        super(entityType, level, variant);
    }

    public EntityDimensions m_6972_(Pose pose) {
        float scaleXZ = (this.getScaleX().floatValue() > this.getScaleZ().floatValue() ? this.getScaleX() : this.getScaleZ()).floatValue();
        return super.m_6972_(pose).m_20390_(scaleXZ, this.getScaleY().floatValue());
    }

    @Override
    protected void m_8097_() {
        super.m_8097_();
        this.defineEasyNPCBaseModelSyncedData();
    }

    @Override
    public void m_7380_(CompoundTag compoundTag) {
        super.m_7380_(compoundTag);
        this.addEasyNPCBaseModelAdditionalSaveData(compoundTag);
    }

    @Override
    public void m_7378_(CompoundTag compoundTag) {
        super.m_7378_(compoundTag);
        this.readEasyNPCBaseModelAdditionalSaveData(compoundTag);
    }

    static {
        EasyNPCBaseModel.registerEasyNPCDataSerializers();
        EasyNPCBaseModel.registerEasyNPCSyncedData(entityDataAccessorMap, EasyNPCBaseModelEntity.class);
    }
}

