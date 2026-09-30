/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.sounds.SoundEvents
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.Mob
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
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;

public class Horse
extends EasyNPCBaseModelEntity<Horse> {
    public static final String ID = "horse";
    public static final String ID_ZOMBIE = "zombie_horse";
    public static final String ID_SKELETON = "skeleton_horse";

    public Horse(EntityType<? extends PathfinderMob> entityType, Level level) {
        this(entityType, level, Variant.WHITE);
    }

    public Horse(EntityType<? extends PathfinderMob> entityType, Level level, Enum<?> variant) {
        super(entityType, level, variant);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.m_21552_().m_22268_(Attributes.f_22276_, 8.0).m_22268_(Attributes.f_22277_, 32.0).m_22268_(Attributes.f_22278_, 0.0).m_22268_(Attributes.f_22279_, (double)0.3f).m_22268_(Attributes.f_22281_, 2.0).m_22268_(Attributes.f_22282_, 0.0).m_22268_(Attributes.f_22283_, 0.0).m_22268_(Attributes.f_22284_, 0.0).m_22268_(Attributes.f_22285_, 0.0);
    }

    @Override
    public boolean canUseArmor() {
        return false;
    }

    @Override
    public boolean canUseOffHand() {
        return false;
    }

    @Override
    public boolean canUseMainHand() {
        return false;
    }

    @Override
    public SkinModel getSkinModel() {
        return SkinModel.WOLF;
    }

    @Override
    public Enum<?>[] getVariants() {
        return Variant.values();
    }

    @Override
    public Enum<?> getDefaultVariant() {
        return Variant.WHITE;
    }

    @Override
    public Enum<?> getVariant(String name) {
        return Variant.valueOf(name);
    }

    @Override
    public int getEntityGuiTop() {
        return -15;
    }

    @Override
    public int getEntityDialogTop() {
        return -37;
    }

    @Override
    public SoundDataSet getDefaultSoundDataSet(SoundDataSet soundDataSet, String variantName) {
        soundDataSet.addSound(SoundType.AMBIENT, SoundEvents.f_11971_);
        soundDataSet.addSound(SoundType.DEATH, SoundEvents.f_11975_);
        soundDataSet.addSound(SoundType.EAT, SoundEvents.f_11976_);
        soundDataSet.addSound(SoundType.HURT, SoundEvents.f_11978_);
        soundDataSet.addSound(SoundType.STEP, SoundEvents.f_12035_);
        soundDataSet.addSound(SoundType.TRADE, SoundEvents.f_12508_);
        soundDataSet.addSound(SoundType.TRADE_YES, SoundEvents.f_12509_);
        soundDataSet.addSound(SoundType.TRADE_NO, SoundEvents.f_12507_);
        return soundDataSet;
    }

    public static enum Variant {
        WHITE,
        WHITE_SADDLED,
        CREAMY,
        CREAMY_SADDLED,
        CHESTNUT,
        CHESTNUT_SADDLED,
        BROWN,
        BROWN_SADDLED,
        BLACK,
        BLACK_SADDLED,
        GRAY,
        GRAY_SADDLED,
        DARKBROWN,
        DARKBROWN_SADDLED,
        SKELETON,
        SKELETON_SADDLED,
        ZOMBIE,
        ZOMBIE_SADDLED,
        DONKEY,
        DONKEY_SADDLED,
        MULE,
        MULE_SADDLED;

    }
}

