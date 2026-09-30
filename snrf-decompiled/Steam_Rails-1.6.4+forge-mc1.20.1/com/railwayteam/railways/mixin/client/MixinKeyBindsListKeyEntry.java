/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.injector.wrapoperation.Operation
 *  com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation
 *  net.minecraft.client.KeyMapping
 *  net.minecraft.client.gui.screens.controls.KeyBindsList$KeyEntry
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 */
package com.railwayteam.railways.mixin.client;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.railwayteam.railways.registry.CRKeys;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.gui.screens.controls.KeyBindsList;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value={KeyBindsList.KeyEntry.class})
public class MixinKeyBindsListKeyEntry {
    @WrapOperation(method={"refreshEntry"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/KeyMapping;same(Lnet/minecraft/client/KeyMapping;)Z")})
    private boolean railways$createKeybindsDontConflictWithOurs(KeyMapping instance, KeyMapping otherKeyModifier, Operation<Boolean> original) {
        if (CRKeys.NON_CONFLICTING_KEYMAPPINGS.contains(instance) && CRKeys.NON_CONFLICTING_KEYMAPPINGS.contains(otherKeyModifier)) {
            return false;
        }
        return (Boolean)original.call(new Object[]{instance, otherKeyModifier});
    }
}

