/*
 * Decompiled with CFR 0.152.
 */
package de.markusbordihn.easynpc.data.action;

public enum ActionEventType {
    NONE,
    ON_BUTTON_CLICK,
    ON_CLOSE_DIALOG,
    ON_DEATH,
    ON_DISTANCE_CLOSE,
    ON_DISTANCE_NEAR,
    ON_DISTANCE_TOUCH,
    ON_DISTANCE_VERY_CLOSE,
    ON_HURT,
    ON_INTERACTION,
    ON_OPEN_DIALOG;


    public static ActionEventType get(String actionType) {
        if (actionType == null || actionType.isEmpty()) {
            return NONE;
        }
        try {
            return ActionEventType.valueOf(actionType);
        }
        catch (IllegalArgumentException e) {
            return NONE;
        }
    }
}

