/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  net.minecraft.core.NonNullList
 *  net.minecraft.network.FriendlyByteBuf
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.inventory.CraftingContainer
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.crafting.Recipe
 *  net.minecraft.world.item.crafting.RecipeSerializer
 *  net.minecraft.world.item.crafting.ShapedRecipe
 */
package snownee.kiwi.recipe.crafting;

import com.google.gson.JsonObject;
import net.minecraft.core.NonNullList;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.CraftingContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.ShapedRecipe;
import snownee.kiwi.data.DataModule;

public class NoContainersShapedRecipe
extends ShapedRecipe {
    public NoContainersShapedRecipe(ShapedRecipe rawRecipe) {
        super(rawRecipe.m_6423_(), rawRecipe.m_6076_(), rawRecipe.m_245232_(), rawRecipe.m_44220_(), rawRecipe.m_44221_(), rawRecipe.m_7527_(), rawRecipe.m_8043_(null));
    }

    public NonNullList<ItemStack> getRemainingItems(CraftingContainer inv) {
        return NonNullList.m_122780_((int)inv.m_6643_(), (Object)ItemStack.f_41583_);
    }

    public RecipeSerializer<?> m_7707_() {
        return DataModule.SHAPED_NO_CONTAINERS.get();
    }

    public static class Serializer
    implements RecipeSerializer<NoContainersShapedRecipe> {
        public NoContainersShapedRecipe fromJson(ResourceLocation recipeId, JsonObject json) {
            return new NoContainersShapedRecipe((ShapedRecipe)RecipeSerializer.f_44076_.m_6729_(recipeId, json));
        }

        public NoContainersShapedRecipe fromNetwork(ResourceLocation recipeId, FriendlyByteBuf buffer) {
            return new NoContainersShapedRecipe((ShapedRecipe)RecipeSerializer.f_44076_.m_8005_(recipeId, buffer));
        }

        public void toNetwork(FriendlyByteBuf buffer, NoContainersShapedRecipe recipe) {
            RecipeSerializer.f_44076_.m_6178_(buffer, (Recipe)recipe);
        }
    }
}

