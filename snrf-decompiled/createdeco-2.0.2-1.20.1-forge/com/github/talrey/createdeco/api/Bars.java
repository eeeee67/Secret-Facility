/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.AllTags$AllBlockTags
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
 *  net.minecraft.data.recipes.SingleItemRecipeBuilder
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.tags.TagKey
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.crafting.Ingredient
 *  net.minecraft.world.level.ItemLike
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.IronBarsBlock
 *  net.minecraft.world.level.block.SoundType
 */
package com.github.talrey.createdeco.api;

import com.github.talrey.createdeco.BlockStateGenerator;
import com.github.talrey.createdeco.api.CDTags;
import com.simibubi.create.AllTags;
import com.simibubi.create.foundation.data.CreateRegistrate;
import com.tterrag.registrate.builders.BlockBuilder;
import com.tterrag.registrate.providers.DataGenContext;
import com.tterrag.registrate.providers.RegistrateRecipeProvider;
import java.util.Locale;
import java.util.function.Consumer;
import java.util.function.Supplier;
import net.minecraft.advancements.CriterionTriggerInstance;
import net.minecraft.advancements.critereon.InventoryChangeTrigger;
import net.minecraft.advancements.critereon.ItemPredicate;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.SingleItemRecipeBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.IronBarsBlock;
import net.minecraft.world.level.block.SoundType;

public class Bars {
    public static BlockBuilder<IronBarsBlock, ?> build(CreateRegistrate reg, String metal, String suffix, boolean doPost) {
        ResourceLocation postTexture;
        ResourceLocation barTexture;
        String base = metal.replace(' ', '_').toLowerCase(Locale.ROOT).replaceAll(" ", "_") + "_bars";
        String suf = suffix.equals("") ? "" : "_" + suffix.replace(' ', '_').toLowerCase(Locale.ROOT);
        String post = "block/palettes/metal_bars/" + base + (doPost ? "_post" : "");
        if (metal.equals("Iron")) {
            postTexture = barTexture = new ResourceLocation("minecraft", "block/iron_bars");
        } else {
            barTexture = new ResourceLocation(reg.getModid(), "block/palettes/metal_bars/" + base);
            postTexture = new ResourceLocation(reg.getModid(), post);
        }
        ResourceLocation bartex = barTexture;
        ResourceLocation postex = postTexture;
        BlockBuilder block = (BlockBuilder)reg.block(base + suf, IronBarsBlock::new).properties(props -> props.m_60955_().m_60913_(5.0f, 6.0f).m_60918_(SoundType.f_56725_)).blockstate((ctx, prov) -> BlockStateGenerator.bar(base, suf, bartex, postex, ctx, prov)).addLayer(() -> RenderType::m_110457_).item().model((ctx, prov) -> BlockStateGenerator.barItem(base, suf, bartex, ctx, prov)).properties(p -> metal.equals("Netherite") ? p.m_41486_() : p).build();
        if (!suffix.equals("overlay")) {
            block = block.tag(new TagKey[]{AllTags.AllBlockTags.FAN_TRANSPARENT.tag});
        }
        return block;
    }

    public static <T extends Block> void recipeStonecutting(Supplier<Item> ingot, DataGenContext<Block, T> ctx, RegistrateRecipeProvider prov) {
        SingleItemRecipeBuilder.m_246944_((Ingredient)Ingredient.m_43929_((ItemLike[])new ItemLike[]{(ItemLike)ingot.get()}), (RecipeCategory)RecipeCategory.DECORATIONS, (ItemLike)((ItemLike)ctx.get()), (int)4).m_126132_("has_item", (CriterionTriggerInstance)InventoryChangeTrigger.TriggerInstance.m_43197_((ItemPredicate[])new ItemPredicate[]{ItemPredicate.Builder.m_45068_().m_151445_(new ItemLike[]{(ItemLike)ingot.get()}).m_45077_()})).m_176500_((Consumer)prov, ctx.getName() + "_from_stonecutting");
    }

    public static <T extends Block> void recipeCrafting(Supplier<Item> ingot, DataGenContext<Block, T> ctx, RegistrateRecipeProvider prov) {
        ShapedRecipeBuilder.m_246608_((RecipeCategory)RecipeCategory.DECORATIONS, (ItemLike)((ItemLike)ctx.get()), (int)16).m_126130_("bbb").m_126130_("bbb").m_126127_(Character.valueOf('b'), (ItemLike)ingot.get()).m_126132_("has_item", (CriterionTriggerInstance)InventoryChangeTrigger.TriggerInstance.m_43199_((ItemLike[])new ItemLike[]{(ItemLike)ingot.get()})).m_176500_((Consumer)prov, ctx.getName());
    }

    public static <T extends Block> void recipeCraftingPanels(String metal, DataGenContext<Block, T> ctx, RegistrateRecipeProvider prov) {
        ShapedRecipeBuilder.m_246608_((RecipeCategory)RecipeCategory.DECORATIONS, (ItemLike)((ItemLike)ctx.get()), (int)16).m_126130_("ppp").m_126130_("ppp").m_206416_(Character.valueOf('p'), CDTags.of((String)metal, (String)"plates").tag).m_126132_("has_item", (CriterionTriggerInstance)InventoryChangeTrigger.TriggerInstance.m_43197_((ItemPredicate[])new ItemPredicate[]{ItemPredicate.Builder.m_45068_().m_204145_(CDTags.of((String)metal, (String)"plates").tag).m_45077_()})).m_176500_((Consumer)prov, ctx.getName());
    }
}

