/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  javax.annotation.Nonnull
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.crafting.Recipe
 *  net.minecraft.world.item.crafting.RecipeSerializer
 *  net.minecraft.world.item.crafting.ShapedRecipe
 *  net.minecraftforge.common.crafting.CraftingHelper
 *  net.minecraftforge.common.crafting.conditions.ICondition$IContext
 */
package com.mrh0.createaddition.recipe;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import javax.annotation.Nonnull;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.ShapedRecipe;
import net.minecraftforge.common.crafting.CraftingHelper;
import net.minecraftforge.common.crafting.conditions.ICondition;

public abstract class CARecipeSerializer<R extends Recipe<?>>
implements RecipeSerializer<R> {
    public abstract ItemStack getIcon();

    public final R fromJson(ResourceLocation recipeId, JsonObject json, ICondition.IContext context) {
        if (CraftingHelper.processConditions((JsonObject)json, (String)"conditions", (ICondition.IContext)context)) {
            return this.readFromJson(recipeId, json, context);
        }
        return null;
    }

    public R m_6729_(@Nonnull ResourceLocation recipeId, @Nonnull JsonObject serializedRecipe) {
        return null;
    }

    protected ItemStack readOutput(JsonElement outputObject) {
        if (outputObject.isJsonObject() && outputObject.getAsJsonObject().has("item")) {
            return ShapedRecipe.m_151274_((JsonObject)outputObject.getAsJsonObject());
        }
        return null;
    }

    public abstract R readFromJson(ResourceLocation var1, JsonObject var2, ICondition.IContext var3);
}

