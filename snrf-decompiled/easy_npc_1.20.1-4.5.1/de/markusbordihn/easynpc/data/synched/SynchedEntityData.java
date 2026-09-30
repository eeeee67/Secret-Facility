/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.syncher.EntityDataAccessor
 *  net.minecraft.network.syncher.EntityDataSerializer
 *  net.minecraft.network.syncher.SynchedEntityData
 *  net.minecraft.world.entity.Entity
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package de.markusbordihn.easynpc.data.synched;

import de.markusbordihn.easynpc.data.synched.SynchedDataIndex;
import java.util.Map;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializer;
import net.minecraft.world.entity.Entity;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class SynchedEntityData {
    private static final Logger log = LogManager.getLogger((String)"Easy NPC");
    private final Entity entity;
    private final Class<? extends Entity> entityClass;
    private final Map<SynchedDataIndex, EntityDataAccessor<?>> entityDataAccessorMap;

    public SynchedEntityData(Entity entity, Map<SynchedDataIndex, EntityDataAccessor<?>> entityDataAccessorMap) {
        this.entity = entity;
        this.entityClass = entity.getClass();
        this.entityDataAccessorMap = entityDataAccessorMap;
        log.info("Initialized SynchedEntityData for {} ({}) with {}", (Object)entity, this.entityClass, this.entityDataAccessorMap);
    }

    public <T> EntityDataAccessor<T> register(SynchedDataIndex synchedDataIndex, EntityDataSerializer<T> serializer) {
        EntityDataAccessor entityDataAccessor = net.minecraft.network.syncher.SynchedEntityData.m_135353_(this.entityClass, serializer);
        this.entityDataAccessorMap.put(synchedDataIndex, entityDataAccessor);
        return entityDataAccessor;
    }

    public <T> void define(SynchedDataIndex synchedDataIndex, T defaultData) {
        EntityDataAccessor<?> entityDataAccessor = this.entityDataAccessorMap.get((Object)synchedDataIndex);
        this.entity.m_20088_().m_135372_(entityDataAccessor, defaultData);
    }

    public <T> T get(SynchedDataIndex synchedDataIndex) {
        EntityDataAccessor<?> entityDataAccessor = this.entityDataAccessorMap.get((Object)synchedDataIndex);
        return (T)this.entity.m_20088_().m_135370_(entityDataAccessor);
    }

    public <T> void set(SynchedDataIndex synchedDataIndex, T data) {
        EntityDataAccessor<?> entityDataAccessor = this.entityDataAccessorMap.get((Object)synchedDataIndex);
        this.entity.m_20088_().m_135381_(entityDataAccessor, data);
    }
}

