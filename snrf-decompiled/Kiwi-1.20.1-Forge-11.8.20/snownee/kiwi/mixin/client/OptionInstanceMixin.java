/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.OptionInstance
 *  net.minecraft.client.gui.screens.MouseSettingsScreen
 *  net.minecraft.client.gui.screens.Screen
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package snownee.kiwi.mixin.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.OptionInstance;
import net.minecraft.client.gui.screens.MouseSettingsScreen;
import net.minecraft.client.gui.screens.Screen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={OptionInstance.class})
public class OptionInstanceMixin {
    @Shadow
    Object f_231481_;

    @Inject(at={@At(value="HEAD")}, method={"get"}, cancellable=true)
    private void fastscroll_get(CallbackInfoReturnable<Object> ci) {
        Minecraft mc = Minecraft.m_91087_();
        if (mc.f_91080_ instanceof MouseSettingsScreen) {
            return;
        }
        if (mc.f_91066_ != null && this == mc.f_91066_.m_232122_() && Screen.m_96637_()) {
            ci.setReturnValue((Object)((Double)this.f_231481_ * 4.0));
        }
    }
}

