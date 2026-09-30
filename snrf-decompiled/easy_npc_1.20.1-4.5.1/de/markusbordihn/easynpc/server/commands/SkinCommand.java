/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.arguments.ArgumentType
 *  com.mojang.brigadier.arguments.StringArgumentType
 *  com.mojang.brigadier.builder.ArgumentBuilder
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  net.minecraft.commands.CommandSourceStack
 *  net.minecraft.commands.Commands
 */
package de.markusbordihn.easynpc.server.commands;

import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import de.markusbordihn.easynpc.commands.Command;
import de.markusbordihn.easynpc.commands.arguments.EasyNPCArgument;
import de.markusbordihn.easynpc.entity.easynpc.EasyNPC;
import de.markusbordihn.easynpc.handler.SkinHandler;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;

public class SkinCommand
extends Command {
    private SkinCommand() {
    }

    public static ArgumentBuilder<CommandSourceStack, ?> register() {
        return ((LiteralArgumentBuilder)Commands.m_82127_((String)"skin").requires(cs -> cs.m_6761_(0))).then(Commands.m_82127_((String)"set").then(((LiteralArgumentBuilder)Commands.m_82127_((String)"variant").requires(commandSourceStack -> commandSourceStack.m_6761_(0))).then(Commands.m_82129_((String)"target", (ArgumentType)new EasyNPCArgument()).then(Commands.m_82129_((String)"variant", (ArgumentType)StringArgumentType.string()).executes(context -> SkinCommand.setDefaultSkinVariant((CommandSourceStack)context.getSource(), EasyNPCArgument.getEntityWithAccess((CommandContext<CommandSourceStack>)context, "target"), StringArgumentType.getString((CommandContext)context, (String)"variant")))))));
    }

    private static int setDefaultSkinVariant(CommandSourceStack context, EasyNPC<?> easyNPC, String variant) {
        if (easyNPC == null || variant == null || variant.isEmpty()) {
            return 0;
        }
        if (!SkinHandler.setDefaultSkin(easyNPC, variant)) {
            return SkinCommand.sendFailureMessage(context, "Failed to set skin variant " + variant + " for EasyNPC " + easyNPC);
        }
        return SkinCommand.sendSuccessMessage(context, "Successfully set skin variant " + variant + " for EasyNPC " + easyNPC);
    }
}

