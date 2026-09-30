/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dev.architectury.injectables.annotations.ExpectPlatform
 *  dev.architectury.injectables.annotations.ExpectPlatform$Transformed
 *  org.jetbrains.annotations.ApiStatus$Internal
 *  org.jetbrains.annotations.Nullable
 */
package dev.kosmx.playerAnim.impl;

import dev.architectury.injectables.annotations.ExpectPlatform;
import dev.kosmx.playerAnim.impl.forge.HelperImpl;
import java.util.concurrent.atomic.AtomicBoolean;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Nullable;

@ApiStatus.Internal
public final class Helper {
    @Nullable
    private static AtomicBoolean isBendyLibLoaded = null;

    public static boolean isBendEnabled() {
        if (isBendyLibLoaded == null) {
            isBendyLibLoaded = new AtomicBoolean(Helper.isBendyLibPresent());
        }
        return isBendyLibLoaded.get();
    }

    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static boolean isBendyLibPresent() {
        return HelperImpl.isBendyLibPresent();
    }
}

