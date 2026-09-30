/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.compat.jei.category.sequencedAssembly.SequencedAssemblySubCategory
 *  com.simibubi.create.content.processing.recipe.ProcessingOutput
 *  com.simibubi.create.content.processing.recipe.ProcessingRecipe
 *  com.simibubi.create.content.processing.recipe.ProcessingRecipeBuilder$ProcessingRecipeParams
 *  com.simibubi.create.content.processing.sequenced.IAssemblyRecipe
 *  com.simibubi.create.foundation.recipe.IRecipeTypeInfo
 *  net.minecraft.ChatFormatting
 *  net.minecraft.core.RegistryAccess
 *  net.minecraft.network.chat.Component
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.crafting.Ingredient
 *  net.minecraft.world.item.crafting.RecipeSerializer
 *  net.minecraft.world.item.crafting.RecipeType
 *  net.minecraft.world.level.ItemLike
 *  net.minecraft.world.level.Level
 *  net.minecraftforge.items.wrapper.RecipeWrapper
 */
package com.mrh0.createaddition.recipe.rolling;

import com.mrh0.createaddition.compat.jei.RollingMillAssemblySubCategory;
import com.mrh0.createaddition.index.CABlocks;
import com.mrh0.createaddition.index.CARecipes;
import com.mrh0.createaddition.recipe.rolling.RollingMillRecipeParams;
import com.mrh0.createaddition.recipe.rolling.RollingRecipeInfo;
import com.mrh0.createaddition.recipe.rolling.SequencedAssemblyRollingRecipeSerializer;
import com.simibubi.create.compat.jei.category.sequencedAssembly.SequencedAssemblySubCategory;
import com.simibubi.create.content.processing.recipe.ProcessingOutput;
import com.simibubi.create.content.processing.recipe.ProcessingRecipe;
import com.simibubi.create.content.processing.recipe.ProcessingRecipeBuilder;
import com.simibubi.create.content.processing.sequenced.IAssemblyRecipe;
import com.simibubi.create.foundation.recipe.IRecipeTypeInfo;
import java.util.List;
import java.util.Set;
import java.util.function.Supplier;
import net.minecraft.ChatFormatting;
import net.minecraft.core.RegistryAccess;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraftforge.items.wrapper.RecipeWrapper;

public class RollingRecipe
extends ProcessingRecipe<RecipeWrapper>
implements IAssemblyRecipe {
    protected final ItemStack output;
    protected final ResourceLocation id;
    protected final Ingredient ingredient;

    protected RollingRecipe(Ingredient ingredient, ItemStack output, ResourceLocation id) {
        super((IRecipeTypeInfo)new RollingRecipeInfo(id, (SequencedAssemblyRollingRecipeSerializer)((Object)CARecipes.ROLLING.get()), CARecipes.ROLLING_TYPE.get()), (ProcessingRecipeBuilder.ProcessingRecipeParams)new RollingMillRecipeParams(id, ingredient, new ProcessingOutput(output, 1.0f)));
        this.output = output;
        this.id = id;
        this.ingredient = ingredient;
    }

    public static void register() {
    }

    public Ingredient getIngredient() {
        return this.ingredient;
    }

    public boolean matches(RecipeWrapper inv, Level worldIn) {
        if (inv.m_7983_()) {
            return false;
        }
        return this.ingredient.test(inv.m_8020_(0));
    }

    protected int getMaxInputCount() {
        return 1;
    }

    protected int getMaxOutputCount() {
        return 1;
    }

    public ItemStack assemble(RecipeWrapper inv, RegistryAccess registryAccess) {
        return this.output;
    }

    public boolean m_8004_(int width, int height) {
        return width * height > 0;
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
        return (RecipeSerializer)CARecipes.ROLLING.get();
    }

    public RecipeType<?> m_6671_() {
        return CARecipes.ROLLING_TYPE.get();
    }

    public ItemStack m_8042_() {
        return this.output;
    }

    public boolean m_5598_() {
        return true;
    }

    public Component getDescriptionForAssembly() {
        return Component.m_237115_((String)"createaddition.recipe.rolling.sequence").m_130940_(ChatFormatting.DARK_GREEN);
    }

    public void addRequiredMachines(Set<ItemLike> set) {
        set.add((ItemLike)CABlocks.ROLLING_MILL.get());
    }

    public void addAssemblyIngredients(List<Ingredient> list) {
    }

    public Supplier<Supplier<SequencedAssemblySubCategory>> getJEISubCategory() {
        return () -> RollingMillAssemblySubCategory::new;
    }
}

