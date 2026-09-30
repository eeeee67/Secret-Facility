/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.trains.entity.Train
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.Items
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.ModifyArg
 */
package com.railwayteam.railways.forge.mixin;

import com.railwayteam.railways.registry.CRTags;
import com.simibubi.create.content.trains.entity.Train;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(value={Train.class})
public class TrainMixin {
    @ModifyArg(method={"burnFuel"}, at=@At(value="INVOKE", target="Lnet/minecraftforge/common/ForgeHooks;getBurnTime(Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/item/crafting/RecipeType;)I"), remap=false)
    private ItemStack railways$disableFuelConsumptionBasedOnTag(ItemStack stack) {
        if (stack.m_204117_(CRTags.AllItemTags.NOT_TRAIN_FUEL.tag)) {
            return Items.f_41852_.m_7968_();
        }
        return stack;
    }
}

