/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.geom.ModelPart
 *  net.minecraft.util.Mth
 */
package de.markusbordihn.easynpc.client.model.animation;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

public interface HumanoidLegAnimation {
    public static void animateHumanoidModelLeftLegSwing(ModelPart rightLegPart, float limbSwing, float limbSwingAmount) {
        rightLegPart.f_104203_ = Mth.m_14089_((float)(limbSwing * 0.6662f)) * 1.4f * limbSwingAmount;
    }

    public static void animateHumanoidModelRightLegSwing(ModelPart leftLegPart, float limbSwing, float limbSwingAmount) {
        leftLegPart.f_104203_ = Mth.m_14089_((float)(limbSwing * 0.6662f + (float)Math.PI)) * 1.4f * limbSwingAmount;
    }

    public static boolean animateHumanoidModelLegs(ModelPart rightLegPart, ModelPart leftLegPart, float limbSwing, float limbSwingAmount) {
        if (rightLegPart == null && leftLegPart == null) {
            return false;
        }
        if (rightLegPart != null) {
            HumanoidLegAnimation.animateHumanoidModelRightLegSwing(rightLegPart, limbSwing, limbSwingAmount);
        }
        if (leftLegPart != null) {
            HumanoidLegAnimation.animateHumanoidModelLeftLegSwing(leftLegPart, limbSwing, limbSwingAmount);
        }
        return true;
    }
}

