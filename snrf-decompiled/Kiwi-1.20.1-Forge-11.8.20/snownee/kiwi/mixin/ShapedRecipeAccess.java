/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonObject
 *  net.minecraft.core.NonNullList
 *  net.minecraft.world.item.crafting.Ingredient
 *  net.minecraft.world.item.crafting.ShapedRecipe
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.gen.Invoker
 */
package snownee.kiwi.mixin;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.util.Map;
import net.minecraft.core.NonNullList;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.ShapedRecipe;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(value={ShapedRecipe.class})
public interface ShapedRecipeAccess {
    @Invoker
    public static Map<String, Ingredient> callKeyFromJson(JsonObject p_44211_) {
        throw new IllegalStateException();
    }

    @Invoker
    public static String[] callPatternFromJson(JsonArray p_44197_) {
        throw new IllegalStateException();
    }

    @Invoker
    public static String[] callShrink(String ... p_44187_) {
        throw new IllegalStateException();
    }

    @Invoker
    public static NonNullList<Ingredient> callDissolvePattern(String[] p_44203_, Map<String, Ingredient> p_44204_, int p_44205_, int p_44206_) {
        throw new IllegalStateException();
    }
}

