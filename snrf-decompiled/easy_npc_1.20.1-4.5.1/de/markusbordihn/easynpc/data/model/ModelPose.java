/*
 * Decompiled with CFR 0.152.
 */
package de.markusbordihn.easynpc.data.model;

public enum ModelPose {
    DEFAULT,
    CUSTOM;


    public static ModelPose get(String modelPose) {
        if (modelPose == null || modelPose.isEmpty()) {
            return DEFAULT;
        }
        try {
            return ModelPose.valueOf(modelPose);
        }
        catch (IllegalArgumentException e) {
            return DEFAULT;
        }
    }
}

