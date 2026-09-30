/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dev.architectury.injectables.annotations.ExpectPlatform
 *  dev.architectury.injectables.annotations.ExpectPlatform$Transformed
 *  net.minecraft.world.entity.monster.EnderMan
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.ItemStack
 *  org.jetbrains.annotations.Contract
 */
package com.railwayteam.railways.util;

import com.railwayteam.railways.util.forge.ItemUtilsImpl;
import dev.architectury.injectables.annotations.ExpectPlatform;
import net.minecraft.world.entity.monster.EnderMan;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Contract;

public class ItemUtils {
    /*
     * WARNING - void declaration
     */
    @ExpectPlatform
    @Contract
    @ExpectPlatform.Transformed
    public static boolean blocksEndermanView(ItemStack stack, Player wearer, EnderMan enderman) {
        void var2_2;
        void var1_1;
        return ItemUtilsImpl.blocksEndermanView(stack, (Player)var1_1, (EnderMan)var2_2);
    }
}

