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
package com.mrh0.createaddition.recipe.charging;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mrh0.createaddition.index.CABlocks;
import com.mrh0.createaddition.recipe.CARecipeSerializer;
import com.mrh0.createaddition.recipe.charging.ChargingRecipe;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraftforge.common.crafting.conditions.ICondition;

public class ChargingRecipeSerializer
extends CARecipeSerializer<ChargingRecipe> {
    public ChargingRecipe fromNetwork(ResourceLocation recipeId, FriendlyByteBuf buffer) {
        int maxChargeRate = buffer.readInt();
        int energy = buffer.readInt();
        ItemStack output = buffer.m_130267_();
        Ingredient input = Ingredient.m_43940_((FriendlyByteBuf)buffer);
        return new ChargingRecipe(recipeId, input, output, energy, maxChargeRate);
    }

    public void toNetwork(FriendlyByteBuf buffer, ChargingRecipe recipe) {
        buffer.writeInt(recipe.maxChargeRate);
        buffer.writeInt(recipe.energy);
        buffer.m_130055_(recipe.output);
        recipe.ingredient.m_43923_(buffer);
    }

    @Override
    public ItemStack getIcon() {
        return CABlocks.TESLA_COIL.asStack();
    }

    @Override
    public ChargingRecipe readFromJson(ResourceLocation recipeId, JsonObject json, ICondition.IContext context) {
        int maxChargeRate = Integer.MAX_VALUE;
        if (json.has("maxChargeRate")) {
            maxChargeRate = json.get("maxChargeRate").getAsInt();
        }
        int energy = json.get("energy").getAsInt();
        ItemStack output = this.readOutput(json.get("result"));
        Ingredient input = Ingredient.m_43917_((JsonElement)json.get("input"));
        return new ChargingRecipe(recipeId, input, output, energy, maxChargeRate);
    }
}

