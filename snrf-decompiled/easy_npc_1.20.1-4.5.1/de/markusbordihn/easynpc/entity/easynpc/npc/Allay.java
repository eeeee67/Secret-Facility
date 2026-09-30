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

public class Allay
extends EasyNPCBaseModelEntity<Allay> {
    public static final String ID = "allay";

    public Allay(EntityType<? extends PathfinderMob> entityType, Level level) {
        super(entityType, level, Variant.DEFAULT);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.m_21552_().m_22268_(Attributes.f_22276_, 20.0).m_22268_(Attributes.f_22277_, 32.0).m_22268_(Attributes.f_22278_, 0.0).m_22268_(Attributes.f_22279_, (double)0.6f).m_22268_(Attributes.f_22280_, (double)0.3f).m_22268_(Attributes.f_22281_, 0.0).m_22268_(Attributes.f_22282_, 0.0).m_22268_(Attributes.f_22283_, 0.0).m_22268_(Attributes.f_22284_, 0.0).m_22268_(Attributes.f_22285_, 0.0);
    }

    @Override
    public SkinModel getSkinModel() {
        return SkinModel.ALLAY;
    }

    @Override
    public boolean hasLeftLegModelPart() {
        return false;
    }

    @Override
    public boolean hasRightLegModelPart() {
        return false;
    }

    @Override
    public Enum<?>[] getVariants() {
        return Variant.values();
    }

    @Override
    public Enum<?> getDefaultVariant() {
        return Variant.DEFAULT;
    }

    @Override
    public Enum<?> getVariant(String name) {
        return Variant.valueOf(name);
    }

    @Override
    public int getEntityGuiScaling() {
        return 65;
    }

    @Override
    public int getEntityGuiTop() {
        return -10;
    }

    @Override
    public int getEntityDialogTop() {
        return -50;
    }

    @Override
    public int getEntityDialogScaling() {
        return 70;
    }

    @Override
    public SoundDataSet getDefaultSoundDataSet(SoundDataSet soundDataSet, String variantName) {
        soundDataSet.addSound(SoundType.AMBIENT, SoundEvents.f_12188_);
        soundDataSet.addSound(SoundType.DEATH, SoundEvents.f_12189_);
        soundDataSet.addSound(SoundType.HURT, SoundEvents.f_12192_);
        soundDataSet.addSound(SoundType.EAT, SoundEvents.f_12190_);
        soundDataSet.addSound(SoundType.TRADE, SoundEvents.f_12508_);
        soundDataSet.addSound(SoundType.TRADE_YES, SoundEvents.f_12509_);
        soundDataSet.addSound(SoundType.TRADE_NO, SoundEvents.f_12507_);
        return soundDataSet;
    }

    public static enum Variant {
        DEFAULT,
        LAVA,
        GRASSLAND,
        WATER;

    }
}

