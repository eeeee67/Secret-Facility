/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.item.crafting.RecipeSerializer
 *  net.minecraftforge.common.crafting.CraftingHelper
 *  net.minecraftforge.common.crafting.IIngredientSerializer
 *  net.minecraftforge.common.crafting.conditions.IConditionSerializer
 */
package snownee.kiwi.data;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraftforge.common.crafting.CraftingHelper;
import net.minecraftforge.common.crafting.IIngredientSerializer;
import net.minecraftforge.common.crafting.conditions.IConditionSerializer;
import snownee.kiwi.AbstractModule;
import snownee.kiwi.KiwiGO;
import snownee.kiwi.KiwiModule;
import snownee.kiwi.recipe.AlternativesIngredient;
import snownee.kiwi.recipe.EvalCondition;
import snownee.kiwi.recipe.FullBlockIngredient;
import snownee.kiwi.recipe.ModuleLoadedCondition;
import snownee.kiwi.recipe.TryParseCondition;
import snownee.kiwi.recipe.crafting.KiwiShapelessRecipe;
import snownee.kiwi.recipe.crafting.NoContainersShapedRecipe;
import snownee.kiwi.recipe.crafting.RetextureRecipe;

@KiwiModule(value="data")
public final class DataModule
extends AbstractModule {
    public static final KiwiGO<RecipeSerializer<NoContainersShapedRecipe>> SHAPED_NO_CONTAINERS = DataModule.go(NoContainersShapedRecipe.Serializer::new);
    public static final KiwiGO<RecipeSerializer<RetextureRecipe>> RETEXTURE = DataModule.go(RetextureRecipe.Serializer::new);
    public static final KiwiGO<RecipeSerializer<KiwiShapelessRecipe>> SHAPELESS = DataModule.go(KiwiShapelessRecipe.Serializer::new);

    @Override
    protected void preInit() {
        CraftingHelper.register((IConditionSerializer)ModuleLoadedCondition.Serializer.INSTANCE);
        CraftingHelper.register((IConditionSerializer)TryParseCondition.Serializer.INSTANCE);
        CraftingHelper.register((IConditionSerializer)EvalCondition.Serializer.INSTANCE);
        CraftingHelper.register((ResourceLocation)FullBlockIngredient.ID, (IIngredientSerializer)FullBlockIngredient.SERIALIZER);
        CraftingHelper.register((ResourceLocation)AlternativesIngredient.ID, (IIngredientSerializer)AlternativesIngredient.SERIALIZER);
    }
}

