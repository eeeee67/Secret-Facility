/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.CommandDispatcher
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  net.minecraft.ChatFormatting
 *  net.minecraft.commands.CommandSourceStack
 *  net.minecraft.commands.Commands
 *  net.minecraft.network.chat.ClickEvent
 *  net.minecraft.network.chat.ClickEvent$Action
 *  net.minecraft.network.chat.Component
 *  net.minecraft.network.chat.HoverEvent
 *  net.minecraft.network.chat.HoverEvent$Action
 *  net.minecraft.network.chat.MutableComponent
 *  net.minecraft.server.level.ServerPlayer
 */
package com.mrh0.createaddition.commands;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.HoverEvent;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.server.level.ServerPlayer;

public class CCApiCommand {
    public static void register(CommandDispatcher<CommandSourceStack> dispather) {
        dispather.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)Commands.m_82127_((String)"cca_api").requires(source -> source.m_6761_(0))).executes(context -> {
            ServerPlayer p = ((CommandSourceStack)context.getSource()).m_81375_();
            String link = "https://github.com/mrh0/createaddition/blob/main/COMPUTERCRAFT.md";
            MutableComponent text = Component.m_237115_((String)"createaddition.command.cca_api.link");
            text.m_130938_(style -> style.m_131152_(new ChatFormatting[]{ChatFormatting.AQUA, ChatFormatting.UNDERLINE}).m_131144_(new HoverEvent(HoverEvent.Action.f_130831_, (Object)Component.m_237113_((String)link))).m_131142_(new ClickEvent(ClickEvent.Action.OPEN_URL, link)));
            p.m_213846_((Component)text);
            return 1;
        }));
    }
}

