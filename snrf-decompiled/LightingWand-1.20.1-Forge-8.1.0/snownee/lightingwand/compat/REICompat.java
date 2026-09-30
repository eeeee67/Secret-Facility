/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  me.shedaniel.rei.api.client.plugins.REIClientPlugin
 *  me.shedaniel.rei.api.client.registry.display.DisplayRegistry
 *  me.shedaniel.rei.api.common.util.EntryIngredients
 *  me.shedaniel.rei.forge.REIPluginClient
 *  me.shedaniel.rei.plugin.common.displays.crafting.DefaultCustomShapedDisplay
 *  net.minecraft.util.Mth
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.crafting.Ingredient
 *  net.minecraft.world.item.crafting.Recipe
 *  net.minecraft.world.item.crafting.RecipeType
 *  net.minecraft.world.level.ItemLike
 */
package snownee.lightingwand.compat;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;
import me.shedaniel.rei.api.client.plugins.REIClientPlugin;
import me.shedaniel.rei.api.client.registry.display.DisplayRegistry;
import me.shedaniel.rei.api.common.util.EntryIngredients;
import me.shedaniel.rei.forge.REIPluginClient;
import me.shedaniel.rei.plugin.common.displays.crafting.DefaultCustomShapedDisplay;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.ItemLike;
import snownee.lightingwand.RepairRecipe;

@REIPluginClient
public class REICompat
implements REIClientPlugin {
    public void registerDisplays(DisplayRegistry registry) {
        registry.registerRecipeFiller(RepairRecipe.class, RecipeType.f_44107_, RepairRecipeWrapper::new);
    }

    private static class RepairRecipeWrapper
    extends DefaultCustomShapedDisplay {
        public RepairRecipeWrapper(RepairRecipe recipe) {
            super((Recipe)recipe, EntryIngredients.ofIngredients(RepairRecipeWrapper.getIngredients(recipe)), List.of(EntryIngredients.of((ItemStack)RepairRecipeWrapper.getOutput(recipe))), 2, 1);
        }

        private static List<Ingredient> getIngredients(RepairRecipe recipe) {
            ArrayList inputs = Lists.newArrayListWithCapacity((int)2);
            ItemStack broken = new ItemStack((ItemLike)recipe.getRepairable());
            int duration = broken.m_41776_();
            broken.m_41721_(duration);
            inputs.add(Ingredient.m_43927_((ItemStack[])new ItemStack[]{broken}));
            inputs.add(recipe.getMaterial());
            return inputs;
        }

        private static ItemStack getOutput(RepairRecipe recipe) {
            ItemStack broken = new ItemStack((ItemLike)recipe.getRepairable());
            int duration = broken.m_41776_();
            broken.m_41721_(Mth.m_14045_((int)(duration - Mth.m_14167_((float)(duration / recipe.getRatio()))), (int)0, (int)duration));
            return broken;
        }
    }
}

