/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$NonExtendable
 *  org.jetbrains.annotations.Nullable
 */
package snownee.kiwi.customization.duck;

import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Nullable;
import snownee.kiwi.customization.block.KBlockSettings;

public interface KBlockProperties {
    @Nullable
    @ApiStatus.NonExtendable
    public KBlockSettings kiwi$getSettings();

    @ApiStatus.NonExtendable
    public void kiwi$setSettings(KBlockSettings var1);
}

