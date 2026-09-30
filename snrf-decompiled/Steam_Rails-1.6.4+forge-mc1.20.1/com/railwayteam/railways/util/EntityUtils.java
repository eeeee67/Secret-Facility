/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dev.architectury.injectables.annotations.ExpectPlatform
 *  dev.architectury.injectables.annotations.ExpectPlatform$Transformed
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.phys.BlockHitResult
 *  org.jetbrains.annotations.Contract
 */
package com.railwayteam.railways.util;

import com.railwayteam.railways.content.conductor.ConductorEntity;
import com.railwayteam.railways.util.forge.EntityUtilsImpl;
import dev.architectury.injectables.annotations.ExpectPlatform;
import java.util.function.Predicate;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.Contract;

public class EntityUtils {
    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static CompoundTag getPersistentData(Entity entity) {
        return EntityUtilsImpl.getPersistentData(entity);
    }

    /*
     * WARNING - void declaration
     */
    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static void givePlayerItem(Player player, ItemStack stack) {
        void var1_1;
        EntityUtilsImpl.givePlayerItem(player, (ItemStack)var1_1);
    }

    /*
     * WARNING - void declaration
     */
    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static ServerPlayer createConductorFakePlayer(ServerLevel level, ConductorEntity conductor) {
        void var1_1;
        return EntityUtilsImpl.createConductorFakePlayer(level, (ConductorEntity)var1_1);
    }

    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static double getReachDistance(Player player) {
        return EntityUtilsImpl.getReachDistance(player);
    }

    /*
     * WARNING - void declaration
     */
    @ExpectPlatform
    @Contract
    @ExpectPlatform.Transformed
    public static boolean handleUseEvent(Player player, InteractionHand hand, BlockHitResult hit) {
        void var2_2;
        void var1_1;
        return EntityUtilsImpl.handleUseEvent(player, (InteractionHand)var1_1, (BlockHitResult)var2_2);
    }

    public static boolean isHolding(Player player, Predicate<ItemStack> predicate) {
        return predicate.test(player.m_21120_(InteractionHand.MAIN_HAND)) || predicate.test(player.m_21120_(InteractionHand.OFF_HAND));
    }

    public static boolean isHoldingItem(Player player, Predicate<Item> predicate) {
        return EntityUtils.isHolding(player, stack -> predicate.test(stack.m_41720_()));
    }
}

