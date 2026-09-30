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
import com.railwayteam.railways.content.custom_tracks.casing.CasingRenderUtils;
import com.railwayteam.railways.multiloader.ClientCommands;
import com.railwayteam.railways.multiloader.Env;
import com.simibubi.create.foundation.utility.Components;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.network.chat.Component;

public class ClearCasingCacheCommand {
    public static ArgumentBuilder<SharedSuggestionProvider, ?> register() {
        return ((LiteralArgumentBuilder)ClientCommands.literal("clear_casing_cache").requires(cs -> cs.m_6761_(0))).executes(ctx -> {
            Env.CLIENT.runIfCurrent(() -> CasingRenderUtils::clearModelCache);
            ClientCommands.sendSuccess((SharedSuggestionProvider)ctx.getSource(), (Component)Components.literal((String)"cleared casing cache"));
            return 1;
        });
    }
}

