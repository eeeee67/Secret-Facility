/*
 * Decompiled with CFR 0.152.
 */
package de.markusbordihn.easynpc.data.skin;

public enum SkinType {
    CUSTOM,
    DEFAULT,
    INSECURE_REMOTE_URL,
    NONE,
    PLAYER_SKIN,
    SERVER_SKIN,
    SECURE_REMOTE_URL;


    public static SkinType get(String skinType) {
        if (skinType == null || skinType.isEmpty()) {
            return DEFAULT;
        }
        try {
            return SkinType.valueOf(skinType);
        }
        catch (IllegalArgumentException e) {
            return DEFAULT;
        }
    }
}

