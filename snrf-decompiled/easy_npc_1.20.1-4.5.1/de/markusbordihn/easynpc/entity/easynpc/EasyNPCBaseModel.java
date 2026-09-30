/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.network.syncher.EntityDataAccessor
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.PathfinderMob
 */
package de.markusbordihn.easynpc.entity.easynpc;

import de.markusbordihn.easynpc.data.synched.SynchedDataIndex;
import de.markusbordihn.easynpc.entity.easynpc.EasyNPCBase;
import de.markusbordihn.easynpc.entity.easynpc.data.ModelData;
import de.markusbordihn.easynpc.entity.easynpc.data.ScaleData;
import java.util.EnumMap;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.PathfinderMob;

public interface EasyNPCBaseModel<E extends PathfinderMob>
extends EasyNPCBase<E>,
ModelData<E>,
ScaleData<E> {
    public static void registerEasyNPCDataSerializers() {
        log.info("Register model data serializers for ...");
        ModelData.registerModelDataSerializer();
    }

    public static void registerEasyNPCSyncedData(EnumMap<SynchedDataIndex, EntityDataAccessor<?>> map, Class<? extends Entity> entityClass) {
        ModelData.registerSyncedModelData(map, entityClass);
        ScaleData.registerSyncedScaleData(map, entityClass);
    }

    default public void defineEasyNPCBaseModelSyncedData() {
        ScaleData scaleData;
        ModelData modelData = this.getEasyNPCModelData();
        if (modelData != null) {
            modelData.defineSynchedModelData();
        }
        if ((scaleData = this.getEasyNPCScaleData()) != null) {
            scaleData.defineSynchedScaleData();
        }
    }

    default public void addEasyNPCBaseModelAdditionalSaveData(CompoundTag compoundTag) {
        ScaleData scaleData;
        ModelData modelData = this.getEasyNPCModelData();
        if (modelData != null) {
            modelData.addAdditionalModelData(compoundTag);
        }
        if ((scaleData = this.getEasyNPCScaleData()) != null) {
            scaleData.addAdditionalScaleData(compoundTag);
        }
    }

    default public void readEasyNPCBaseModelAdditionalSaveData(CompoundTag compoundTag) {
        ScaleData scaleData;
        ModelData modelData = this.getEasyNPCModelData();
        if (modelData != null) {
            modelData.readAdditionalModelData(compoundTag);
        }
        if ((scaleData = this.getEasyNPCScaleData()) != null) {
            scaleData.readAdditionalScaleData(compoundTag);
        }
    }
}

