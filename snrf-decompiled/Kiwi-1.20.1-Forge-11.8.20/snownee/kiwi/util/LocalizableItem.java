/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.chat.Component
 *  org.jetbrains.annotations.Nullable
 */
package snownee.kiwi.util;

import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.Nullable;

public interface LocalizableItem {
    public Component getDisplayName();

    @Nullable
    default public Component getDescription() {
        return null;
    }
}

