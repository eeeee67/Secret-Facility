/*
 * Decompiled with CFR 0.152.
 */
package de.markusbordihn.easynpc.data.objective;

public enum ObjectiveTarget {
    CUSTOM,
    ANIMAL,
    IRON_GOLEM,
    MOB,
    PILLAGER,
    PLAYER,
    RAIDER,
    VILLAGER,
    NONE;


    public static ObjectiveTarget get(String objectiveTarget) {
        if (objectiveTarget == null || objectiveTarget.isEmpty()) {
            return NONE;
        }
        try {
            return ObjectiveTarget.valueOf(objectiveTarget);
        }
        catch (IllegalArgumentException e) {
            return NONE;
        }
    }
}

