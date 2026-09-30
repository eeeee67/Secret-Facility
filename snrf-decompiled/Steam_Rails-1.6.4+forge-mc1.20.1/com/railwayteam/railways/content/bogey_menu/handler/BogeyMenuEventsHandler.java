/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.AllBlocks
 *  com.simibubi.create.foundation.gui.ScreenOpener
 *  com.tterrag.registrate.util.entry.BlockEntry
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.client.player.LocalPlayer
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.level.GameType
 */
package com.railwayteam.railways.content.bogey_menu.handler;

import com.railwayteam.railways.content.bogey_menu.BogeyMenuScreen;
import com.railwayteam.railways.registry.CRKeys;
import com.railwayteam.railways.util.EntityUtils;
import com.simibubi.create.AllBlocks;
import com.simibubi.create.foundation.gui.ScreenOpener;
import com.tterrag.registrate.util.entry.BlockEntry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.GameType;

public class BogeyMenuEventsHandler {
    public static int COOLDOWN = 0;

    public static void clientTick() {
        if (COOLDOWN > 0 && !CRKeys.BOGEY_MENU.isPressed()) {
            --COOLDOWN;
        }
    }

    public static void onKeyInput(int key, boolean pressed) {
        Minecraft mc = Minecraft.m_91087_();
        if (mc.f_91072_ == null || mc.f_91072_.m_105295_() == GameType.SPECTATOR) {
            return;
        }
        if (key != CRKeys.BOGEY_MENU.getBoundCode() || !pressed) {
            return;
        }
        if (COOLDOWN > 0) {
            return;
        }
        LocalPlayer player = mc.f_91074_;
        if (player == null) {
            return;
        }
        if (!EntityUtils.isHolding((Player)player, arg_0 -> ((BlockEntry)AllBlocks.RAILWAY_CASING).isIn(arg_0))) {
            return;
        }
        ScreenOpener.open((Screen)new BogeyMenuScreen());
    }
}

