/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.renderer.ItemModelShaper
 *  net.minecraft.client.resources.model.BakedModel
 *  net.minecraft.world.item.ItemStack
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package com.railwayteam.railways.mixin.client;

import com.railwayteam.railways.content.conductor.ConductorCapItem;
import com.railwayteam.railways.registry.CRBlockPartials;
import net.minecraft.client.renderer.ItemModelShaper;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={ItemModelShaper.class}, remap=false)
public abstract class MixinItemModelShaper {
    @Inject(method={"getItemModel(Lnet/minecraft/world/item/ItemStack;)Lnet/minecraft/client/resources/model/BakedModel;"}, at={@At(value="HEAD")}, cancellable=true, remap=true)
    private void addCustomConductorCapModels(ItemStack stack, CallbackInfoReturnable<BakedModel> cir) {
        if (stack.m_41720_() instanceof ConductorCapItem) {
            String name = stack.m_41786_().getString();
            if (name.startsWith("[sus]")) {
                name = name.substring(5);
            }
            if (CRBlockPartials.CUSTOM_CONDUCTOR_CAPS.containsKey(name)) {
                cir.setReturnValue((Object)CRBlockPartials.CUSTOM_CONDUCTOR_CAPS.get(name).get());
            }
        }
    }
}

