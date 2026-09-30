/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.AllItems
 *  com.tterrag.registrate.providers.DataGenContext
 *  com.tterrag.registrate.providers.RegistrateRecipeProvider
 *  net.minecraft.advancements.CriterionTriggerInstance
 *  net.minecraft.advancements.critereon.InventoryChangeTrigger$TriggerInstance
 *  net.minecraft.advancements.critereon.ItemPredicate
 *  net.minecraft.advancements.critereon.ItemPredicate$Builder
 *  net.minecraft.data.recipes.RecipeCategory
 *  net.minecraft.data.recipes.ShapelessRecipeBuilder
 *  net.minecraft.world.item.DyeColor
 *  net.minecraft.world.item.DyeItem
 *  net.minecraft.world.item.Items
 *  net.minecraft.world.level.ItemLike
 *  net.minecraft.world.level.block.Block
 */
package com.github.talrey.createdeco.api;

import com.github.talrey.createdeco.api.CDTags;
import com.simibubi.create.AllItems;
import com.tterrag.registrate.providers.DataGenContext;
import com.tterrag.registrate.providers.RegistrateRecipeProvider;
import java.util.function.Consumer;
import net.minecraft.advancements.CriterionTriggerInstance;
import net.minecraft.advancements.critereon.InventoryChangeTrigger;
import net.minecraft.advancements.critereon.ItemPredicate;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.DyeItem;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;

public class Placards {
    public static <T extends Block> void recipeCrafting(DyeColor color, DataGenContext<Block, T> ctx, RegistrateRecipeProvider prov) {
        ShapelessRecipeBuilder.m_245498_((RecipeCategory)RecipeCategory.DECORATIONS, (ItemLike)((ItemLike)ctx.get())).m_126209_((ItemLike)Items.f_42617_).m_126209_((ItemLike)AllItems.BRASS_SHEET).m_126209_((ItemLike)DyeItem.m_41082_((DyeColor)color)).m_126132_("has_item", (CriterionTriggerInstance)InventoryChangeTrigger.TriggerInstance.m_43197_((ItemPredicate[])new ItemPredicate[]{ItemPredicate.Builder.m_45068_().m_151445_(new ItemLike[]{AllItems.BRASS_SHEET}).m_45077_()})).m_176500_((Consumer)prov, color.m_41065_() + "_placard");
    }

    public static <T extends Block> void recipeDyeing(DyeColor color, DataGenContext<Block, T> ctx, RegistrateRecipeProvider prov) {
        ShapelessRecipeBuilder.m_245498_((RecipeCategory)RecipeCategory.DECORATIONS, (ItemLike)((ItemLike)ctx.get())).m_206419_(CDTags.PLACARD).m_126209_((ItemLike)DyeItem.m_41082_((DyeColor)color)).m_126132_("has_item", (CriterionTriggerInstance)InventoryChangeTrigger.TriggerInstance.m_43197_((ItemPredicate[])new ItemPredicate[]{ItemPredicate.Builder.m_45068_().m_204145_(CDTags.PLACARD).m_45077_()})).m_126132_("has_dye", (CriterionTriggerInstance)InventoryChangeTrigger.TriggerInstance.m_43197_((ItemPredicate[])new ItemPredicate[]{ItemPredicate.Builder.m_45068_().m_151445_(new ItemLike[]{DyeItem.m_41082_((DyeColor)color)}).m_45077_()})).m_126145_("dye_placard").m_176500_((Consumer)prov, color.m_41065_() + "_placard_from_dyeing");
    }
}

