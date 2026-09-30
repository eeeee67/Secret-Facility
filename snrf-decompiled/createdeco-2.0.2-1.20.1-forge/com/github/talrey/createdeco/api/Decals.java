/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.AllItems
 *  com.simibubi.create.foundation.data.CreateRegistrate
 *  com.tterrag.registrate.builders.BlockBuilder
 *  com.tterrag.registrate.providers.DataGenContext
 *  com.tterrag.registrate.providers.RegistrateRecipeProvider
 *  net.minecraft.advancements.CriterionTriggerInstance
 *  net.minecraft.advancements.critereon.InventoryChangeTrigger$TriggerInstance
 *  net.minecraft.advancements.critereon.ItemPredicate
 *  net.minecraft.advancements.critereon.ItemPredicate$Builder
 *  net.minecraft.data.recipes.RecipeCategory
 *  net.minecraft.data.recipes.SingleItemRecipeBuilder
 *  net.minecraft.world.item.crafting.Ingredient
 *  net.minecraft.world.level.ItemLike
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.SoundType
 */
package com.github.talrey.createdeco.api;

import com.github.talrey.createdeco.BlockStateGenerator;
import com.github.talrey.createdeco.blocks.DecalBlock;
import com.simibubi.create.AllItems;
import com.simibubi.create.foundation.data.CreateRegistrate;
import com.tterrag.registrate.builders.BlockBuilder;
import com.tterrag.registrate.providers.DataGenContext;
import com.tterrag.registrate.providers.RegistrateRecipeProvider;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import net.minecraft.advancements.CriterionTriggerInstance;
import net.minecraft.advancements.critereon.InventoryChangeTrigger;
import net.minecraft.advancements.critereon.ItemPredicate;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.SingleItemRecipeBuilder;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;

public class Decals {
    public static List<String> TYPES = Arrays.asList("warning", "creeper", "skull", "flow", "ice", "radioactive", "top_left", "up", "top_right", "left", "cross", "right", "down_left", "down", "down_right", "fluid", "fire", "electrical", "fire_diamond", "no_entry");
    private static List<String> CAPITALS = Arrays.asList("Warning", "Creeper", "Skull", "Flow", "Ice", "Radioactive", "Up Left Arrow", "Up Arrow", "Up Right Arrow", "Left Arrow", "Cross", "Right Arrow", "Down Left Arrow", "Down Arrow", "Down Right Arrow", "Fluid", "Fire", "Electrical", "Fire Diamond", "No Entry");

    public static ArrayList<BlockBuilder<DecalBlock, ?>> build(CreateRegistrate reg) {
        ArrayList ret = new ArrayList();
        for (String prefix : TYPES) {
            String name = "decal_" + prefix;
            ret.add(reg.block(name, DecalBlock::new).properties(props -> props.m_60913_(2.0f, 2.0f).m_60918_(SoundType.f_56762_).m_60955_().m_60971_((a, b, c) -> false).m_60960_((a, b, c) -> false).m_60966_()).blockstate((ctx, prov) -> BlockStateGenerator.decal(reg, prefix, ctx, prov)).lang(CAPITALS.get(TYPES.indexOf(prefix)) + " Decal").defaultLoot().recipe(Decals::recipeStonecutting).simpleItem());
        }
        return ret;
    }

    public static <T extends Block> void recipeStonecutting(DataGenContext<Block, T> ctx, RegistrateRecipeProvider prov) {
        SingleItemRecipeBuilder.m_246944_((Ingredient)Ingredient.m_43929_((ItemLike[])new ItemLike[]{AllItems.IRON_SHEET}), (RecipeCategory)RecipeCategory.DECORATIONS, (ItemLike)((ItemLike)ctx.get()), (int)1).m_126132_("has_item", (CriterionTriggerInstance)InventoryChangeTrigger.TriggerInstance.m_43197_((ItemPredicate[])new ItemPredicate[]{ItemPredicate.Builder.m_45068_().m_151445_(new ItemLike[]{AllItems.IRON_SHEET}).m_45077_()})).m_176498_((Consumer)prov);
    }
}

