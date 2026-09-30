/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.platform.Window
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 *  net.minecraftforge.event.TickEvent$Phase
 *  net.minecraftforge.event.TickEvent$RenderTickEvent
 *  net.minecraftforge.eventbus.api.SubscribeEvent
 */
package team.creative.creativecore.common.gui.integration;

import com.mojang.blaze3d.platform.Window;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import team.creative.creativecore.common.gui.IScaleableGuiScreen;

public class GuiEventHandler {
    private static int displayWidth;
    private static int displayHeight;
    private static int defaultScale;
    private static boolean changed;
    private static Screen displayScreen;

    public static void queueScreen(Screen displayScreen) {
        GuiEventHandler.displayScreen = displayScreen;
    }

    @OnlyIn(value=Dist.CLIENT)
    @SubscribeEvent
    public static void onTick(TickEvent.RenderTickEvent tick) {
        Minecraft mc = Minecraft.m_91087_();
        if (tick.phase == TickEvent.Phase.START) {
            Screen screen;
            Window window;
            if (displayScreen != null) {
                mc.m_91152_(displayScreen);
                displayScreen = null;
            }
            if ((window = mc.m_91268_()).m_85441_() != displayWidth || window.m_85442_() != displayHeight) {
                displayWidth = window.m_85441_();
                displayHeight = window.m_85442_();
                if (mc.f_91080_ instanceof IScaleableGuiScreen) {
                    mc.f_91066_.m_231928_().m_231514_((Object)defaultScale);
                    window.m_85378_((double)window.m_85385_(((Integer)mc.f_91066_.m_231928_().m_231551_()).intValue(), mc.m_91390_()));
                    if (mc.f_91080_ != null) {
                        mc.f_91080_.m_6574_(mc, window.m_85445_(), window.m_85446_());
                    }
                }
            }
            if ((screen = mc.f_91080_) instanceof IScaleableGuiScreen) {
                IScaleableGuiScreen gui = (IScaleableGuiScreen)screen;
                if (!changed) {
                    defaultScale = (Integer)mc.f_91066_.m_231928_().m_231551_();
                }
                int maxScale = gui.getMaxScale(window.m_85441_(), window.m_85442_());
                int scale = Math.min(defaultScale, maxScale);
                if (defaultScale == 0) {
                    scale = maxScale;
                }
                if (scale != (Integer)mc.f_91066_.m_231928_().m_231551_()) {
                    changed = true;
                    mc.f_91066_.m_231928_().m_231514_((Object)scale);
                    window.m_85378_((double)scale);
                    mc.f_91080_.m_6574_(mc, window.m_85445_(), window.m_85446_());
                }
            } else if (changed) {
                changed = false;
                mc.f_91066_.m_231928_().m_231514_((Object)defaultScale);
                window.m_85378_((double)window.m_85385_(((Integer)mc.f_91066_.m_231928_().m_231551_()).intValue(), mc.m_91390_()));
                if (mc.f_91080_ != null) {
                    mc.f_91080_.m_6574_(mc, window.m_85445_(), window.m_85446_());
                }
            }
        }
    }
}

