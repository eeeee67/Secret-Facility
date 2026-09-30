/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  mezz.jei.api.IModPlugin
 *  mezz.jei.api.JeiPlugin
 *  mezz.jei.api.constants.RecipeTypes
 *  mezz.jei.api.registration.IRecipeRegistration
 *  net.minecraft.resources.ResourceLocation
 */
package snownee.kiwi.customization.compat.jei;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.constants.RecipeTypes;
import mezz.jei.api.registration.IRecipeRegistration;
import net.minecraft.resources.ResourceLocation;
import snownee.kiwi.Kiwi;
import snownee.kiwi.customization.CustomizationHooks;
import snownee.kiwi.customization.block.family.BlockFamilies;
import snownee.kiwi.customization.block.family.BlockFamily;
import snownee.kiwi.customization.block.family.StonecutterRecipeMaker;
import snownee.kiwi.util.KHolder;
import snownee.kiwi.util.NotNullByDefault;

@JeiPlugin
@NotNullByDefault
public class JEICompat
implements IModPlugin {
    public static final ResourceLocation ID = Kiwi.id("customization");

    public ResourceLocation getPluginUid() {
        return ID;
    }

    public void registerRecipes(IRecipeRegistration registration) {
        if (CustomizationHooks.isEnabled()) {
            ArrayList recipes = Lists.newArrayList();
            for (KHolder<BlockFamily> holder : BlockFamilies.all()) {
                BlockFamily family = holder.value();
                if (family.stonecutterSource().isPresent()) {
                    recipes.addAll(StonecutterRecipeMaker.makeRecipes("to", holder));
                }
                if (!family.stonecutterExchange()) continue;
                recipes.addAll(StonecutterRecipeMaker.makeRecipes("exchange_in_viewer", holder));
            }
            registration.addRecipes(RecipeTypes.STONECUTTING, (List)recipes);
        }
    }
}

