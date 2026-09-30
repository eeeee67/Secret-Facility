/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.PoseStack
 *  com.simibubi.create.compat.jei.category.CreateRecipeCategory$Info
 *  com.simibubi.create.foundation.gui.AllGuiTextures
 *  mezz.jei.api.gui.builder.IRecipeLayoutBuilder
 *  mezz.jei.api.gui.ingredient.IRecipeSlotsView
 *  mezz.jei.api.recipe.IFocusGroup
 *  mezz.jei.api.recipe.RecipeIngredientRole
 *  net.minecraft.client.gui.GuiGraphics
 */
package com.mrh0.createaddition.compat.jei;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mrh0.createaddition.compat.jei.AnimatedTeslaCoil;
import com.mrh0.createaddition.compat.jei.CARecipeCategory;
import com.mrh0.createaddition.recipe.charging.ChargingRecipe;
import com.mrh0.createaddition.util.ClientMinecraftWrapper;
import com.mrh0.createaddition.util.Util;
import com.simibubi.create.compat.jei.category.CreateRecipeCategory;
import com.simibubi.create.foundation.gui.AllGuiTextures;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import net.minecraft.client.gui.GuiGraphics;

public class ChargingCategory
extends CARecipeCategory<ChargingRecipe> {
    private AnimatedTeslaCoil tesla_coil = new AnimatedTeslaCoil();

    public ChargingCategory(CreateRecipeCategory.Info<ChargingRecipe> info) {
        super(info);
    }

    public void setRecipe(IRecipeLayoutBuilder builder, ChargingRecipe recipe, IFocusGroup focuses) {
        builder.addSlot(RecipeIngredientRole.INPUT, 15, 9).setBackground(ChargingCategory.getRenderedSlot(), -1, -1).addIngredients(recipe.ingredient);
        builder.addSlot(RecipeIngredientRole.OUTPUT, 140, 28).setBackground(ChargingCategory.getRenderedSlot(), -1, -1).addItemStack(recipe.getResultItem());
    }

    public void draw(ChargingRecipe recipe, IRecipeSlotsView iRecipeSlotsView, GuiGraphics gg, double mouseX, double mouseY) {
        PoseStack matrixStack = gg.m_280168_();
        AllGuiTextures.JEI_ARROW.render(gg, 85, 32);
        AllGuiTextures.JEI_DOWN_ARROW.render(gg, 43, 4);
        this.tesla_coil.draw(gg, 48, 27);
        gg.m_280488_(ClientMinecraftWrapper.getFont(), Util.format(recipe.energy) + "fe", 86, 9, 0x404040);
    }
}

