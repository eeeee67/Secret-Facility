/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.processing.recipe.ProcessingOutput
 *  com.simibubi.create.content.processing.recipe.ProcessingRecipeBuilder$ProcessingRecipeFactory
 *  com.simibubi.create.content.processing.recipe.ProcessingRecipeBuilder$ProcessingRecipeParams
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.crafting.Ingredient
 */
package com.mrh0.createaddition.recipe.rolling;

import com.mrh0.createaddition.recipe.rolling.RollingMillRecipeParams;
import com.mrh0.createaddition.recipe.rolling.RollingRecipe;
import com.simibubi.create.content.processing.recipe.ProcessingOutput;
import com.simibubi.create.content.processing.recipe.ProcessingRecipeBuilder;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;

public class RollingRecipeProcessingFactory
implements ProcessingRecipeBuilder.ProcessingRecipeFactory<RollingRecipe> {
    public RollingRecipe create(ProcessingRecipeBuilder.ProcessingRecipeParams processingRecipeParams) {
        RollingMillRecipeParams params = (RollingMillRecipeParams)processingRecipeParams;
        Ingredient ingredient = Ingredient.f_43901_;
        ItemStack result = ItemStack.f_41583_;
        if (!params.getIngredients().isEmpty()) {
            ingredient = (Ingredient)params.getIngredients().get(0);
        }
        if (!params.getResults().isEmpty()) {
            result = ((ProcessingOutput)params.getResults().get(0)).getStack();
        }
        return new RollingRecipe(ingredient, result, params.getID());
    }
}

