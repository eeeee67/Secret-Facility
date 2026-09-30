/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.AllBlocks
 *  com.simibubi.create.content.processing.burner.BlazeBurnerBlock
 *  com.simibubi.create.content.processing.burner.BlazeBurnerBlock$HeatLevel
 *  com.simibubi.create.content.processing.burner.BlazeBurnerBlockEntity
 *  net.minecraft.core.Direction
 *  net.minecraft.world.InteractionResult
 *  net.minecraft.world.level.LevelAccessor
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.block.state.properties.Property
 *  net.minecraftforge.event.TickEvent$ClientTickEvent
 *  net.minecraftforge.event.TickEvent$LevelTickEvent
 *  net.minecraftforge.event.TickEvent$Phase
 *  net.minecraftforge.event.TickEvent$ServerTickEvent
 *  net.minecraftforge.event.entity.player.PlayerInteractEvent$RightClickBlock
 *  net.minecraftforge.event.level.LevelEvent$Load
 *  net.minecraftforge.eventbus.api.SubscribeEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 */
package com.mrh0.createaddition.event;

import com.mrh0.createaddition.blocks.liquid_blaze_burner.LiquidBlazeBurnerBlock;
import com.mrh0.createaddition.blocks.portable_energy_interface.PortableEnergyManager;
import com.mrh0.createaddition.debug.CADebugger;
import com.mrh0.createaddition.energy.network.EnergyNetworkManager;
import com.mrh0.createaddition.index.CABlocks;
import com.mrh0.createaddition.index.CAItems;
import com.mrh0.createaddition.network.ObservePacket;
import com.simibubi.create.AllBlocks;
import com.simibubi.create.content.processing.burner.BlazeBurnerBlock;
import com.simibubi.create.content.processing.burner.BlazeBurnerBlockEntity;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.event.level.LevelEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber
public class GameEvents {
    private static final Direction[] horizontalDirections = new Direction[]{Direction.NORTH, Direction.EAST, Direction.SOUTH, Direction.WEST};

    @SubscribeEvent
    public static void worldTickEvent(TickEvent.LevelTickEvent evt) {
        if (evt.level.m_5776_()) {
            return;
        }
        if (evt.phase == TickEvent.Phase.END) {
            return;
        }
        EnergyNetworkManager.tickWorld((LevelAccessor)evt.level);
    }

    @SubscribeEvent
    public static void serverTickEvent(TickEvent.ServerTickEvent evt) {
        if (evt.phase == TickEvent.Phase.END) {
            return;
        }
        PortableEnergyManager.tick();
    }

    @SubscribeEvent
    public static void clientTickEvent(TickEvent.ClientTickEvent evt) {
        if (evt.phase == TickEvent.Phase.START) {
            return;
        }
        ObservePacket.tick();
        CADebugger.tick();
    }

    @SubscribeEvent
    public static void loadEvent(LevelEvent.Load evt) {
        if (evt.getLevel().m_5776_()) {
            return;
        }
        new EnergyNetworkManager(evt.getLevel());
    }

    @SubscribeEvent
    public static void interact(PlayerInteractEvent.RightClickBlock evt) {
        try {
            if (evt.getLevel().m_5776_()) {
                return;
            }
            BlockState state = evt.getLevel().m_8055_(evt.getPos());
            if (evt.getItemStack().m_41720_() == CAItems.STRAW.get() && evt.getLevel().m_7702_(evt.getPos()) instanceof BlazeBurnerBlockEntity && state.m_60713_((Block)AllBlocks.BLAZE_BURNER.get())) {
                BlockState newState = (BlockState)((BlockState)CABlocks.LIQUID_BLAZE_BURNER.getDefaultState().m_61124_(LiquidBlazeBurnerBlock.HEAT_LEVEL, (Comparable)BlazeBurnerBlock.HeatLevel.SMOULDERING)).m_61124_((Property)LiquidBlazeBurnerBlock.f_54117_, (Comparable)((Direction)state.m_61143_((Property)BlazeBurnerBlock.f_54117_)));
                evt.getLevel().m_46597_(evt.getPos(), newState);
                if (!evt.getEntity().m_7500_()) {
                    evt.getItemStack().m_41774_(1);
                }
                evt.setCancellationResult(InteractionResult.SUCCESS);
                evt.setCanceled(true);
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }
}

