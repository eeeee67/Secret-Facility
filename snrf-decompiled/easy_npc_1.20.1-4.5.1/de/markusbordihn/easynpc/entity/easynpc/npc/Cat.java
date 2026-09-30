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

public class Cat
extends EasyNPCBaseModelEntity<Cat> {
    public static final String ID = "cat";

    public Cat(EntityType<? extends PathfinderMob> entityType, Level level) {
        super(entityType, level, Variant.BLACK);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.m_21552_().m_22268_(Attributes.f_22276_, 16.0).m_22268_(Attributes.f_22277_, 32.0).m_22268_(Attributes.f_22278_, 0.0).m_22268_(Attributes.f_22279_, 0.5).m_22268_(Attributes.f_22281_, 0.0).m_22268_(Attributes.f_22282_, 0.0).m_22268_(Attributes.f_22283_, 0.0).m_22268_(Attributes.f_22284_, 0.0).m_22268_(Attributes.f_22285_, 0.0);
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
    public SkinModel getSkinModel() {
        return SkinModel.CAT;
    }

    @Override
    public Enum<?>[] getVariants() {
        return Variant.values();
    }

    @Override
    public Enum<?> getDefaultVariant() {
        return Variant.BLACK;
    }

    @Override
    public Enum<?> getVariant(String name) {
        return Variant.valueOf(name);
    }

    @Override
    public int getEntityGuiScaling() {
        return 55;
    }

    @Override
    public int getEntityGuiTop() {
        return -10;
    }

    @Override
    public int getEntityDialogTop() {
        return -37;
    }

    @Override
    public int getEntityDialogScaling() {
        return 65;
    }

    @Override
    public boolean supportsSmartAnimations() {
        return false;
    }

    @Override
    public SoundDataSet getDefaultSoundDataSet(SoundDataSet soundDataSet, String variantName) {
        soundDataSet.addSound(SoundType.AMBIENT, SoundEvents.f_11785_);
        soundDataSet.addSound(SoundType.AMBIENT_TAMED, SoundEvents.f_11793_);
        soundDataSet.addSound(SoundType.AMBIENT_STRAY, SoundEvents.f_11786_);
        soundDataSet.addSound(SoundType.DEATH, SoundEvents.f_11787_);
        soundDataSet.addSound(SoundType.HURT, SoundEvents.f_11791_);
        soundDataSet.addSound(SoundType.EAT, SoundEvents.f_11788_);
        soundDataSet.addSound(SoundType.TRADE, SoundEvents.f_12508_);
        soundDataSet.addSound(SoundType.TRADE_YES, SoundEvents.f_12509_);
        soundDataSet.addSound(SoundType.TRADE_NO, SoundEvents.f_12507_);
        return soundDataSet;
    }

    public static enum Variant {
        ALL_BLACK,
        BLACK,
        BRITISH_SHORTHAIR,
        CALICO,
        JELLIE,
        OCELOT,
        PERSIAN,
        RAGDOLL,
        RED,
        SIAMESE,
        TABBY,
        WHITE;

    }
}

