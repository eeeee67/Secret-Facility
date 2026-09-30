/*
 * Decompiled with CFR 0.152.
 */
package de.markusbordihn.easynpc.data.action;

public enum ActionGroup {
    NONE,
    DISTANCE_NEAR,
    DISTANCE_CLOSE,
    DISTANCE_VERY_CLOSE,
    DISTANCE_TOUCH;


    public static ActionGroup get(String actionType) {
        if (actionType == null || actionType.isEmpty()) {
            return NONE;
        }
        try {
            return ActionGroup.valueOf(actionType);
        }
        catch (IllegalArgumentException e) {
            return NONE;
        }
    }
}

