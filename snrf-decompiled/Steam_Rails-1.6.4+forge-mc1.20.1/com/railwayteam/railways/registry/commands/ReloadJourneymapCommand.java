/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.builder.ArgumentBuilder
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.simibubi.create.foundation.utility.Components
 *  net.minecraft.commands.SharedSuggestionProvider
 *  net.minecraft.network.chat.Component
 */
package com.railwayteam.railways.registry.commands;

import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.railwayteam.railways.compat.Mods;
import com.railwayteam.railways.compat.journeymap.DummyRailwayMarkerHandler;
import com.railwayteam.railways.multiloader.ClientCommands;
import com.railwayteam.railways.multiloader.Env;
import com.simibubi.create.foundation.utility.Components;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.network.chat.Component;

public class ReloadJourneymapCommand {
    public static ArgumentBuilder<SharedSuggestionProvider, ?> register() {
        return ((LiteralArgumentBuilder)ClientCommands.literal("reload_jmap").requires(cs -> cs.m_6761_(0))).executes(ctx -> {
            SharedSuggestionProvider source = (SharedSuggestionProvider)ctx.getSource();
            if (Mods.JOURNEYMAP.isLoaded) {
                Env.CLIENT.runIfCurrent(() -> () -> DummyRailwayMarkerHandler.getInstance().reloadMarkers());
                ClientCommands.sendSuccess(source, (Component)Components.literal((String)"Reloaded journeymap"));
                return 1;
            }
            ClientCommands.sendFailure(source, (Component)Components.literal((String)"Journeymap not loaded"));
            return 0;
        });
    }
}

