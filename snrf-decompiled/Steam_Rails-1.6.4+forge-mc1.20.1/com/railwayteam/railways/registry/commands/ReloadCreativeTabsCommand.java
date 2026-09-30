/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.builder.ArgumentBuilder
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.simibubi.create.foundation.utility.Components
 *  net.minecraft.commands.CommandSourceStack
 *  net.minecraft.commands.Commands
 */
package com.railwayteam.railways.registry.commands;

import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.railwayteam.railways.mixin.AccessorCreativeModeTabs;
import com.simibubi.create.foundation.utility.Components;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;

public class ReloadCreativeTabsCommand {
    public static ArgumentBuilder<CommandSourceStack, ?> register() {
        return ((LiteralArgumentBuilder)Commands.m_82127_((String)"reload_creative_tabs").requires(cs -> cs.m_6761_(2))).executes(ctx -> {
            AccessorCreativeModeTabs.setCACHED_PARAMETERS(null);
            ((CommandSourceStack)ctx.getSource()).m_288197_(() -> Components.literal((String)"Reloaded Creative Tabs"), true);
            return 1;
        });
    }
}

