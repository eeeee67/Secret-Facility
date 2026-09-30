/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.ai.control.LookControl
 *  net.minecraft.world.entity.ai.goal.Goal
 */
package de.markusbordihn.easynpc.entity.easynpc.ai.goal;

import de.markusbordihn.easynpc.entity.easynpc.EasyNPC;
import de.markusbordihn.easynpc.entity.easynpc.data.ModelData;
import net.minecraft.world.entity.ai.control.LookControl;
import net.minecraft.world.entity.ai.goal.Goal;

public class ResetLookAtPlayerGoal<T extends EasyNPC<?>>
extends Goal {
    private final ModelData<?> modelData;
    private final LookControl lookControl;
    private int resetLookTime = 40;

    public ResetLookAtPlayerGoal(T easyNPC) {
        this.modelData = easyNPC.getEasyNPCModelData();
        this.lookControl = easyNPC.getLookControl();
    }

    public void m_8056_() {
        this.resetLookTime = 40;
    }

    public void m_8041_() {
        this.resetLookTime = 0;
    }

    public boolean m_8036_() {
        return this.modelData == null || !this.modelData.getModelLockRotation();
    }

    public boolean m_8045_() {
        return (this.modelData == null || !this.modelData.getModelLockRotation()) && this.resetLookTime > 0;
    }

    public void m_8037_() {
        if ((this.modelData == null || this.modelData.getModelLockRotation()) && this.resetLookTime > 0) {
            if (this.lookControl != null) {
                this.lookControl.m_24946_(0.0, 0.0, 0.0);
            }
            --this.resetLookTime;
        }
    }
}

