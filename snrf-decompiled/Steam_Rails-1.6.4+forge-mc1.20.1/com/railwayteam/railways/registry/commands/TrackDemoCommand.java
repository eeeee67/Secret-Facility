/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.arguments.ArgumentType
 *  com.mojang.brigadier.builder.ArgumentBuilder
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  com.simibubi.create.content.trains.track.TrackMaterial
 *  com.simibubi.create.foundation.utility.Components
 *  net.minecraft.commands.CommandSourceStack
 *  net.minecraft.commands.Commands
 *  net.minecraft.commands.arguments.coordinates.BlockPosArgument
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.BlockPos$MutableBlockPos
 *  net.minecraft.core.registries.BuiltInRegistries
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.world.item.BlockItem
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.crafting.Ingredient
 *  net.minecraft.world.item.crafting.Ingredient$ItemValue
 *  net.minecraft.world.item.crafting.Ingredient$Value
 *  net.minecraft.world.level.ItemLike
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraft.world.level.block.SlabBlock
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.block.state.properties.Property
 *  net.minecraft.world.level.block.state.properties.SlabType
 */
package com.railwayteam.railways.registry.commands;

import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.railwayteam.railways.compat.tracks.SoftIngredient;
import com.simibubi.create.content.trains.track.TrackMaterial;
import com.simibubi.create.foundation.utility.Components;
import java.util.Optional;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.coordinates.BlockPosArgument;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.block.state.properties.SlabType;

public class TrackDemoCommand {
    public static ArgumentBuilder<CommandSourceStack, ?> register() {
        return ((LiteralArgumentBuilder)Commands.m_82127_((String)"track_demo").requires(cs -> cs.m_6761_(2))).then(Commands.m_82129_((String)"pos", (ArgumentType)BlockPosArgument.m_118239_()).executes(ctx -> {
            BlockPos origin = BlockPosArgument.m_118242_((CommandContext)ctx, (String)"pos");
            BlockPos.MutableBlockPos pos = origin.m_122032_();
            for (TrackMaterial material : TrackMaterial.ALL.values()) {
                ServerLevel level = ((CommandSourceStack)ctx.getSource()).m_81372_();
                BlockState trackState = material.getBlock().m_49966_();
                level.m_46597_((BlockPos)pos, trackState);
                if (material.sleeperIngredient != null && !material.sleeperIngredient.m_43947_()) {
                    Ingredient.ItemValue itemValue;
                    Item patt2304$temp;
                    Ingredient.Value patt2132$temp;
                    if (material.sleeperIngredient.f_43902_.length >= 1 && (patt2132$temp = material.sleeperIngredient.f_43902_[0]) instanceof Ingredient.ItemValue && (patt2304$temp = (itemValue = (Ingredient.ItemValue)patt2132$temp).m_6223_().stream().findFirst().orElseGet(() -> new ItemStack((ItemLike)Blocks.f_50016_)).m_41720_()) instanceof BlockItem) {
                        BlockItem blockItem = (BlockItem)patt2304$temp;
                        BlockState baseState = blockItem.m_40614_().m_49966_();
                        if (baseState.m_61138_((Property)SlabBlock.f_56353_)) {
                            baseState = (BlockState)baseState.m_61124_((Property)SlabBlock.f_56353_, (Comparable)SlabType.DOUBLE);
                        }
                        level.m_46597_(pos.m_122030_(3), baseState);
                        level.m_46597_(pos.m_122030_(3).m_7494_(), baseState);
                    } else {
                        Ingredient patt2848$temp = material.sleeperIngredient;
                        if (patt2848$temp instanceof SoftIngredient) {
                            SoftIngredient softIngredient = (SoftIngredient)patt2848$temp;
                            Optional baseBlock = BuiltInRegistries.f_256975_.m_6612_(softIngredient.item);
                            if (baseBlock.isPresent()) {
                                BlockState baseState = ((Block)baseBlock.get()).m_49966_();
                                if (baseState.m_61138_((Property)SlabBlock.f_56353_)) {
                                    baseState = (BlockState)baseState.m_61124_((Property)SlabBlock.f_56353_, (Comparable)SlabType.DOUBLE);
                                }
                                level.m_46597_(pos.m_122030_(3), baseState);
                                level.m_46597_(pos.m_122030_(3).m_7494_(), baseState);
                            }
                        }
                    }
                }
                pos.m_122184_(0, 0, 1);
            }
            ((CommandSourceStack)ctx.getSource()).m_288197_(() -> Components.literal((String)"Placed tracks"), true);
            return 1;
        }));
    }
}

