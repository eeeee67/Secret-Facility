/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.commands.SharedSuggestionProvider
 *  net.minecraft.network.chat.Component
 *  net.minecraftforge.client.ClientCommandSourceStack
 */
package com.railwayteam.railways.multiloader.forge;

import com.railwayteam.railways.Railways;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.network.chat.Component;
import net.minecraftforge.client.ClientCommandSourceStack;

public class ClientCommandsImpl {
    public static void sendSuccess(SharedSuggestionProvider provider, Component text) {
        if (provider instanceof ClientCommandSourceStack) {
            ClientCommandSourceStack forge = (ClientCommandSourceStack)provider;
            forge.m_288197_(() -> text, true);
        } else {
            Railways.LOGGER.error("Invalid command source: " + provider);
        }
    }

    public static void sendFailure(SharedSuggestionProvider provider, Component text) {
        if (provider instanceof ClientCommandSourceStack) {
            ClientCommandSourceStack forge = (ClientCommandSourceStack)provider;
            forge.m_81352_(text);
        } else {
            Railways.LOGGER.error("Invalid command source: " + provider);
        }
    }
}

