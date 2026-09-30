/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.client.player.LocalPlayer
 *  net.minecraft.network.chat.ClickEvent
 *  net.minecraft.network.chat.ClickEvent$Action
 *  net.minecraft.network.chat.Component
 *  net.minecraft.network.chat.Style
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package snownee.kiwi.mixin.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import snownee.kiwi.KiwiClientConfig;
import snownee.kiwi.config.KiwiConfigManager;

@Mixin(value={Screen.class})
public class ScreenMixin {
    @Inject(method={"handleComponentClicked"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/KeyboardHandler;setClipboard(Ljava/lang/String;)V")}, cancellable=true)
    private void kiwi$handleComponentClicked(Style style, CallbackInfoReturnable<Boolean> ci) {
        LocalPlayer player;
        ClickEvent clickEvent = style.m_131182_();
        if (clickEvent == null || clickEvent.m_130622_() != ClickEvent.Action.COPY_TO_CLIPBOARD || !"@kiwi disable debugTooltip".equals(clickEvent.m_130623_())) {
            return;
        }
        if (KiwiClientConfig.tagsTooltip || KiwiClientConfig.nbtTooltip) {
            KiwiClientConfig.tagsTooltip = false;
            KiwiClientConfig.nbtTooltip = false;
            KiwiConfigManager.getHandler(KiwiClientConfig.class).save();
        }
        if ((player = Minecraft.m_91087_().f_91074_) != null) {
            player.m_5661_((Component)Component.m_237115_((String)"tip.kiwi.debug_tooltip.success"), false);
        }
        ci.setReturnValue((Object)true);
    }
}

