/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.platform.InputConstants
 *  com.mojang.blaze3d.platform.InputConstants$Key
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.client.model.PlayerModel
 *  net.minecraft.client.player.AbstractClientPlayer
 *  net.minecraft.client.renderer.entity.LivingEntityRenderer
 *  net.minecraft.client.renderer.entity.RenderLayerParent
 *  net.minecraft.client.renderer.entity.layers.RenderLayer
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 *  net.minecraftforge.client.event.ClientPlayerNetworkEvent$LoggingIn
 *  net.minecraftforge.client.event.ClientPlayerNetworkEvent$LoggingOut
 *  net.minecraftforge.client.event.EntityRenderersEvent$AddLayers
 *  net.minecraftforge.client.event.InputEvent$Key
 *  net.minecraftforge.eventbus.api.SubscribeEvent
 */
package snownee.kiwi.contributor;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.client.event.ClientPlayerNetworkEvent;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.client.event.InputEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import snownee.kiwi.contributor.Contributors;
import snownee.kiwi.contributor.client.CosmeticLayer;
import snownee.kiwi.contributor.client.gui.CosmeticScreen;

@OnlyIn(value=Dist.CLIENT)
public class ContributorsClient {
    private static int hold;

    @SubscribeEvent
    public static void onClientPlayerLoggedIn(ClientPlayerNetworkEvent.LoggingIn event) {
        Contributors.changeCosmetic();
    }

    @SubscribeEvent
    public static void onClientPlayerLoggedOut(ClientPlayerNetworkEvent.LoggingOut event) {
        Contributors.PLAYER_COSMETICS.clear();
        CosmeticLayer.ALL_LAYERS.forEach(l -> l.getCache().invalidateAll());
    }

    public static void addLayers(EntityRenderersEvent.AddLayers event) {
        for (String name : event.getSkins()) {
            LivingEntityRenderer o = event.getSkin(name);
            CosmeticLayer layer = new CosmeticLayer((RenderLayerParent<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>>)o);
            CosmeticLayer.ALL_LAYERS.add(layer);
            o.m_115326_((RenderLayer)layer);
        }
    }

    @SubscribeEvent
    public static void onKeyInput(InputEvent.Key event) {
        Minecraft mc = Minecraft.m_91087_();
        if (mc.f_91080_ != null || mc.f_91074_ == null || !mc.m_91302_()) {
            return;
        }
        if (event.getModifiers() != 0) {
            return;
        }
        InputConstants.Key input = InputConstants.m_84827_((int)event.getKey(), (int)event.getScanCode());
        if (input.m_84873_() != 75) {
            return;
        }
        if (event.getAction() != 2) {
            hold = 0;
        } else if (++hold == 30) {
            CosmeticScreen screen = new CosmeticScreen();
            mc.m_91152_((Screen)screen);
        }
    }
}

