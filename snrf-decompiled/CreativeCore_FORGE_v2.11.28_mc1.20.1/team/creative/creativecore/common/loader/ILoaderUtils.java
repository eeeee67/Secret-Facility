/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.item.ItemEntity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.ItemStack
 */
package team.creative.creativecore.common.loader;

import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

public interface ILoaderUtils {
    public int getLifeSpan(ItemEntity var1);

    public int onItemPickup(ItemEntity var1, Player var2);

    public void firePlayerItemPickupEvent(Player var1, ItemEntity var2, ItemStack var3);
}

