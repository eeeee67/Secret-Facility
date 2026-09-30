/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.processing.recipe.HeatCondition
 *  com.simibubi.create.content.processing.recipe.ProcessingOutput
 *  com.simibubi.create.content.processing.recipe.ProcessingRecipeBuilder$ProcessingRecipeParams
 *  net.minecraft.core.NonNullList
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.item.crafting.Ingredient
 */
package com.mrh0.createaddition.recipe.rolling;

import com.mrh0.createaddition.config.Config;
import com.simibubi.create.content.processing.recipe.HeatCondition;
import com.simibubi.create.content.processing.recipe.ProcessingOutput;
import com.simibubi.create.content.processing.recipe.ProcessingRecipeBuilder;
import net.minecraft.core.NonNullList;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.Ingredient;

public class RollingMillRecipeParams
extends ProcessingRecipeBuilder.ProcessingRecipeParams {
    protected RollingMillRecipeParams(ResourceLocation id, Ingredient input, ProcessingOutput output) {
        super(id);
        if (this.ingredients == null) {
            this.ingredients = NonNullList.m_122779_();
        }
        this.ingredients.add((Object)input);
        if (this.results == null) {
            this.results = NonNullList.m_122779_();
        }
        this.results.add((Object)output);
        if (this.fluidIngredients == null) {
            this.fluidIngredients = NonNullList.m_122779_();
        }
        this.fluidIngredients.clear();
        if (this.fluidResults == null) {
            this.fluidResults = NonNullList.m_122779_();
        }
        this.fluidResults.clear();
        this.processingDuration = (Integer)Config.ROLLING_MILL_PROCESSING_DURATION.get();
        this.requiredHeat = HeatCondition.NONE;
        this.keepHeldItem = false;
    }

    public NonNullList<Ingredient> getIngredients() {
        return this.ingredients;
    }

    public NonNullList<ProcessingOutput> getResults() {
        return this.results;
    }

    public int getProcessingDuration() {
        return this.processingDuration;
    }

    public ResourceLocation getID() {
        return this.id;
    }
}

