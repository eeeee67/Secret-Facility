/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.compat.jei.category.CreateRecipeCategory
 *  com.simibubi.create.compat.jei.category.CreateRecipeCategory$Info
 *  net.minecraft.world.item.crafting.Recipe
 */
package com.mrh0.createaddition.compat.jei;

import com.simibubi.create.compat.jei.category.CreateRecipeCategory;
import net.minecraft.world.item.crafting.Recipe;

public abstract class CARecipeCategory<T extends Recipe<?>>
extends CreateRecipeCategory<T> {
    public CARecipeCategory(CreateRecipeCategory.Info<T> info) {
        super(info);
    }
}

