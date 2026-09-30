/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.CommandDispatcher
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  net.minecraft.commands.CommandSourceStack
 *  net.minecraft.commands.Commands
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package de.markusbordihn.easynpc.commands.manager;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import de.markusbordihn.easynpc.server.commands.ConfigureCommand;
import de.markusbordihn.easynpc.server.commands.DebugCommand;
import de.markusbordihn.easynpc.server.commands.DeleteCommand;
import de.markusbordihn.easynpc.server.commands.DialogCommand;
import de.markusbordihn.easynpc.server.commands.NavigationCommand;
import de.markusbordihn.easynpc.server.commands.OwnerCommand;
import de.markusbordihn.easynpc.server.commands.PresetCommand;
import de.markusbordihn.easynpc.server.commands.RenderCommand;
import de.markusbordihn.easynpc.server.commands.SkinCommand;
import de.markusbordihn.easynpc.server.commands.SoundCommand;
import de.markusbordihn.easynpc.server.commands.TradingCommand;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class CommandManager {
    protected static final Logger log = LogManager.getLogger((String)"Easy NPC");

    private CommandManager() {
    }

    public static void registerCommands(CommandDispatcher<CommandSourceStack> commandDispatcher) {
        log.info("{} /{} commands for {} ...", (Object)"\ud83d\udde3 Register Easy NPC", (Object)"easy_npc", (Object)"Easy NPC");
        commandDispatcher.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)Commands.m_82127_((String)"easy_npc").then(ConfigureCommand.register())).then(DebugCommand.register())).then(DeleteCommand.register())).then(DialogCommand.register())).then(NavigationCommand.register())).then(OwnerCommand.register())).then(PresetCommand.register())).then(RenderCommand.register())).then(SkinCommand.register())).then(SoundCommand.register())).then(TradingCommand.register()));
    }
}

