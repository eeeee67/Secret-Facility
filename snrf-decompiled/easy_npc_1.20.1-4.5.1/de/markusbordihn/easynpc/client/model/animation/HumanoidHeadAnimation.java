/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.geom.ModelPart
 */
package de.markusbordihn.easynpc.client.model.animation;

import net.minecraft.client.model.geom.ModelPart;

public interface HumanoidHeadAnimation {
    public static boolean animateHumanoidModelHead(ModelPart headPart, float headYaw, float headPitch) {
        headPart.f_104204_ = headYaw * ((float)Math.PI / 180);
        headPart.f_104203_ = headPitch * ((float)Math.PI / 180);
        return true;
    }
}

