/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.flag.FeatureFlagSet
 *  net.minecraft.world.item.CreativeModeTab
 *  net.minecraft.world.item.ItemStack
 */
package snownee.kiwi.item;

import java.util.List;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

@FunctionalInterface
public interface ItemCategoryFiller {
    public void fillItemCategory(CreativeModeTab var1, FeatureFlagSet var2, boolean var3, List<ItemStack> var4);
}

