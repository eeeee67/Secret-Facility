/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.item.ItemEntity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.ItemStack
 *  net.minecraftforge.event.ForgeEventFactory
 */
package team.creative.creativecore.common.loader;

import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.ForgeEventFactory;
import team.creative.creativecore.common.loader.ILoaderUtils;

public class ForgeLoaderUtils
implements ILoaderUtils {
    @Override
    public int getLifeSpan(ItemEntity item) {
        return item.lifespan;
    }

    @Override
    public int onItemPickup(ItemEntity item, Player player) {
        return ForgeEventFactory.onItemPickup((ItemEntity)item, (Player)player);
    }

    @Override
    public void firePlayerItemPickupEvent(Player player, ItemEntity item, ItemStack stack) {
        ForgeEventFactory.firePlayerItemPickupEvent((Player)player, (ItemEntity)item, (ItemStack)stack);
    }
}

