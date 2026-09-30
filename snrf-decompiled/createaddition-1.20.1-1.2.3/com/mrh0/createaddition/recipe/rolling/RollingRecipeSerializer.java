/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  net.minecraft.network.FriendlyByteBuf
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.crafting.Ingredient
 *  net.minecraftforge.common.crafting.conditions.ICondition$IContext
 */
package com.mrh0.createaddition.recipe.rolling;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mrh0.createaddition.index.CABlocks;
import com.mrh0.createaddition.recipe.CARecipeSerializer;
import com.mrh0.createaddition.recipe.rolling.RollingRecipe;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraftforge.common.crafting.conditions.ICondition;

public class RollingRecipeSerializer
extends CARecipeSerializer<RollingRecipe> {
    public RollingRecipe fromNetwork(ResourceLocation recipeId, FriendlyByteBuf buffer) {
        ItemStack output = buffer.m_130267_();
        Ingredient input = Ingredient.m_43940_((FriendlyByteBuf)buffer);
        return new RollingRecipe(input, output, recipeId);
    }

    public void toNetwork(FriendlyByteBuf buffer, RollingRecipe recipe) {
        buffer.m_130055_(recipe.output);
        recipe.ingredient.m_43923_(buffer);
    }

    @Override
    public ItemStack getIcon() {
        return CABlocks.ROLLING_MILL.asStack();
    }

    @Override
    public RollingRecipe readFromJson(ResourceLocation recipeId, JsonObject json, ICondition.IContext context) {
        ItemStack output = this.readOutput(json.get("result"));
        Ingredient input = Ingredient.m_43917_((JsonElement)json.get("input"));
        return new RollingRecipe(input, output, recipeId);
    }
}

