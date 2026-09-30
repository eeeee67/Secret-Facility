/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.arguments.ArgumentType
 *  com.mojang.brigadier.arguments.BoolArgumentType
 *  com.mojang.brigadier.builder.ArgumentBuilder
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  net.minecraft.ChatFormatting
 *  net.minecraft.commands.CommandSourceStack
 *  net.minecraft.commands.Commands
 */
package de.markusbordihn.easynpc.server.commands;

import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import de.markusbordihn.easynpc.commands.Command;
import de.markusbordihn.easynpc.debug.DebugManager;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;

public class DebugCommand
extends Command {
    private DebugCommand() {
    }

    public static ArgumentBuilder<CommandSourceStack, ?> register() {
        return ((LiteralArgumentBuilder)Commands.m_82127_((String)"debug").requires(cs -> cs.m_6761_(2))).then(Commands.m_82129_((String)"enable", (ArgumentType)BoolArgumentType.bool()).executes(context -> DebugCommand.setDebug((CommandSourceStack)context.getSource(), BoolArgumentType.getBool((CommandContext)context, (String)"enable"))));
    }

    public static int setDebug(CommandSourceStack context, boolean enable) {
        if (enable) {
            DebugCommand.sendSuccessMessage(context, "\u25ba Enable debug for Easy NPC, please check debug.log for the full output.", ChatFormatting.GREEN);
            DebugCommand.sendSuccessMessage(context, "> Use '/easy_npc debug false' to disable the debug!", ChatFormatting.WHITE);
        } else {
            DebugCommand.sendSuccessMessage(context, "\u25a0 Disable debug for Easy NPC!", ChatFormatting.RED);
            DebugCommand.sendSuccessMessage(context, "> Please check the latest.log and/or debug.log for the full output.", ChatFormatting.WHITE);
        }
        DebugManager.enableDebugLevel(enable);
        return 1;
    }
}

