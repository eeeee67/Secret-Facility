/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.world.MenuProvider
 *  net.minecraftforge.network.NetworkHooks
 */
package com.railwayteam.railways.content.conductor.toolbox.forge;

import com.railwayteam.railways.content.conductor.toolbox.MountedToolbox;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.MenuProvider;
import net.minecraftforge.network.NetworkHooks;

public class MountedToolboxImpl {
    public static void openMenu(ServerPlayer player, MountedToolbox toolbox) {
        NetworkHooks.openScreen((ServerPlayer)player, (MenuProvider)toolbox, toolbox::sendToMenu);
    }
}

