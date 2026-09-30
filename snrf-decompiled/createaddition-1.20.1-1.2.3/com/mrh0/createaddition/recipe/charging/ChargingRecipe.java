/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.RegistryAccess
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.crafting.Ingredient
 *  net.minecraft.world.item.crafting.Recipe
 *  net.minecraft.world.item.crafting.RecipeSerializer
 *  net.minecraft.world.item.crafting.RecipeType
 *  net.minecraft.world.level.Level
 *  net.minecraftforge.items.wrapper.RecipeWrapper
 */
package com.mrh0.createaddition.recipe.charging;

import com.mrh0.createaddition.index.CARecipes;
import net.minecraft.core.RegistryAccess;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;
import net.minecraftforge.items.wrapper.RecipeWrapper;

public class ChargingRecipe
implements Recipe<RecipeWrapper> {
    public final ResourceLocation id;
    public Ingredient ingredient;
    public ItemStack output;
    public int energy;
    public int maxChargeRate;

    public ChargingRecipe(ResourceLocation id, Ingredient ingredient, ItemStack output, int energy, int maxChargeRate) {
        this.id = id;
        this.ingredient = ingredient;
        this.output = output;
        this.energy = energy;
        this.maxChargeRate = maxChargeRate;
    }

    public boolean matches(RecipeWrapper wrapper, Level world) {
        if (this.ingredient == null) {
            return false;
        }
        if (wrapper == null) {
            return false;
        }
        if (wrapper.m_8020_(0) == null) {
            return false;
        }
        return this.ingredient.test(wrapper.m_8020_(0));
    }

    public ItemStack assemble(RecipeWrapper pContainer, RegistryAccess pRegistryAccess) {
        return this.output;
    }

    public boolean m_8004_(int w, int h) {
        return true;
    }

    public ItemStack m_8043_(RegistryAccess pRegistryAccess) {
        return this.output;
    }

    public ItemStack getResultItem() {
        return this.output;
    }

    public ResourceLocation m_6423_() {
        return this.id;
    }

    public RecipeSerializer<?> m_7707_() {
        return (RecipeSerializer)CARecipes.CHARGING.get();
    }

    public RecipeType<?> m_6671_() {
        return CARecipes.CHARGING_TYPE.get();
    }

    public int getEnergy() {
        return this.energy;
    }

    public int getMaxChargeRate() {
        return this.maxChargeRate;
    }
}

