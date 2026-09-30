/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.foundation.recipe.IRecipeTypeInfo
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.item.crafting.RecipeSerializer
 *  net.minecraft.world.item.crafting.RecipeType
 */
package com.mrh0.createaddition.recipe.rolling;

import com.mrh0.createaddition.recipe.rolling.RollingRecipe;
import com.mrh0.createaddition.recipe.rolling.SequencedAssemblyRollingRecipeSerializer;
import com.simibubi.create.foundation.recipe.IRecipeTypeInfo;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;

public class RollingRecipeInfo
implements IRecipeTypeInfo {
    private ResourceLocation id;
    private SequencedAssemblyRollingRecipeSerializer serializer;
    private RecipeType<RollingRecipe> type;

    public RollingRecipeInfo(ResourceLocation id, SequencedAssemblyRollingRecipeSerializer serializer, RecipeType<RollingRecipe> type) {
        this.id = id;
        this.serializer = serializer;
        this.type = type;
    }

    public ResourceLocation getId() {
        return this.id;
    }

    public <T extends RecipeSerializer<?>> T getSerializer() {
        return (T)((Object)this.serializer);
    }

    public <T extends RecipeType<?>> T getType() {
        return (T)this.type;
    }
}

