/*
 * Decompiled with CFR 0.152.
 */
package de.markusbordihn.easynpc.data.action;

public enum ActionType {
    NONE,
    COMMAND,
    OPEN_TRADING_SCREEN,
    OPEN_NAMED_DIALOG;


    public static ActionType get(String actionType) {
        if (actionType == null || actionType.isEmpty()) {
            return NONE;
        }
        try {
            return ActionType.valueOf(actionType);
        }
        catch (IllegalArgumentException e) {
            return NONE;
        }
    }
}

