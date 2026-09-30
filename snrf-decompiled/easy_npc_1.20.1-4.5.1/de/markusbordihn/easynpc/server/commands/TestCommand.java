/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.arguments.ArgumentType
 *  com.mojang.brigadier.builder.ArgumentBuilder
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  net.minecraft.commands.CommandSourceStack
 *  net.minecraft.commands.Commands
 *  net.minecraft.commands.arguments.UuidArgument
 *  net.minecraft.network.chat.Component
 *  net.minecraft.server.level.ServerPlayer
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package de.markusbordihn.easynpc.server.commands;

import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import de.markusbordihn.easynpc.commands.suggestion.EasyNPCSuggestions;
import de.markusbordihn.easynpc.menu.MenuHandlerInterface;
import de.markusbordihn.easynpc.menu.MenuManager;
import java.util.UUID;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.UuidArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class TestCommand {
    private static final Logger log = LogManager.getLogger((String)"Easy NPC");

    private TestCommand() {
    }

    public static ArgumentBuilder<CommandSourceStack, ?> register() {
        return ((LiteralArgumentBuilder)Commands.m_82127_((String)"test").requires(commandSource -> commandSource.m_6761_(3))).then(Commands.m_82127_((String)"screen").then(Commands.m_82129_((String)"uuid", (ArgumentType)UuidArgument.m_113850_()).suggests(EasyNPCSuggestions::suggestUUID).executes(commandContext -> TestCommand.testScreen((CommandSourceStack)commandContext.getSource(), UuidArgument.m_113853_((CommandContext)commandContext, (String)"uuid")))));
    }

    public static int testScreen(CommandSourceStack context, UUID npcUUID) throws CommandSyntaxException {
        context.m_288197_(() -> Component.m_237113_((String)"Test screen command executed!"), true);
        ServerPlayer serverPlayer = context.m_81375_();
        MenuHandlerInterface menuHandler = MenuManager.getMenuHandler();
        menuHandler.openTestMenu(serverPlayer, npcUUID);
        return 1;
    }
}

