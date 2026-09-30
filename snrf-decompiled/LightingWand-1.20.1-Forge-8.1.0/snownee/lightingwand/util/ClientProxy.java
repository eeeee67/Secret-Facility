/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.player.LocalPlayer
 *  net.minecraft.client.renderer.item.ItemProperties
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.item.Item
 *  net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext
 */
package snownee.lightingwand.util;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import snownee.lightingwand.CoreModule;
import snownee.lightingwand.WandItem;
import snownee.lightingwand.client.EmptyEntityRenderer;
import snownee.lightingwand.compat.ShimmerCompat;
import snownee.lightingwand.util.CommonProxy;

public class ClientProxy {
    public static boolean hasItem() {
        LocalPlayer player = Minecraft.m_91087_().f_91074_;
        if (player == null) {
            return false;
        }
        return player.m_21055_((Item)CoreModule.WAND.get());
    }

    public static void init() {
        FMLJavaModLoadingContext.get().getModEventBus().addListener(event -> event.registerEntityRenderer((EntityType)CoreModule.PROJECTILE.getOrCreate(), EmptyEntityRenderer::new));
    }

    public static void postRegister() {
        ItemProperties.register((Item)((Item)CoreModule.WAND.get()), (ResourceLocation)new ResourceLocation("broken"), (stack, worldIn, entityIn, seed) -> (float)(!WandItem.isUsable(stack) ? 1 : 0));
        if (CommonProxy.shimmerCompat) {
            ShimmerCompat.init();
        }
    }
}

