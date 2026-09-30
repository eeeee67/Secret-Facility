/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$Internal
 *  org.spongepowered.asm.service.MixinService
 */
package dev.kosmx.playerAnim.impl.forge;

import java.io.IOException;
import org.jetbrains.annotations.ApiStatus;
import org.spongepowered.asm.service.MixinService;

@ApiStatus.Internal
public class HelperImpl {
    public static boolean isBendyLibPresent() {
        return HelperImpl.hasClass("io.github.kosmx.bendylib.impl.ICuboid");
    }

    private static boolean hasClass(String name) {
        try {
            MixinService.getService().getBytecodeProvider().getClassNode(name);
            return true;
        }
        catch (IOException | ClassNotFoundException e) {
            return false;
        }
    }
}

