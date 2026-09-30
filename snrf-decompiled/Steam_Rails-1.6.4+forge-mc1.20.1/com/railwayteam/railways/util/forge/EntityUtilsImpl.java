/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.phys.BlockHitResult
 *  net.minecraftforge.common.ForgeHooks
 *  net.minecraftforge.event.entity.player.PlayerInteractEvent$RightClickBlock
 *  net.minecraftforge.eventbus.api.Event$Result
 *  net.minecraftforge.items.ItemHandlerHelper
 */
package com.railwayteam.railways.util.forge;

import com.railwayteam.railways.content.conductor.ConductorEntity;
import com.railwayteam.railways.forge.ConductorFakePlayerForge;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraftforge.common.ForgeHooks;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.items.ItemHandlerHelper;

public class EntityUtilsImpl {
    public static CompoundTag getPersistentData(Entity entity) {
        return entity.getPersistentData();
    }

    public static void givePlayerItem(Player player, ItemStack stack) {
        ItemHandlerHelper.giveItemToPlayer((Player)player, (ItemStack)stack);
    }

    public static ServerPlayer createConductorFakePlayer(ServerLevel level, ConductorEntity conductor) {
        return new ConductorFakePlayerForge(level, conductor);
    }

    public static double getReachDistance(Player player) {
        return player.getBlockReach();
    }

    public static boolean handleUseEvent(Player player, InteractionHand hand, BlockHitResult hit) {
        PlayerInteractEvent.RightClickBlock event = ForgeHooks.onRightClickBlock((Player)player, (InteractionHand)InteractionHand.MAIN_HAND, (BlockPos)hit.m_82425_(), (BlockHitResult)hit);
        return event.getResult() != Event.Result.DENY;
    }
}

