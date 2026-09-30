/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonPrimitive
 *  com.simibubi.create.content.processing.recipe.ProcessingRecipe
 *  com.simibubi.create.content.processing.recipe.ProcessingRecipeBuilder$ProcessingRecipeFactory
 *  com.simibubi.create.content.processing.recipe.ProcessingRecipeSerializer
 *  net.minecraft.network.FriendlyByteBuf
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.crafting.Ingredient
 *  net.minecraft.world.item.crafting.ShapedRecipe
 */
package com.mrh0.createaddition.recipe.rolling;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.mrh0.createaddition.recipe.rolling.RollingRecipe;
import com.simibubi.create.content.processing.recipe.ProcessingRecipe;
import com.simibubi.create.content.processing.recipe.ProcessingRecipeBuilder;
import com.simibubi.create.content.processing.recipe.ProcessingRecipeSerializer;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.ShapedRecipe;

public class SequencedAssemblyRollingRecipeSerializer
extends ProcessingRecipeSerializer<RollingRecipe> {
    private static final String RESULT_KEY = "result";
    private static final String SEQUENCED_ASSEMBLY_RESULT_KEY = "results";
    private static final String INGREDIENT_KEY = "input";
    private static final String SEQUENCED_ASSEMBLY_INGREDIENT_KEY = "ingredients";

    public SequencedAssemblyRollingRecipeSerializer(ProcessingRecipeBuilder.ProcessingRecipeFactory<RollingRecipe> factory) {
        super(factory);
    }

    protected void writeToJson(JsonObject json, RollingRecipe recipe) {
        super.writeToJson(json, (ProcessingRecipe)recipe);
    }

    protected ItemStack readOutput(JsonObject json) {
        JsonElement results;
        if (json.has(RESULT_KEY)) {
            JsonElement result = json.get(RESULT_KEY);
            if (result.isJsonObject() && result.getAsJsonObject().has("item")) {
                return ShapedRecipe.m_151274_((JsonObject)result.getAsJsonObject());
            }
        } else if (json.has(SEQUENCED_ASSEMBLY_RESULT_KEY) && (results = json.get(SEQUENCED_ASSEMBLY_RESULT_KEY)).isJsonArray() && !results.getAsJsonArray().isEmpty()) {
            JsonObject result = results.getAsJsonArray().get(0).getAsJsonObject();
            if (!result.has("count")) {
                result.add("count", (JsonElement)new JsonPrimitive((Number)1));
            }
            return ShapedRecipe.m_151274_((JsonObject)result);
        }
        return ItemStack.f_41583_;
    }

    protected Ingredient readIngredient(JsonObject json) {
        JsonElement jsonArray;
        if (json.has(INGREDIENT_KEY)) {
            return Ingredient.m_43917_((JsonElement)json.get(INGREDIENT_KEY).getAsJsonObject());
        }
        if (json.has(SEQUENCED_ASSEMBLY_INGREDIENT_KEY) && (jsonArray = json.get(SEQUENCED_ASSEMBLY_INGREDIENT_KEY)).isJsonArray() && !jsonArray.getAsJsonArray().isEmpty()) {
            return Ingredient.m_43917_((JsonElement)jsonArray.getAsJsonArray().get(0));
        }
        return Ingredient.f_43901_;
    }

    protected RollingRecipe readFromJson(ResourceLocation recipeId, JsonObject json) {
        ItemStack output = this.readOutput(json);
        Ingredient input = this.readIngredient(json);
        return new RollingRecipe(input, output, recipeId);
    }

    protected void writeToBuffer(FriendlyByteBuf buffer, RollingRecipe recipe) {
        buffer.m_130055_(recipe.output);
        recipe.ingredient.m_43923_(buffer);
    }

    protected RollingRecipe readFromBuffer(ResourceLocation recipeId, FriendlyByteBuf buffer) {
        ItemStack output = buffer.m_130267_();
        Ingredient input = Ingredient.m_43940_((FriendlyByteBuf)buffer);
        return new RollingRecipe(input, output, recipeId);
    }
}

