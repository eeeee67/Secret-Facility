/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  com.mojang.brigadier.suggestion.Suggestions
 *  com.mojang.brigadier.suggestion.SuggestionsBuilder
 *  net.minecraft.commands.CommandSourceStack
 *  net.minecraft.commands.SharedSuggestionProvider
 *  net.minecraft.server.level.ServerPlayer
 */
package de.markusbordihn.easynpc.commands.suggestion;

import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import de.markusbordihn.easynpc.entity.LivingEntityManager;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.server.level.ServerPlayer;

public class EasyNPCSuggestions {
    private EasyNPCSuggestions() {
    }

    public static Stream<String> suggestUUID(ServerPlayer serverPlayer) {
        return serverPlayer.m_7500_() ? LivingEntityManager.getUUIDStrings() : LivingEntityManager.getUUIDStringsByOwner(serverPlayer);
    }

    public static Stream<String> suggestUUID(String startWith) {
        return LivingEntityManager.getUUIDStrings().filter(uuid -> uuid.startsWith(startWith));
    }

    public static CompletableFuture<Suggestions> suggestUUID(CommandContext<CommandSourceStack> context, SuggestionsBuilder build) throws CommandSyntaxException {
        ServerPlayer serverPlayer = ((CommandSourceStack)context.getSource()).m_81375_();
        return SharedSuggestionProvider.m_82981_(EasyNPCSuggestions.suggestUUID(serverPlayer), (SuggestionsBuilder)build);
    }
}

