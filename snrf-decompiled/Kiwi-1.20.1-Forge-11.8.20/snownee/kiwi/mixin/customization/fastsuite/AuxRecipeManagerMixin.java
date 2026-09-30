/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.injector.ModifyReturnValue
 *  dev.shadowsoffire.fastsuite.AuxRecipeManager
 *  net.minecraft.world.Container
 *  net.minecraft.world.item.crafting.Recipe
 *  net.minecraft.world.item.crafting.RecipeType
 *  net.minecraft.world.level.Level
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 */
package snownee.kiwi.mixin.customization.fastsuite;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import dev.shadowsoffire.fastsuite.AuxRecipeManager;
import java.util.List;
import java.util.Optional;
import net.minecraft.world.Container;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import snownee.kiwi.customization.block.family.StonecutterRecipeMaker;

@Mixin(value={AuxRecipeManager.class})
public class AuxRecipeManagerMixin {
    @ModifyReturnValue(method={"getRecipesFor"}, at={@At(value="RETURN")})
    private <C extends Container, T extends Recipe<C>> List<T> kiwi$addFakeStonecutterRecipes(List<T> recipes, RecipeType<T> pRecipeType, C pInventory) {
        if (pRecipeType == RecipeType.f_44112_) {
            return StonecutterRecipeMaker.appendRecipesFor(recipes, pInventory);
        }
        return recipes;
    }

    @ModifyReturnValue(method={"getRecipeFor(Lnet/minecraft/world/item/crafting/RecipeType;Lnet/minecraft/world/Container;Lnet/minecraft/world/level/Level;)Ljava/util/Optional;"}, at={@At(value="RETURN")})
    private <C extends Container, T extends Recipe<C>> Optional<T> kiwi$injectFakeStonecutterRecipe(Optional<T> original, RecipeType<T> pRecipeType, C pInventory, Level level) {
        if (pRecipeType == RecipeType.f_44112_ && original.isEmpty()) {
            return StonecutterRecipeMaker.appendRecipesFor(List.of(), pInventory).stream().findAny();
        }
        return original;
    }
}

