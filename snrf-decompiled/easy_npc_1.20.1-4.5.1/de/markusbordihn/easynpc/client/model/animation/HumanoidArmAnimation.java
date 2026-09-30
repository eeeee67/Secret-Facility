/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.AnimationUtils
 *  net.minecraft.client.model.geom.ModelPart
 *  net.minecraft.util.Mth
 */
package de.markusbordihn.easynpc.client.model.animation;

import net.minecraft.client.model.AnimationUtils;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

public interface HumanoidArmAnimation {
    public static void animateHumanoidModelLeftArmSwing(ModelPart leftArmPart, float ageInTicks, float limbSwing, float limbSwingAmount) {
        leftArmPart.f_104203_ = Mth.m_14089_((float)(limbSwing * 0.6662f + (float)Math.PI)) * 2.0f * limbSwingAmount * 0.5f;
        if (limbSwing <= 0.0f && limbSwingAmount <= 0.0f) {
            AnimationUtils.m_170341_((ModelPart)leftArmPart, (float)ageInTicks, (float)-1.0f);
        }
    }

    public static void animateHumanoidModelRightArmSwing(ModelPart rightArmPart, float ageInTicks, float limbSwing, float limbSwingAmount) {
        rightArmPart.f_104203_ = Mth.m_14089_((float)(limbSwing * 0.6662f)) * 2.0f * limbSwingAmount * 0.5f;
        if (limbSwing <= 0.0f && limbSwingAmount <= 0.0f) {
            AnimationUtils.m_170341_((ModelPart)rightArmPart, (float)ageInTicks, (float)1.0f);
        }
    }

    public static boolean animateHumanoidModelArms(ModelPart rightArmPart, ModelPart leftArmPart, float ageInTicks, float limbSwing, float limbSwingAmount) {
        boolean result = false;
        if (rightArmPart != null) {
            HumanoidArmAnimation.animateHumanoidModelRightArmSwing(rightArmPart, ageInTicks, limbSwing, limbSwingAmount);
            result = true;
        }
        if (leftArmPart != null) {
            HumanoidArmAnimation.animateHumanoidModelLeftArmSwing(leftArmPart, ageInTicks, limbSwing, limbSwingAmount);
            result = true;
        }
        return result;
    }
}

