/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.geom.ModelPart
 *  net.minecraft.core.Rotations
 */
package de.markusbordihn.easynpc.client.model;

import de.markusbordihn.easynpc.data.position.CustomPosition;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.core.Rotations;

public class ModelHelper {
    protected ModelHelper() {
    }

    public static void resetRotation(ModelPart modelPart) {
        modelPart.f_104203_ = 0.0f;
        modelPart.f_104204_ = 0.0f;
        modelPart.f_104205_ = 0.0f;
    }

    public static void setRotation(ModelPart modelPart, float x, float y, float z) {
        modelPart.f_104203_ = x;
        modelPart.f_104204_ = y;
        modelPart.f_104205_ = z;
    }

    public static void setRotation(ModelPart modelPart, Rotations rotations) {
        modelPart.f_104203_ = rotations.m_123156_();
        modelPart.f_104204_ = rotations.m_123157_();
        modelPart.f_104205_ = rotations.m_123158_();
    }

    public static void resetPosition(ModelPart modelPart) {
        modelPart.f_104200_ = 0.0f;
        modelPart.f_104201_ = 0.0f;
        modelPart.f_104202_ = 0.0f;
    }

    public static void setPosition(ModelPart modelPart, float x, float y, float z) {
        modelPart.f_104200_ = x;
        modelPart.f_104201_ = y;
        modelPart.f_104202_ = z;
    }

    public static void setPosition(ModelPart modelPart, CustomPosition position) {
        modelPart.f_104200_ = position.x();
        modelPart.f_104201_ = position.y();
        modelPart.f_104202_ = position.z();
    }

    public static void setPositionRotationVisibility(ModelPart modelPart, CustomPosition position, Rotations rotations, boolean visible) {
        if (visible) {
            if (position != null) {
                modelPart.f_104200_ += position.x();
                modelPart.f_104201_ += position.y();
                modelPart.f_104202_ += position.z();
            }
            if (rotations != null) {
                modelPart.f_104203_ += rotations.m_123156_();
                modelPart.f_104204_ += rotations.m_123157_();
                modelPart.f_104205_ += rotations.m_123158_();
            }
        }
        modelPart.f_104207_ = visible;
    }

    public static boolean hasModelPart(ModelPart parentModelPart, String name) {
        if (parentModelPart == null || name == null || name.isEmpty()) {
            return false;
        }
        try {
            parentModelPart.m_171324_(name);
            return true;
        }
        catch (Exception e) {
            return false;
        }
    }

    public static void setHeadPositionRotationVisibility(ModelPart modelPart, CustomPosition position, Rotations rotations, boolean visible, float netHeadYaw, float headPitch) {
        ModelHelper.setPositionRotationVisibility(modelPart, position, rotations, visible);
        if (visible && (rotations == null || rotations.m_123156_() == 0.0f && rotations.m_123157_() == 0.0f && rotations.m_123158_() == 0.0f)) {
            modelPart.f_104204_ = netHeadYaw * ((float)Math.PI / 180);
            modelPart.f_104203_ = headPitch * ((float)Math.PI / 180);
        }
    }
}

