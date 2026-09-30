/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.arguments.ArgumentType
 *  com.mojang.brigadier.builder.ArgumentBuilder
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  com.simibubi.create.foundation.utility.Components
 *  net.minecraft.commands.CommandSourceStack
 *  net.minecraft.commands.Commands
 *  net.minecraft.commands.arguments.coordinates.BlockPosArgument
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.BlockPos$MutableBlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.network.chat.Component
 *  net.minecraft.world.item.DyeColor
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.Level
 *  org.jetbrains.annotations.Nullable
 */
package com.railwayteam.railways.registry.commands;

import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.railwayteam.railways.content.conductor.ConductorEntity;
import com.railwayteam.railways.registry.CRBlockPartials;
import com.railwayteam.railways.registry.CRItems;
import com.simibubi.create.foundation.utility.Components;
import java.util.HashSet;
import java.util.Set;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.coordinates.BlockPosArgument;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

public class ConductorDemoCommand {
    public static ArgumentBuilder<CommandSourceStack, ?> register() {
        return ((LiteralArgumentBuilder)Commands.m_82127_((String)"conductor_demo").requires(cs -> cs.m_6761_(2))).then(Commands.m_82129_((String)"pos", (ArgumentType)BlockPosArgument.m_118239_()).executes(ctx -> {
            ItemStack capStack;
            BlockPos origin = BlockPosArgument.m_118242_((CommandContext)ctx, (String)"pos");
            BlockPos.MutableBlockPos pos = origin.m_122032_();
            HashSet<String> customCapNames = new HashSet<String>();
            customCapNames.addAll(CRBlockPartials.CUSTOM_CONDUCTOR_CAPS.keySet());
            customCapNames.addAll(CRBlockPartials.CUSTOM_CONDUCTOR_SKINS.keySet());
            Set<String> customConductorNames = CRBlockPartials.CUSTOM_CONDUCTOR_SKINS_FOR_NAME.keySet();
            int i = 0;
            for (String name : customCapNames) {
                capStack = CRItems.ITEM_CONDUCTOR_CAP.get(DyeColor.values()[i++ % DyeColor.values().length]).asStack();
                capStack.m_41714_((Component)Components.literal((String)name));
                ConductorDemoCommand.spawnConductor((Level)((CommandSourceStack)ctx.getSource()).m_81372_(), (BlockPos)pos, capStack, null);
                pos.m_122173_(Direction.NORTH);
            }
            for (String name : customConductorNames) {
                capStack = CRItems.ITEM_CONDUCTOR_CAP.get(DyeColor.values()[i++ % DyeColor.values().length]).asStack();
                ConductorDemoCommand.spawnConductor((Level)((CommandSourceStack)ctx.getSource()).m_81372_(), (BlockPos)pos, capStack, name);
                pos.m_122173_(Direction.NORTH);
            }
            ((CommandSourceStack)ctx.getSource()).m_288197_(() -> Components.literal((String)"Spawned custom conductors"), true);
            return 1;
        }));
    }

    private static void spawnConductor(Level level, BlockPos pos, ItemStack headStack, @Nullable String name) {
        ConductorEntity conductor = ConductorEntity.spawn(level, pos, headStack);
        if (conductor != null && name != null) {
            conductor.m_6593_((Component)Components.literal((String)name));
            conductor.m_20340_(true);
        }
    }
}

