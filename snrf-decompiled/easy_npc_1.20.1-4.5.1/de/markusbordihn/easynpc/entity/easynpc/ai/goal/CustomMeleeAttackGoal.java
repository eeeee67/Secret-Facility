/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.ai.goal.MeleeAttackGoal
 */
package de.markusbordihn.easynpc.entity.easynpc.ai.goal;

import de.markusbordihn.easynpc.entity.easynpc.EasyNPC;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;

public class CustomMeleeAttackGoal<T extends EasyNPC<?>>
extends MeleeAttackGoal {
    public CustomMeleeAttackGoal(T easyNPC, double speedModifier, boolean mustSeeTarget) {
        super(easyNPC.getPathfinderMob(), speedModifier, mustSeeTarget);
    }

    public void m_8041_() {
        super.m_8041_();
        this.f_25540_.m_21561_(false);
    }

    public void m_8056_() {
        super.m_8056_();
        this.f_25540_.m_21561_(true);
    }
}

