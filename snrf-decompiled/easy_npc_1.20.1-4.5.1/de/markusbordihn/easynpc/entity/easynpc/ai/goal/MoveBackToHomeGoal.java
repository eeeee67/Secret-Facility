/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.SectionPos
 *  net.minecraft.core.Vec3i
 *  net.minecraft.world.entity.PathfinderMob
 *  net.minecraft.world.entity.ai.goal.RandomStrollGoal
 *  net.minecraft.world.entity.ai.util.DefaultRandomPos
 *  net.minecraft.world.phys.Vec3
 */
package de.markusbordihn.easynpc.entity.easynpc.ai.goal;

import de.markusbordihn.easynpc.entity.easynpc.EasyNPC;
import de.markusbordihn.easynpc.entity.easynpc.data.NavigationData;
import net.minecraft.core.BlockPos;
import net.minecraft.core.SectionPos;
import net.minecraft.core.Vec3i;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.util.DefaultRandomPos;
import net.minecraft.world.phys.Vec3;

public class MoveBackToHomeGoal<T extends EasyNPC<?>>
extends RandomStrollGoal {
    private final float stopDistance;
    private final NavigationData<?> navigationData;

    public MoveBackToHomeGoal(T easyNPCEntity, double speedModifier, float stopDistance) {
        this(easyNPCEntity, speedModifier, stopDistance, 240);
    }

    public MoveBackToHomeGoal(T easyNPCEntity, double speedModifier, float stopDistance, int interval) {
        super(easyNPCEntity.getPathfinderMob(), speedModifier, interval);
        this.stopDistance = stopDistance;
        this.navigationData = easyNPCEntity.getEasyNPCNavigationData();
    }

    private boolean reachedHome() {
        if (this.navigationData == null) {
            return true;
        }
        if (!this.navigationData.hasHomePosition()) {
            return this.navigationData.getGroundPathNavigation().m_26571_();
        }
        BlockPos blockPos = this.f_25725_.m_20183_();
        Vec3i vec3i = new Vec3i(blockPos.m_123341_(), blockPos.m_123342_(), blockPos.m_123343_());
        return this.navigationData.getHomePosition().m_123314_(vec3i, (double)this.stopDistance);
    }

    public boolean m_8036_() {
        if (this.reachedHome()) {
            return false;
        }
        BlockPos blockPos = this.navigationData.getHomePosition();
        this.f_25726_ = blockPos.m_123341_();
        this.f_25727_ = blockPos.m_123342_();
        this.f_25728_ = blockPos.m_123343_();
        return true;
    }

    public boolean m_8045_() {
        return this.reachedHome() && super.m_8045_();
    }

    protected Vec3 m_7037_() {
        SectionPos homePosition;
        if (this.reachedHome()) {
            return null;
        }
        SectionPos currentPosition = SectionPos.m_123199_((BlockPos)this.f_25725_.m_20183_());
        return currentPosition != (homePosition = SectionPos.m_123199_((BlockPos)this.navigationData.getHomePosition())) ? DefaultRandomPos.m_148412_((PathfinderMob)this.f_25725_, (int)10, (int)7, (Vec3)Vec3.m_82539_((Vec3i)homePosition), (double)1.5707963705062866) : null;
    }
}

