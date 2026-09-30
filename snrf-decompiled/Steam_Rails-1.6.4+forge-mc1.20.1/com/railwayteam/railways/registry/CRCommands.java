/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.CommandDispatcher
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.tree.CommandNode
 *  com.mojang.brigadier.tree.LiteralCommandNode
 *  com.simibubi.create.infrastructure.command.AllCommands
 *  net.minecraft.commands.CommandSourceStack
 *  net.minecraft.commands.Commands
 */
package com.railwayteam.railways.registry;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.tree.CommandNode;
import com.mojang.brigadier.tree.LiteralCommandNode;
import com.railwayteam.railways.registry.commands.ConductorDemoCommand;
import com.railwayteam.railways.registry.commands.PalettesDemoCommand;
import com.railwayteam.railways.registry.commands.ReloadCasingCollisionCommand;
import com.railwayteam.railways.registry.commands.ReloadCreativeTabsCommand;
import com.railwayteam.railways.registry.commands.SplitTrainCommand;
import com.railwayteam.railways.registry.commands.TrackDemoCommand;
import com.railwayteam.railways.registry.commands.TrainInfoCommand;
import com.railwayteam.railways.util.Utils;
import com.simibubi.create.infrastructure.command.AllCommands;
import java.util.Collections;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;

public class CRCommands {
    public static void register(CommandDispatcher<CommandSourceStack> dispatcher, boolean dedicated) {
        LiteralArgumentBuilder railwaysCommand = (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)Commands.m_82127_((String)"railways").requires(cs -> cs.m_6761_(0))).then(SplitTrainCommand.register())).then(TrainInfoCommand.register());
        if (Utils.isDevEnv()) {
            railwaysCommand = (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)railwaysCommand.then(TrackDemoCommand.register())).then(ConductorDemoCommand.register())).then(ReloadCasingCollisionCommand.register())).then(ReloadCreativeTabsCommand.register())).then(PalettesDemoCommand.register());
        }
        LiteralCommandNode railwaysRoot = dispatcher.register(railwaysCommand);
        CommandNode snr = dispatcher.findNode(Collections.singleton("snr"));
        if (snr != null) {
            return;
        }
        dispatcher.getRoot().addChild((CommandNode)AllCommands.buildRedirect((String)"snr", (LiteralCommandNode)railwaysRoot));
    }
}

