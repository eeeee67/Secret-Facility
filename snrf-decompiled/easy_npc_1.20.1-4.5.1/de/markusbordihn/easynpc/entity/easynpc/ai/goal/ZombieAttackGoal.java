/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.ai.goal.MeleeAttackGoal
 */
package de.markusbordihn.easynpc.entity.easynpc.ai.goal;

import de.markusbordihn.easynpc.entity.easynpc.EasyNPC;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;

public class ZombieAttackGoal<T extends EasyNPC<?>>
extends MeleeAttackGoal {
    private int raiseArmTicks;

    public ZombieAttackGoal(T easyNPC, double speedModifier, boolean followingTargetEvenIfNotSeen) {
        super(easyNPC.getPathfinderMob(), speedModifier, followingTargetEvenIfNotSeen);
    }

    public void m_8056_() {
        super.m_8056_();
        this.raiseArmTicks = 0;
    }

    public void m_8041_() {
        super.m_8041_();
        this.f_25540_.m_21561_(false);
    }

    public void m_8037_() {
        super.m_8037_();
        ++this.raiseArmTicks;
        this.f_25540_.m_21561_(this.raiseArmTicks >= 5 && this.m_25565_() < this.m_25566_() / 2);
    }
}

