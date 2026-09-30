/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.sugar.Local
 *  com.simibubi.create.AllKeys
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package com.railwayteam.railways.forge.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import com.railwayteam.railways.registry.CRKeys;
import com.simibubi.create.AllKeys;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={AllKeys.class})
public class AllKeysMixin {
    @Inject(method={"register"}, at={@At(value="INVOKE", target="Lnet/minecraftforge/client/event/RegisterKeyMappingsEvent;register(Lnet/minecraft/client/KeyMapping;)V")}, remap=false)
    private static void railways$addCreateKeysToNonConflictSet(CallbackInfo ci, @Local AllKeys key) {
        CRKeys.NON_CONFLICTING_KEYMAPPINGS.add(key.getKeybind());
    }
}

