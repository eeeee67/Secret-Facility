/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.network.FriendlyByteBuf
 *  net.minecraft.network.chat.Component
 *  net.minecraft.network.syncher.EntityDataAccessor
 *  net.minecraft.network.syncher.EntityDataSerializer
 *  net.minecraft.network.syncher.EntityDataSerializers
 *  net.minecraft.network.syncher.SynchedEntityData
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.PathfinderMob
 */
package de.markusbordihn.easynpc.entity.easynpc.data;

import de.markusbordihn.easynpc.data.profession.Profession;
import de.markusbordihn.easynpc.data.synched.SynchedDataIndex;
import de.markusbordihn.easynpc.entity.easynpc.EasyNPC;
import de.markusbordihn.easynpc.utils.TextUtils;
import java.util.EnumMap;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializer;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.PathfinderMob;

public interface ProfessionData<T extends PathfinderMob>
extends EasyNPC<T> {
    public static final EntityDataSerializer<Profession> PROFESSION = new EntityDataSerializer<Profession>(){

        public void write(FriendlyByteBuf buffer, Profession value) {
            buffer.m_130068_((Enum)value);
        }

        public Profession read(FriendlyByteBuf buffer) {
            return (Profession)buffer.m_130066_(Profession.class);
        }

        public Profession copy(Profession value) {
            return value;
        }
    };
    public static final String DATA_PROFESSION_TAG = "Profession";

    public static void registerProfessionDataSerializer() {
        EntityDataSerializers.m_135050_(PROFESSION);
    }

    public static void registerSyncedProfessionData(EnumMap<SynchedDataIndex, EntityDataAccessor<?>> map, Class<? extends Entity> entityClass) {
        log.info("- Registering Synched Profession Data for {}.", (Object)entityClass.getSimpleName());
        map.put(SynchedDataIndex.PROFESSION, SynchedEntityData.m_135353_(entityClass, PROFESSION));
    }

    default public Profession getDefaultProfession() {
        return Profession.NONE;
    }

    default public Profession getProfession() {
        return (Profession)((Object)this.getSynchedEntityData(SynchedDataIndex.PROFESSION));
    }

    default public void setProfession(Profession profession) {
        this.setSynchedEntityData(SynchedDataIndex.PROFESSION, profession);
    }

    default public void setProfession(String name) {
        Profession profession = this.getProfession(name);
        if (profession != null) {
            this.setProfession(profession);
        } else {
            EasyNPC.log.error("Unknown profession {} for {}", (Object)name, (Object)this);
        }
    }

    default public Profession getProfession(String name) {
        return Profession.valueOf(name);
    }

    default public boolean hasProfessions() {
        return false;
    }

    default public Profession[] getProfessions() {
        return Profession.values();
    }

    default public boolean hasProfession() {
        return false;
    }

    default public Component getProfessionName() {
        Profession profession = this.getProfession();
        return profession != null ? TextUtils.normalizeName(profession.name()) : Component.m_237113_((String)"");
    }

    default public void defineSynchedProfessionData() {
        this.defineSynchedEntityData(SynchedDataIndex.PROFESSION, this.getDefaultProfession());
    }

    default public void addAdditionalProfessionData(CompoundTag compoundTag) {
        if (this.getProfession() != null) {
            compoundTag.m_128359_(DATA_PROFESSION_TAG, this.getProfession().name());
        }
    }

    default public void readAdditionalProfessionData(CompoundTag compoundTag) {
        String profession;
        if (compoundTag.m_128441_(DATA_PROFESSION_TAG) && !(profession = compoundTag.m_128461_(DATA_PROFESSION_TAG)).isEmpty()) {
            this.setProfession(this.getProfession(profession));
        }
    }
}

