/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.AllBlocks
 *  com.simibubi.create.AllItems
 *  com.simibubi.create.foundation.data.CreateRegistrate
 *  com.simibubi.create.foundation.data.SharedProperties
 *  com.simibubi.create.foundation.data.TagGen
 *  com.tterrag.registrate.builders.BlockBuilder
 *  com.tterrag.registrate.providers.DataGenContext
 *  com.tterrag.registrate.providers.RegistrateRecipeProvider
 *  net.minecraft.advancements.CriterionTriggerInstance
 *  net.minecraft.advancements.critereon.InventoryChangeTrigger$TriggerInstance
 *  net.minecraft.advancements.critereon.ItemPredicate
 *  net.minecraft.advancements.critereon.ItemPredicate$Builder
 *  net.minecraft.data.recipes.RecipeCategory
 *  net.minecraft.data.recipes.ShapedRecipeBuilder
 *  net.minecraft.data.recipes.ShapelessRecipeBuilder
 *  net.minecraft.tags.BlockTags
 *  net.minecraft.tags.TagKey
 *  net.minecraft.world.item.DyeColor
 *  net.minecraft.world.item.DyeItem
 *  net.minecraft.world.item.Items
 *  net.minecraft.world.level.ItemLike
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.SoundType
 *  net.minecraft.world.level.block.state.BlockBehaviour$Properties
 */
package com.github.talrey.createdeco.api;

import com.github.talrey.createdeco.BlockStateGenerator;
import com.github.talrey.createdeco.CreateDecoMod;
import com.github.talrey.createdeco.blocks.ShippingContainerBlock;
import com.github.talrey.createdeco.connected.ShippingContainerCTBehavior;
import com.github.talrey.createdeco.items.ShippingContainerBlockItem;
import com.simibubi.create.AllBlocks;
import com.simibubi.create.AllItems;
import com.simibubi.create.foundation.data.CreateRegistrate;
import com.simibubi.create.foundation.data.SharedProperties;
import com.simibubi.create.foundation.data.TagGen;
import com.tterrag.registrate.builders.BlockBuilder;
import com.tterrag.registrate.providers.DataGenContext;
import com.tterrag.registrate.providers.RegistrateRecipeProvider;
import java.util.Locale;
import java.util.function.Consumer;
import net.minecraft.advancements.CriterionTriggerInstance;
import net.minecraft.advancements.critereon.InventoryChangeTrigger;
import net.minecraft.advancements.critereon.ItemPredicate;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.DyeItem;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;

public class ShippingContainers {
    public static BlockBuilder<ShippingContainerBlock, ?> build(CreateRegistrate reg, DyeColor color) {
        String regName = color.m_41065_().toLowerCase(Locale.ROOT).replaceAll(" ", "_") + "_shipping_container";
        return (BlockBuilder)((BlockBuilder)((BlockBuilder)reg.block(regName, p -> new ShippingContainerBlock((BlockBehaviour.Properties)p, color)).initialProperties(SharedProperties::softMetal).properties(BlockBehaviour.Properties::m_60999_).properties(p -> p.m_60918_(SoundType.f_56725_).m_155956_(1200.0f)).transform(TagGen.pickaxeOnly())).item(ShippingContainerBlockItem::new).build()).tag(new TagKey[]{BlockTags.f_144282_}).lang(color.name().charAt(0) + color.name().substring(1).toLowerCase().replaceAll("_", " ") + " Shipping Container").blockstate((ctx, prov) -> BlockStateGenerator.shippingContainer(CreateDecoMod.REGISTRATE, color, ctx, prov)).onRegister(CreateRegistrate.connectedTextures(ShippingContainerCTBehavior::new));
    }

    public static <T extends Block> void recipeCrafting(DyeColor color, DataGenContext<Block, T> ctx, RegistrateRecipeProvider prov) {
        ShapedRecipeBuilder.m_245327_((RecipeCategory)RecipeCategory.DECORATIONS, (ItemLike)((ItemLike)ctx.get())).m_126130_("CS").m_126130_("SB").m_126127_(Character.valueOf('S'), (ItemLike)AllItems.IRON_SHEET).m_126127_(Character.valueOf('C'), (ItemLike)DyeItem.m_41082_((DyeColor)color)).m_126127_(Character.valueOf('B'), (ItemLike)Items.f_42768_).m_126132_("has_item", (CriterionTriggerInstance)InventoryChangeTrigger.TriggerInstance.m_43197_((ItemPredicate[])new ItemPredicate[]{ItemPredicate.Builder.m_45068_().m_151445_(new ItemLike[]{AllItems.IRON_SHEET}).m_45077_()})).m_176500_((Consumer)prov, color.m_41065_() + "_shipping_container");
    }

    public static <T extends Block> void recipeDyeing(DyeColor color, DataGenContext<Block, T> ctx, RegistrateRecipeProvider prov) {
        ShapelessRecipeBuilder.m_245498_((RecipeCategory)RecipeCategory.DECORATIONS, (ItemLike)((ItemLike)ctx.get())).m_126209_((ItemLike)DyeItem.m_41082_((DyeColor)color)).m_126209_((ItemLike)AllBlocks.ITEM_VAULT.m_5456_()).m_126132_("has_item", (CriterionTriggerInstance)InventoryChangeTrigger.TriggerInstance.m_43197_((ItemPredicate[])new ItemPredicate[]{ItemPredicate.Builder.m_45068_().m_151445_(new ItemLike[]{AllBlocks.ITEM_VAULT.m_5456_()}).m_45077_()})).m_176500_((Consumer)prov, color.m_41065_() + "_shipping_container_from_dyeing_vaults");
    }
}

