/*
 * Decompiled with CFR 0.152.
 */
package de.markusbordihn.easynpc.data.trading;

public enum TradingType {
    ADVANCED,
    BASIC,
    CUSTOM,
    NONE;


    public static TradingType get(String dialogType) {
        if (dialogType == null || dialogType.isEmpty()) {
            return NONE;
        }
        try {
            return TradingType.valueOf(dialogType);
        }
        catch (IllegalArgumentException e) {
            return NONE;
        }
    }
}

