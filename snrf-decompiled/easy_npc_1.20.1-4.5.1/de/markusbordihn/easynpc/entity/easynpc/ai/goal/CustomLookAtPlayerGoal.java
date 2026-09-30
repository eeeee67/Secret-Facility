/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.ai.goal.LookAtPlayerGoal
 */
package de.markusbordihn.easynpc.entity.easynpc.ai.goal;

import de.markusbordihn.easynpc.entity.easynpc.EasyNPC;
import de.markusbordihn.easynpc.entity.easynpc.data.ModelData;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;

public class CustomLookAtPlayerGoal<T extends EasyNPC<?>>
extends LookAtPlayerGoal {
    private final ModelData<?> modelData;

    public CustomLookAtPlayerGoal(T easyNPC, Class<? extends LivingEntity> lookAtType, float lookDistance, float probability) {
        this(easyNPC, lookAtType, lookDistance, probability, false);
    }

    public CustomLookAtPlayerGoal(T easyNPC, Class<? extends LivingEntity> lookAtType, float lookDistance, float probability, boolean onlyHorizontal) {
        super(easyNPC.getMob(), lookAtType, lookDistance, probability, onlyHorizontal);
        this.modelData = easyNPC.getEasyNPCModelData();
    }

    public boolean m_8036_() {
        return (this.modelData == null || !this.modelData.getModelLockRotation()) && super.m_8036_();
    }

    public boolean m_8045_() {
        return (this.modelData == null || !this.modelData.getModelLockRotation()) && super.m_8045_();
    }

    public void m_8037_() {
        if (this.modelData == null || !this.modelData.getModelLockRotation()) {
            super.m_8037_();
        }
    }
}

