/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.ChatFormatting
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.GuiGraphics
 *  net.minecraft.network.chat.Component
 */
package com.lowdragmc.shimmer.client.light;

import com.lowdragmc.shimmer.client.Drawer;
import com.lowdragmc.shimmer.client.shader.RenderUtils;
import com.lowdragmc.shimmer.platform.Services;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;

public class LightCounter {
    private static int playerHeldItemLightCount;
    private static int itemEntityLightCount;
    private static int freeNoUVLightCount;
    private static int freeUVLightCount;
    private static int blockLightCount;

    public static int getPlayerHeldItemLightCount() {
        return playerHeldItemLightCount;
    }

    public static void setPlayerHeldItemLightCount(int playerHeldItemLightCount) {
        LightCounter.playerHeldItemLightCount = playerHeldItemLightCount;
    }

    public static int getItemEntityLightCount() {
        return itemEntityLightCount;
    }

    public static void setItemEntityLightCount(int itemEntityLightCount) {
        LightCounter.itemEntityLightCount = itemEntityLightCount;
    }

    public static int getFreeNoUVLightCount() {
        return freeNoUVLightCount;
    }

    public static void setFreeNoUVLightCount(int freeNoUVLightCount) {
        LightCounter.freeNoUVLightCount = freeNoUVLightCount;
    }

    public static int getTotalUVLightCount() {
        return freeUVLightCount + (LightCounter.isChunkLightUseUv() ? blockLightCount : 0);
    }

    public static int getFreeUVLightCount() {
        return freeUVLightCount;
    }

    public static void setFreeUVLightCount(int freeUVLightCount) {
        LightCounter.freeUVLightCount = freeUVLightCount;
    }

    public static int getTotalNoUVLightCount() {
        return playerHeldItemLightCount + itemEntityLightCount + freeNoUVLightCount + (LightCounter.isChunkLightUseUv() ? 0 : blockLightCount);
    }

    public static int getBlockLightCount() {
        return blockLightCount;
    }

    public static void setBlockLightCount(int blockLightCount) {
        LightCounter.blockLightCount = blockLightCount;
    }

    public static int getTotalLightCount() {
        return LightCounter.getTotalNoUVLightCount() + LightCounter.getTotalUVLightCount();
    }

    public static void resetNoUvLightCount() {
        playerHeldItemLightCount = 0;
        itemEntityLightCount = 0;
        freeNoUVLightCount = 0;
        if (LightCounter.isChunkLightUseUv()) {
            blockLightCount = 0;
        }
    }

    public static boolean isChunkLightUseUv() {
        return Services.PLATFORM.useLightMap();
    }

    public static class Render {
        public static boolean enable = Services.PLATFORM.isDevelopmentEnvironment();

        public static void update(GuiGraphics guiGraphics) {
            if (!enable) {
                return;
            }
            RenderUtils.warpGLDebugLabel("shimmer_light_counter", () -> {
                int playerHeldItemLightCount = LightCounter.getPlayerHeldItemLightCount();
                int itemEntityLightCount = LightCounter.getItemEntityLightCount();
                int freeNoUVLightCount = LightCounter.getFreeNoUVLightCount();
                int freeUVLightCount = LightCounter.getFreeUVLightCount();
                int blockLightCount = LightCounter.getBlockLightCount();
                int totalNoUvLightCount = LightCounter.getTotalNoUVLightCount();
                int totalUvLightCount = LightCounter.getTotalUVLightCount();
                int totalLightCount = LightCounter.getTotalLightCount();
                Drawer drawer = new Drawer(guiGraphics);
                drawer.anchor(50, 50).resetPos().defaultFont().enableShadow();
                double percent = (double)totalLightCount * 100.0 / 2048.0;
                ChatFormatting color = percent < 10.0 ? ChatFormatting.BLUE : (percent < 30.0 ? ChatFormatting.AQUA : (percent < 50.0 ? ChatFormatting.GOLD : ChatFormatting.RED));
                int fps = Minecraft.m_91087_().m_260875_();
                Integer renderDistance = (Integer)Minecraft.m_91087_().f_91066_.m_231984_().m_231551_();
                drawer.appendLine("Fps:" + fps + " RenderDistance:" + renderDistance).appendLine("Total Light Count:" + totalLightCount).append(" Max:2048 Percent:").append((Component)Component.m_237113_((String)String.format("%.2f%%", percent)).m_130940_(color)).newLine().newLine().appendLine("NO UV light:" + totalNoUvLightCount).appendLine("PlayerHeldItemLight:" + playerHeldItemLightCount).appendLine("ItemEntityLightCount:" + itemEntityLightCount).appendLine("FreeNoUVLightCount:" + freeNoUVLightCount).newLine().newLine().append("UV light: " + totalUvLightCount).appendLine("FreeUVLightCount" + freeUVLightCount).newLine().newLine().append("Chunk Light Count:" + blockLightCount).append(" ").append("use uv:").append(Boolean.toString(LightCounter.isChunkLightUseUv()));
                if (percent > 30.0) {
                    drawer.newLine().append((Component)Component.m_237113_((String)"too many colored light will cause performance issue").m_130940_(color));
                    if (fps < 30) {
                        drawer.appendLine((Component)Component.m_237113_((String)"consider modify configuration not set colored light for common block or reduce view distance").m_130940_(color));
                    }
                }
                drawer.flush();
            });
        }
    }
}

