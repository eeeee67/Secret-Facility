/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.CommandDispatcher
 */
package team.creative.creativecore.client;

import com.mojang.brigadier.CommandDispatcher;

public interface ClientLoader {
    public void onInitializeClient();

    default public <T> void registerClientCommands(CommandDispatcher<T> dispatcher) {
    }
}

