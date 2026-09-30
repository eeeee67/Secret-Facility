/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.arguments.ArgumentType
 *  com.mojang.brigadier.arguments.StringArgumentType
 *  com.mojang.brigadier.builder.ArgumentBuilder
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  com.simibubi.create.Create
 *  com.simibubi.create.content.trains.entity.Train
 *  com.simibubi.create.foundation.utility.Components
 *  net.minecraft.ChatFormatting
 *  net.minecraft.commands.CommandSourceStack
 *  net.minecraft.commands.Commands
 *  net.minecraft.network.chat.ClickEvent
 *  net.minecraft.network.chat.ClickEvent$Action
 *  net.minecraft.network.chat.Component
 *  net.minecraft.network.chat.Style
 */
package com.railwayteam.railways.registry.commands;

import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.simibubi.create.Create;
import com.simibubi.create.content.trains.entity.Train;
import com.simibubi.create.foundation.utility.Components;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;

public class TrainInfoCommand {
    public static ArgumentBuilder<CommandSourceStack, ?> register() {
        return ((LiteralArgumentBuilder)Commands.m_82127_((String)"train_uuid").requires(cs -> cs.m_6761_(2))).then(Commands.m_82129_((String)"name", (ArgumentType)StringArgumentType.string()).executes(ctx -> {
            String trainName = StringArgumentType.getString((CommandContext)ctx, (String)"name");
            long count = Create.RAILWAYS.trains.values().stream().filter(t -> t.name.getString().equals(trainName)).count();
            Train train = Create.RAILWAYS.trains.values().stream().filter(t -> t.name.getString().equals(trainName)).findFirst().orElse(null);
            if (train == null) {
                ((CommandSourceStack)ctx.getSource()).m_81352_((Component)Components.literal((String)("No Train with name " + trainName + " was found")));
                return 0;
            }
            ((CommandSourceStack)ctx.getSource()).m_288197_(() -> Components.literal((String)"Train '").m_7220_(train.name).m_130946_("' has UUID: " + train.id + ", " + count + ", total trains found.").m_7220_((Component)Components.literal((String)" [Copy]").m_130948_(Style.f_131099_.m_131140_(ChatFormatting.GOLD).m_131142_(new ClickEvent(ClickEvent.Action.COPY_TO_CLIPBOARD, train.id.toString())))), true);
            return 1;
        }));
    }
}

