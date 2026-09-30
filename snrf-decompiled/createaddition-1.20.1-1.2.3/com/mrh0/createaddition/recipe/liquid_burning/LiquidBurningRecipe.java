/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.foundation.fluid.FluidIngredient
 *  net.minecraft.core.RegistryAccess
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.Items
 *  net.minecraft.world.item.crafting.Recipe
 *  net.minecraft.world.item.crafting.RecipeSerializer
 *  net.minecraft.world.item.crafting.RecipeType
 *  net.minecraft.world.level.ItemLike
 *  net.minecraft.world.level.Level
 */
package com.mrh0.createaddition.recipe.liquid_burning;

import com.mrh0.createaddition.index.CARecipes;
import com.mrh0.createaddition.recipe.FluidRecipeWrapper;
import com.simibubi.create.foundation.fluid.FluidIngredient;
import net.minecraft.core.RegistryAccess;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;

public class LiquidBurningRecipe
implements Recipe<FluidRecipeWrapper> {
    protected final ResourceLocation id;
    protected FluidIngredient fluidIngredients;
    protected int burnTime;
    protected boolean superheated;

    public LiquidBurningRecipe(ResourceLocation id, FluidIngredient fluid, int burnTime, boolean superheated) {
        this.id = id;
        this.fluidIngredients = fluid;
        this.burnTime = burnTime;
        this.superheated = superheated;
    }

    public boolean matches(FluidRecipeWrapper wrapper, Level world) {
        if (this.fluidIngredients == null) {
            return false;
        }
        if (wrapper == null) {
            return false;
        }
        if (wrapper.fluid == null) {
            return false;
        }
        return this.fluidIngredients.test(wrapper.fluid);
    }

    public ItemStack assemble(FluidRecipeWrapper pContainer, RegistryAccess pRegistryAccess) {
        return new ItemStack((ItemLike)Items.f_41852_);
    }

    public boolean m_8004_(int w, int h) {
        return true;
    }

    public ItemStack m_8043_(RegistryAccess pRegistryAccess) {
        return new ItemStack((ItemLike)Items.f_41852_);
    }

    public ResourceLocation m_6423_() {
        return this.id;
    }

    public RecipeSerializer<?> m_7707_() {
        return (RecipeSerializer)CARecipes.LIQUID_BURNING.get();
    }

    public RecipeType<?> m_6671_() {
        return CARecipes.LIQUID_BURNING_TYPE.get();
    }

    public FluidIngredient getFluidIngredient() {
        return this.fluidIngredients;
    }

    public int getBurnTime() {
        return this.burnTime;
    }

    public boolean isSuperheated() {
        return this.superheated;
    }
}

