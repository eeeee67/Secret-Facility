/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  net.minecraft.commands.CommandSourceStack
 *  net.minecraft.commands.Commands
 *  net.minecraft.core.Holder$Reference
 *  net.minecraft.network.chat.Component
 *  net.minecraft.resources.ResourceKey
 *  net.minecraft.world.level.block.Block
 */
package snownee.kiwi.customization.command;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import java.util.Collection;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;
import snownee.kiwi.Kiwi;
import snownee.kiwi.customization.block.family.BlockFamily;
import snownee.kiwi.customization.block.family.BlockFamilyInferrer;
import snownee.kiwi.util.KHolder;

public class PrintFamiliesCommand {
    public static void register(LiteralArgumentBuilder<CommandSourceStack> builder) {
        builder.then(Commands.m_82127_((String)"print_families").executes(ctx -> PrintFamiliesCommand.print((CommandSourceStack)ctx.getSource())));
    }

    private static int print(CommandSourceStack source) {
        Collection<KHolder<BlockFamily>> families = new BlockFamilyInferrer().generate();
        for (KHolder<BlockFamily> family : families) {
            Kiwi.LOGGER.info(family.key().toString() + ":");
            for (Holder.Reference<Block> holder : family.value().blockHolders()) {
                Kiwi.LOGGER.info("  - " + ((ResourceKey)holder.m_203543_().orElseThrow()).m_135782_());
            }
        }
        source.m_288197_(() -> Component.m_237113_((String)"Done."), false);
        return 1;
    }
}

