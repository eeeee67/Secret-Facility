/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.ChatFormatting
 *  net.minecraft.commands.CommandSourceStack
 *  net.minecraft.network.chat.Component
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package de.markusbordihn.easynpc.commands;

import de.markusbordihn.easynpc.entity.easynpc.EasyNPC;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.network.chat.Component;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Command {
    public static final int SINGLE_SUCCESS = 1;
    public static final int FAILURE = 0;
    protected static final Logger log = LogManager.getLogger((String)"Easy NPC");

    protected Command() {
    }

    public static int sendFailureMessage(CommandSourceStack context, Component message) {
        context.m_81352_(message);
        return 0;
    }

    public static int sendFailureMessage(CommandSourceStack context, String message) {
        context.m_81352_((Component)Component.m_237113_((String)message));
        return 0;
    }

    public static int sendSuccessMessage(CommandSourceStack context, Component message) {
        context.m_288197_(() -> message, true);
        return 1;
    }

    public static int sendSuccessMessage(CommandSourceStack context, String message) {
        context.m_288197_(() -> Component.m_237113_((String)message), true);
        return 1;
    }

    public static int sendSuccessMessage(CommandSourceStack context, String message, ChatFormatting formatting) {
        context.m_288197_(() -> Component.m_237113_((String)message).m_130940_(formatting), true);
        return 1;
    }

    public static int sendFailureMessageNoData(CommandSourceStack context, EasyNPC<?> easyNPC, String dataName) {
        return Command.sendFailureMessage(context, "No " + dataName + " available for " + easyNPC + " with UUID " + easyNPC.getUUID());
    }

    public static int sendFailureMessageNoNavigationData(CommandSourceStack context, EasyNPC<?> easyNPC) {
        return Command.sendFailureMessageNoData(context, easyNPC, "navigation data");
    }

    public static int sendFailureMessageNoOwnerData(CommandSourceStack context, EasyNPC<?> easyNPC) {
        return Command.sendFailureMessageNoData(context, easyNPC, "owner data");
    }

    public static int sendFailureMessageNoSoundData(CommandSourceStack context, EasyNPC<?> easyNPC) {
        return Command.sendFailureMessageNoData(context, easyNPC, "sound data");
    }

    public static int sendFailureMessageNoTradingData(CommandSourceStack context, EasyNPC<?> easyNPC) {
        return Command.sendFailureMessageNoData(context, easyNPC, "trading data");
    }

    public static int sendFailureMessageNoMerchant(CommandSourceStack context, EasyNPC<?> easyNPC) {
        return Command.sendFailureMessageNoData(context, easyNPC, "merchant");
    }

    public static int sendFailureMessageNoSoundDataSet(CommandSourceStack context, EasyNPC<?> easyNPC) {
        return Command.sendFailureMessageNoData(context, easyNPC, "sound data set");
    }
}

