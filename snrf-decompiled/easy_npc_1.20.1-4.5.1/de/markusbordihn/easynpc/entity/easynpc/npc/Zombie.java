/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.sounds.SoundEvents
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.Mob
 *  net.minecraft.world.entity.MobType
 *  net.minecraft.world.entity.PathfinderMob
 *  net.minecraft.world.entity.ai.attributes.AttributeSupplier$Builder
 *  net.minecraft.world.entity.ai.attributes.Attributes
 *  net.minecraft.world.level.Level
 */
package de.markusbordihn.easynpc.entity.easynpc.npc;

import de.markusbordihn.easynpc.data.skin.SkinModel;
import de.markusbordihn.easynpc.data.sound.SoundDataSet;
import de.markusbordihn.easynpc.data.sound.SoundType;
import de.markusbordihn.easynpc.entity.EasyNPCBaseModelEntity;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;

public class Zombie
extends EasyNPCBaseModelEntity<Zombie> {
    public static final String ID = "zombie";
    public static final String ID_DROWNED = "drowned";
    public static final String ID_HUSK = "husk";

    public Zombie(EntityType<? extends PathfinderMob> entityType, Level level) {
        this(entityType, level, Variant.ZOMBIE);
    }

    public Zombie(EntityType<? extends PathfinderMob> entityType, Level level, Enum<?> variant) {
        super(entityType, level, variant);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.m_21552_().m_22268_(Attributes.f_22276_, 20.0).m_22268_(Attributes.f_22277_, 32.0).m_22268_(Attributes.f_22278_, 0.0).m_22268_(Attributes.f_22279_, 0.5).m_22268_(Attributes.f_22281_, 1.0).m_22268_(Attributes.f_22282_, 0.0).m_22268_(Attributes.f_22283_, 0.0).m_22268_(Attributes.f_22284_, 0.0).m_22268_(Attributes.f_22285_, 0.0);
    }

    @Override
    public SkinModel getSkinModel() {
        return SkinModel.ZOMBIE;
    }

    @Override
    public Enum<?>[] getVariants() {
        return Variant.values();
    }

    @Override
    public Enum<?> getDefaultVariant() {
        return Variant.ZOMBIE;
    }

    @Override
    public Enum<?> getVariant(String name) {
        return Variant.valueOf(name);
    }

    @Override
    public SoundDataSet getDefaultSoundDataSet(SoundDataSet soundDataSet, String variantName) {
        Variant soundVariant = Variant.valueOf(variantName);
        switch (soundVariant) {
            case DROWNED: {
                soundDataSet.addSound(SoundType.AMBIENT, SoundEvents.f_11815_);
                soundDataSet.addSound(SoundType.HURT, SoundEvents.f_11819_);
                soundDataSet.addSound(SoundType.DEATH, SoundEvents.f_11817_);
                soundDataSet.addSound(SoundType.STEP, SoundEvents.f_11875_);
                break;
            }
            case HUSK: {
                soundDataSet.addSound(SoundType.AMBIENT, SoundEvents.f_12043_);
                soundDataSet.addSound(SoundType.HURT, SoundEvents.f_12046_);
                soundDataSet.addSound(SoundType.DEATH, SoundEvents.f_12045_);
                soundDataSet.addSound(SoundType.STEP, SoundEvents.f_12047_);
                break;
            }
            default: {
                soundDataSet.addSound(SoundType.AMBIENT, SoundEvents.f_12598_);
                soundDataSet.addSound(SoundType.HURT, SoundEvents.f_12608_);
                soundDataSet.addSound(SoundType.DEATH, SoundEvents.f_12603_);
                soundDataSet.addSound(SoundType.STEP, SoundEvents.f_12614_);
            }
        }
        soundDataSet.addSound(SoundType.TRADE, SoundEvents.f_12508_);
        soundDataSet.addSound(SoundType.TRADE_YES, SoundEvents.f_12509_);
        soundDataSet.addSound(SoundType.TRADE_NO, SoundEvents.f_12507_);
        return soundDataSet;
    }

    @Override
    public MobType m_6336_() {
        return MobType.f_21641_;
    }

    public static enum Variant {
        DROWNED,
        HUSK,
        ZOMBIE;

    }
}

