/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.PathfinderMob
 *  net.minecraft.world.entity.ai.goal.RandomStrollGoal
 *  net.minecraft.world.entity.ai.util.AirAndWaterRandomPos
 *  net.minecraft.world.entity.ai.util.DefaultRandomPos
 *  net.minecraft.world.entity.ai.util.HoverRandomPos
 *  net.minecraft.world.phys.Vec3
 */
package de.markusbordihn.easynpc.entity.easynpc.ai.goal;

import de.markusbordihn.easynpc.entity.easynpc.EasyNPC;
import de.markusbordihn.easynpc.entity.easynpc.data.NavigationData;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.util.AirAndWaterRandomPos;
import net.minecraft.world.entity.ai.util.DefaultRandomPos;
import net.minecraft.world.entity.ai.util.HoverRandomPos;
import net.minecraft.world.phys.Vec3;

public class RandomStrollAroundGoal<T extends EasyNPC<?>>
extends RandomStrollGoal {
    private final NavigationData<?> navigationData;

    public RandomStrollAroundGoal(T easyNPCEntity, double speedModifier) {
        this(easyNPCEntity, speedModifier, 120);
    }

    public RandomStrollAroundGoal(T easyNPCEntity, double speedModifier, int interval) {
        super(easyNPCEntity.getPathfinderMob(), speedModifier, interval);
        this.navigationData = easyNPCEntity.getEasyNPCNavigationData();
    }

    protected Vec3 m_7037_() {
        if (this.navigationData.canFly()) {
            Vec3 vec3 = this.f_25725_.m_20252_(0.0f);
            Vec3 randomHoverPos = HoverRandomPos.m_148465_((PathfinderMob)this.f_25725_, (int)8, (int)7, (double)vec3.f_82479_, (double)vec3.f_82481_, (float)1.5707964f, (int)3, (int)1);
            return randomHoverPos != null ? randomHoverPos : AirAndWaterRandomPos.m_148357_((PathfinderMob)this.f_25725_, (int)8, (int)4, (int)-2, (double)vec3.f_82479_, (double)vec3.f_82481_, (double)1.5707963705062866);
        }
        return DefaultRandomPos.m_148403_((PathfinderMob)this.f_25725_, (int)10, (int)7);
    }
}

