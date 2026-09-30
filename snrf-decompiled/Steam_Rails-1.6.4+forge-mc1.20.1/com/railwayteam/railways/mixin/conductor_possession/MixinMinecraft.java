/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package com.railwayteam.railways.mixin.conductor_possession;

import com.railwayteam.railways.content.conductor.ConductorPossessionController;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={Minecraft.class})
public class MixinMinecraft {
    @Inject(method={"handleKeybinds"}, at={@At(value="HEAD")})
    private void railways$handleStart(CallbackInfo ci) {
        ConductorPossessionController.onHandleKeybinds((Minecraft)this, true);
    }

    @Inject(method={"handleKeybinds"}, at={@At(value="RETURN")})
    private void railways$handleEnd(CallbackInfo ci) {
        ConductorPossessionController.onHandleKeybinds((Minecraft)this, false);
    }
}

