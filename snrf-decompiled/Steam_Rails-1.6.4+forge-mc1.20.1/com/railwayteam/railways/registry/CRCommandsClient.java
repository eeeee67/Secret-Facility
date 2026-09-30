/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.CommandDispatcher
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.tree.CommandNode
 *  com.mojang.brigadier.tree.LiteralCommandNode
 *  net.minecraft.commands.SharedSuggestionProvider
 */
package com.railwayteam.railways.registry;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.tree.CommandNode;
import com.mojang.brigadier.tree.LiteralCommandNode;
import com.railwayteam.railways.multiloader.ClientCommands;
import com.railwayteam.railways.registry.commands.ClearCapCacheCommand;
import com.railwayteam.railways.registry.commands.ClearCasingCacheCommand;
import com.railwayteam.railways.registry.commands.ReloadDevCapesCommand;
import com.railwayteam.railways.registry.commands.ReloadJourneymapCommand;
import java.util.Collections;
import net.minecraft.commands.SharedSuggestionProvider;

public class CRCommandsClient {
    public static void register(CommandDispatcher<SharedSuggestionProvider> dispatcher) {
        LiteralCommandNode railwaysRoot = dispatcher.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)ClientCommands.literal("railways_client").requires(cs -> cs.m_6761_(0))).then(ClearCasingCacheCommand.register())).then(ClearCapCacheCommand.register())).then(ReloadJourneymapCommand.register())).then(ReloadDevCapesCommand.register()));
        CommandNode snrc = dispatcher.findNode(Collections.singleton("snrc"));
        if (snrc != null) {
            return;
        }
        dispatcher.getRoot().addChild(CRCommandsClient.buildRedirect("snrc", railwaysRoot));
    }

    public static <T> LiteralCommandNode<T> buildRedirect(String alias, LiteralCommandNode<T> destination) {
        LiteralArgumentBuilder builder = (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)LiteralArgumentBuilder.literal((String)alias).requires(destination.getRequirement())).forward(destination.getRedirect(), destination.getRedirectModifier(), destination.isFork())).executes(destination.getCommand());
        for (CommandNode child : destination.getChildren()) {
            builder.then(child);
        }
        return builder.build();
    }
}

