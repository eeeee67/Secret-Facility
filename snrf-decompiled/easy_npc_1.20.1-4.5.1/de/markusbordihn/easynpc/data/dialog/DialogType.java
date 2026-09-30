/*
 * Decompiled with CFR 0.152.
 */
package de.markusbordihn.easynpc.data.dialog;

public enum DialogType {
    STANDARD,
    BASIC,
    YES_NO,
    CUSTOM,
    NONE;


    public static DialogType get(String dialogType) {
        if (dialogType == null || dialogType.isEmpty()) {
            return NONE;
        }
        try {
            return DialogType.valueOf(dialogType);
        }
        catch (IllegalArgumentException e) {
            return NONE;
        }
    }
}

