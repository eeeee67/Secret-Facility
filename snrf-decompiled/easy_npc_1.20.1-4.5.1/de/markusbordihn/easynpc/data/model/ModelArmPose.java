/*
 * Decompiled with CFR 0.152.
 */
package de.markusbordihn.easynpc.data.model;

public enum ModelArmPose {
    ATTACKING,
    ATTACKING_WITH_MELEE_WEAPON,
    BOW_AND_ARROW,
    CELEBRATING,
    CROSSBOW_CHARGE,
    CROSSBOW_HOLD,
    CROSSED,
    CUSTOM,
    DANCING,
    DEFAULT,
    GUN_HOLD,
    NEUTRAL,
    SPELLCASTING,
    SPYGLASS;


    public static ModelArmPose get(String armPose) {
        if (armPose == null || armPose.isEmpty()) {
            return DEFAULT;
        }
        try {
            return ModelArmPose.valueOf(armPose);
        }
        catch (IllegalArgumentException e) {
            return DEFAULT;
        }
    }
}

