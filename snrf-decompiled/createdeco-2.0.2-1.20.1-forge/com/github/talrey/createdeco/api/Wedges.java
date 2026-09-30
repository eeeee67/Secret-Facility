/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.foundation.data.CreateRegistrate
 *  com.tterrag.registrate.builders.BlockBuilder
 *  com.tterrag.registrate.providers.DataGenContext
 *  com.tterrag.registrate.providers.RegistrateRecipeProvider
 *  net.minecraft.advancements.CriterionTriggerInstance
 *  net.minecraft.advancements.critereon.InventoryChangeTrigger$TriggerInstance
 *  net.minecraft.advancements.critereon.ItemPredicate
 *  net.minecraft.advancements.critereon.ItemPredicate$Builder
 *  net.minecraft.client.renderer.RenderType
 *  net.minecraft.data.recipes.RecipeCategory
 *  net.minecraft.data.recipes.ShapedRecipeBuilder
 *  net.minecraft.tags.BlockTags
 *  net.minecraft.tags.TagKey
 *  net.minecraft.world.level.ItemLike
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.SoundType
 */
package com.github.talrey.createdeco.api;

import com.github.talrey.createdeco.BlockStateGenerator;
import com.github.talrey.createdeco.api.CDTags;
import com.github.talrey.createdeco.blocks.SupportWedgeBlock;
import com.simibubi.create.foundation.data.CreateRegistrate;
import com.tterrag.registrate.builders.BlockBuilder;
import com.tterrag.registrate.providers.DataGenContext;
import com.tterrag.registrate.providers.RegistrateRecipeProvider;
import java.util.Locale;
import java.util.function.Consumer;
import net.minecraft.advancements.CriterionTriggerInstance;
import net.minecraft.advancements.critereon.InventoryChangeTrigger;
import net.minecraft.advancements.critereon.ItemPredicate;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;

public class Wedges {
    public static BlockBuilder<SupportWedgeBlock, ?> build(CreateRegistrate reg, String metal) {
        String regName = metal.toLowerCase(Locale.ROOT).replaceAll(" ", "_") + "_support_wedge";
        return ((BlockBuilder)reg.block(regName, SupportWedgeBlock::new).properties(props -> props.m_60913_(5.0f, metal.contains("Netherite") ? 1200.0f : 6.0f).m_60999_().m_60918_(SoundType.f_56725_).m_60955_().m_60971_((a, b, c) -> false).m_60960_((a, b, c) -> false)).addLayer(() -> RenderType::m_110466_).item().properties(p -> metal.contains("Netherite") ? p.m_41486_() : p).build()).tag(new TagKey[]{BlockTags.f_144282_}).blockstate((ctx, prov) -> BlockStateGenerator.supportWedge(reg, metal, ctx, prov)).lang(metal + " Support Wedge");
    }

    public static <T extends Block> void recipe(String metal, DataGenContext<Block, T> ctx, RegistrateRecipeProvider prov) {
        ShapedRecipeBuilder.m_246608_((RecipeCategory)RecipeCategory.DECORATIONS, (ItemLike)((ItemLike)ctx.get()), (int)3).m_126130_(" p").m_126130_("pp").m_206416_(Character.valueOf('p'), CDTags.of((String)metal, (String)"plates").tag).m_126132_("has_item", (CriterionTriggerInstance)InventoryChangeTrigger.TriggerInstance.m_43197_((ItemPredicate[])new ItemPredicate[]{ItemPredicate.Builder.m_45068_().m_204145_(CDTags.of((String)metal, (String)"plates").tag).m_45077_()})).m_176498_((Consumer)prov);
    }
}

