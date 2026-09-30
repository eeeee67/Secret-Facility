/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Lifecycle
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.client.gui.screens.worldselection.CreateWorldScreen
 *  net.minecraft.client.gui.screens.worldselection.WorldOpenFlows
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package snownee.kiwi.mixin.client;

import com.mojang.serialization.Lifecycle;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.worldselection.CreateWorldScreen;
import net.minecraft.client.gui.screens.worldselection.WorldOpenFlows;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import snownee.kiwi.KiwiClientConfig;

@Mixin(value={WorldOpenFlows.class})
public abstract class WorldOpenFlowsMixin {
    @Inject(method={"confirmWorldCreation"}, at={@At(value="HEAD")}, cancellable=true)
    private static void kiwi$confirmWorldCreation(Minecraft minecraft, CreateWorldScreen createWorldScreen, Lifecycle lifecycle, Runnable runnable, boolean bl, CallbackInfo ci) {
        if (KiwiClientConfig.suppressExperimentalWarning && lifecycle == Lifecycle.experimental()) {
            runnable.run();
            ci.cancel();
        }
    }

    @Inject(method={"loadLevel"}, at={@At(value="HEAD")}, cancellable=true)
    private void kiwi$loadLevel(Screen screen, String string, CallbackInfo ci) {
        if (KiwiClientConfig.suppressExperimentalWarning) {
            this.m_233145_(screen, string, false, false);
            ci.cancel();
        }
    }

    @Shadow
    protected abstract void m_233145_(Screen var1, String var2, boolean var3, boolean var4);
}

