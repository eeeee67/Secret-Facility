/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.Font
 *  net.minecraft.client.player.LocalPlayer
 *  net.minecraft.world.level.Level
 */
package com.mrh0.createaddition.util;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.level.Level;

public class ClientMinecraftWrapper {
    public static Level getClientLevel() {
        return Minecraft.m_91087_().f_91073_;
    }

    public static Font getFont() {
        return Minecraft.m_91087_().f_91062_;
    }

    public static LocalPlayer getPlayer() {
        return Minecraft.m_91087_().f_91074_;
    }
}

