/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.injector.wrapoperation.Operation
 *  com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation
 *  com.llamalad7.mixinextras.sugar.Local
 *  com.simibubi.create.content.equipment.goggles.GoggleOverlayRenderer
 *  com.simibubi.create.content.equipment.goggles.GogglesItem
 *  com.tterrag.registrate.util.entry.ItemEntry
 *  net.minecraft.client.Minecraft
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.block.entity.BlockEntity
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 */
package com.railwayteam.railways.forge.mixin.client;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.railwayteam.railways.util.IHaveCustomGoggleIcon;
import com.simibubi.create.content.equipment.goggles.GoggleOverlayRenderer;
import com.simibubi.create.content.equipment.goggles.GogglesItem;
import com.tterrag.registrate.util.entry.ItemEntry;
import net.minecraft.client.Minecraft;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Deprecated
@Mixin(value={GoggleOverlayRenderer.class})
public class GoggleOverlayRendererMixin {
    @WrapOperation(method={"renderOverlay"}, at={@At(value="INVOKE", target="Lcom/tterrag/registrate/util/entry/ItemEntry;asStack()Lnet/minecraft/world/item/ItemStack;")})
    private static ItemStack changeDisplayItem(ItemEntry<GogglesItem> instance, Operation<ItemStack> original, @Local BlockEntity be, @Local(name={"wearingGoggles"}) boolean wearingGoggles) {
        if (be instanceof IHaveCustomGoggleIcon) {
            IHaveCustomGoggleIcon gte = (IHaveCustomGoggleIcon)be;
            if (wearingGoggles) {
                return gte.railways$setGoggleIcon(Minecraft.m_91087_().f_91074_.m_6144_());
            }
        }
        return (ItemStack)original.call(new Object[]{instance});
    }
}

