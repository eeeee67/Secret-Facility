/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.network.FriendlyByteBuf
 *  net.minecraft.network.syncher.EntityDataSerializer
 *  net.minecraft.network.syncher.EntityDataSerializers
 *  net.minecraft.world.entity.PathfinderMob
 */
package de.markusbordihn.easynpc.entity.easynpc.data;

import de.markusbordihn.easynpc.data.server.ServerDataAccessor;
import de.markusbordihn.easynpc.data.server.ServerDataIndex;
import de.markusbordihn.easynpc.data.server.ServerEntityData;
import de.markusbordihn.easynpc.entity.easynpc.EasyNPC;
import java.util.UUID;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.syncher.EntityDataSerializer;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.world.entity.PathfinderMob;

public interface SpawnerData<T extends PathfinderMob>
extends EasyNPC<T> {
    public static final EntityDataSerializer<UUID> UUID = new EntityDataSerializer<UUID>(){

        public void write(FriendlyByteBuf buffer, UUID value) {
            buffer.m_130077_(value);
        }

        public UUID read(FriendlyByteBuf buffer) {
            return buffer.m_130259_();
        }

        public UUID copy(UUID value) {
            return value;
        }
    };
    public static final String DATA_SPAWNER_UUID_TAG = "SpawnerUUID";
    public static final ServerDataAccessor<UUID> CUSTOM_DATA_SPAWNER_UUID = ServerEntityData.defineId(ServerDataIndex.SPAWNER_UUID, UUID);

    public static void registerSpawnerDataSerializer() {
        EntityDataSerializers.m_135050_(UUID);
    }

    default public boolean hasSpawnerUUID() {
        return this.getSpawnerUUID() != null;
    }

    default public UUID getSpawnerUUID() {
        return this.getServerEntityData(CUSTOM_DATA_SPAWNER_UUID);
    }

    default public void setSpawnerUUID(UUID uuid) {
        this.setServerEntityData(CUSTOM_DATA_SPAWNER_UUID, uuid);
    }

    default public void defineCustomSpawnerData() {
        this.defineServerEntityData(CUSTOM_DATA_SPAWNER_UUID, null);
    }

    default public void addAdditionalSpawnerData(CompoundTag compoundTag) {
        if (this.isServerSide() && this.getSpawnerUUID() != null) {
            compoundTag.m_128362_(DATA_SPAWNER_UUID_TAG, this.getSpawnerUUID());
        }
    }

    default public void readAdditionalSpawnerData(CompoundTag compoundTag) {
        if (compoundTag.m_128403_(DATA_SPAWNER_UUID_TAG)) {
            this.setSpawnerUUID(compoundTag.m_128342_(DATA_SPAWNER_UUID_TAG));
        }
    }
}

