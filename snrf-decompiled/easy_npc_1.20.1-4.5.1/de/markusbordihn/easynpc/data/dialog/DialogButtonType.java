/*
 * Decompiled with CFR 0.152.
 */
package de.markusbordihn.easynpc.data.dialog;

public enum DialogButtonType {
    ACTION,
    CLOSE,
    CUSTOM,
    DEFAULT;


    public static DialogButtonType get(String dialogButtonType) {
        if (dialogButtonType == null || dialogButtonType.isEmpty()) {
            return DEFAULT;
        }
        try {
            return DialogButtonType.valueOf(dialogButtonType);
        }
        catch (IllegalArgumentException e) {
            return DEFAULT;
        }
    }
}

