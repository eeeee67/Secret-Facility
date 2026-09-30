/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.multiplayer.chat.ChatTrustLevel
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package org.embeddedt.modernfix.common.mixin.feature.remove_chat_signing;

import net.minecraft.client.multiplayer.chat.ChatTrustLevel;
import org.embeddedt.modernfix.annotation.ClientOnlyMixin;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={ChatTrustLevel.class})
@ClientOnlyMixin
public class ChatTrustLevelMixin {
    @Inject(method={"evaluate"}, at={@At(value="HEAD")}, cancellable=true)
    private static void alwaysShowSecure(CallbackInfoReturnable<ChatTrustLevel> cir) {
        cir.setReturnValue((Object)ChatTrustLevel.SECURE);
    }
}

