/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.EntitySelector
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.Mob
 *  net.minecraft.world.entity.NeutralMob
 *  net.minecraft.world.entity.ai.attributes.Attributes
 *  net.minecraft.world.entity.ai.goal.Goal
 *  net.minecraft.world.level.GameRules
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.Vec3
 */
package de.markusbordihn.easynpc.entity.easynpc.ai.goal;

import de.markusbordihn.easynpc.entity.easynpc.EasyNPC;
import java.util.List;
import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.NeutralMob;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class ResetUniversalAngerTargetGoal<T extends EasyNPC<?>>
extends Goal {
    private final Mob mob;
    private final Level level;
    private final boolean alertOthersOfSameType;
    private int lastHurtByPlayerTimestamp;

    public ResetUniversalAngerTargetGoal(T easyNPC, boolean alertOthersOfSameType) {
        this.mob = easyNPC.getMob();
        this.level = easyNPC.getLevel();
        this.alertOthersOfSameType = alertOthersOfSameType;
    }

    public boolean m_8036_() {
        return this.level.m_46469_().m_46207_(GameRules.f_46127_) && this.wasHurtByPlayer();
    }

    private boolean wasHurtByPlayer() {
        return this.mob.m_21188_() != null && this.mob.m_21188_().m_6095_() == EntityType.f_20532_ && this.mob.m_21213_() > this.lastHurtByPlayerTimestamp;
    }

    public void m_8056_() {
        this.lastHurtByPlayerTimestamp = this.mob.m_21213_();
        ((NeutralMob)this.mob).m_21661_();
        if (this.alertOthersOfSameType) {
            this.getNearbyMobsOfSameType().stream().filter(nearMob -> nearMob != this.mob).map(NeutralMob.class::cast).forEach(NeutralMob::m_21661_);
        }
        super.m_8056_();
    }

    private List<? extends Mob> getNearbyMobsOfSameType() {
        double followRange = this.mob.m_21133_(Attributes.f_22277_);
        AABB nearbyRange = AABB.m_82333_((Vec3)this.mob.m_20182_()).m_82377_(followRange, 10.0, followRange);
        return this.mob.m_9236_().m_6443_(this.mob.getClass(), nearbyRange, EntitySelector.f_20408_);
    }
}

