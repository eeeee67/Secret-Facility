/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$Internal
 */
package dev.kosmx.playerAnim.api.firstPerson;

import org.jetbrains.annotations.ApiStatus;

public enum FirstPersonMode {
    NONE(false),
    VANILLA(true),
    THIRD_PERSON_MODEL(true),
    DISABLED(false);

    private final boolean enabled;
    private static final ThreadLocal<Boolean> firstPersonPass;

    private FirstPersonMode(boolean enabled) {
        this.enabled = enabled;
    }

    public static boolean isFirstPersonPass() {
        return firstPersonPass.get();
    }

    @ApiStatus.Internal
    public static void setFirstPersonPass(boolean newValue) {
        firstPersonPass.set(newValue);
    }

    public boolean isEnabled() {
        return this.enabled;
    }

    static {
        firstPersonPass = ThreadLocal.withInitial(() -> false);
    }
}

