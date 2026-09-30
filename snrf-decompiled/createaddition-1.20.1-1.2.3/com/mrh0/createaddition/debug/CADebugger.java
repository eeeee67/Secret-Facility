/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.multiplayer.ClientLevel
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.block.entity.BlockEntity
 *  net.minecraft.world.phys.BlockHitResult
 *  net.minecraft.world.phys.HitResult
 */
package com.mrh0.createaddition.debug;

import com.mrh0.createaddition.debug.IDebugDrawer;
import java.text.MessageFormat;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;

public class CADebugger {
    public static void tick() {
        if (!Minecraft.m_91087_().f_91066_.f_92063_) {
            return;
        }
        IDebugDrawer drawer = CADebugger.getSelected();
        if (drawer == null) {
            return;
        }
        drawer.drawDebug();
    }

    public static IDebugDrawer getSelected() {
        HitResult result = Minecraft.m_91087_().f_91077_;
        ClientLevel world = Minecraft.m_91087_().f_91073_;
        if (result == null || world == null) {
            return null;
        }
        if (!(result instanceof BlockHitResult)) {
            return null;
        }
        BlockHitResult res = (BlockHitResult)result;
        BlockEntity entity = world.m_7702_(res.m_82425_());
        if (entity instanceof IDebugDrawer) {
            IDebugDrawer drawer = (IDebugDrawer)entity;
            return drawer;
        }
        return null;
    }

    public static void print(Level level, Object message, Object ... args) {
        String side;
        String string = level == null ? "???" : (side = level.f_46443_ ? "CLIENT" : "SERVER");
        if (message == null) {
            message = "null";
        }
        CADebugger.print("[" + side + "] " + message, args);
    }

    public static void printServer(Level level, Object message, Object ... args) {
        String side;
        if (level != null && level.f_46443_) {
            return;
        }
        String string = side = level == null ? "?SERVER?" : "SERVER";
        if (message == null) {
            message = "null";
        }
        CADebugger.print("[" + side + "] " + message, args);
    }

    public static void printClient(Level level, Object message, Object ... args) {
        String side;
        if (level != null && !level.f_46443_) {
            return;
        }
        String string = side = level == null ? "?CLIENT?" : "CLIENT";
        if (message == null) {
            message = "null";
        }
        CADebugger.print("[" + side + "] " + message, args);
    }

    private static void print(String message, Object ... args) {
        int i = 0;
        while (message.contains("{}")) {
            message = message.replaceFirst("\\{}", "{" + i++ + "}");
        }
        System.out.println(MessageFormat.format(message, args));
    }
}

