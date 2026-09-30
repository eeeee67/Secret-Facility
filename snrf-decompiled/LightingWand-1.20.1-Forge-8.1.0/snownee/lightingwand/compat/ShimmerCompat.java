/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.lowdragmc.shimmer.client.light.ColorPointLight
 *  com.lowdragmc.shimmer.client.light.ColorPointLight$Template
 *  com.lowdragmc.shimmer.client.light.LightManager
 *  com.lowdragmc.shimmer.event.ShimmerReloadEvent$ReloadType
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.block.state.properties.Property
 *  net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext
 *  org.joml.Vector3f
 */
package snownee.lightingwand.compat;

import com.lowdragmc.shimmer.client.light.ColorPointLight;
import com.lowdragmc.shimmer.client.light.LightManager;
import com.lowdragmc.shimmer.event.ShimmerReloadEvent;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.joml.Vector3f;
import snownee.lightingwand.ColoredLightBlockEntity;
import snownee.lightingwand.CommonConfig;
import snownee.lightingwand.CoreModule;
import snownee.lightingwand.LightBlock;
import snownee.lightingwand.LightEntity;
import snownee.lightingwand.WandItem;

public interface ShimmerCompat {
    public static void init() {
        FMLJavaModLoadingContext.get().getModEventBus().addListener(event -> {
            if (event.event.getReloadType() == ShimmerReloadEvent.ReloadType.COLORED_LIGHT) {
                LightManager.INSTANCE.registerItemLight((Item)CoreModule.WAND.get(), stack -> {
                    float range = (float)WandItem.getLightValue(stack) / 2.0f;
                    if (stack.m_41768_()) {
                        range *= 1.0f - 0.9f * (float)stack.m_41773_() / (float)stack.m_41776_();
                    }
                    return new ColorPointLight.Template(range, ((WandItem)((Object)((Object)((Object)CoreModule.WAND.get())))).m_41121_((ItemStack)stack));
                });
            }
        });
    }

    public static void addLight(LightEntity lightEntity) {
        lightEntity.shimmerLight = LightManager.INSTANCE.addLight(lightEntity.m_20182_().m_252839_(), 0, 1.0f);
    }

    public static void removeLight(LightEntity lightEntity) {
        ((ColorPointLight)lightEntity.shimmerLight).remove();
        lightEntity.shimmerLight = null;
    }

    public static void updateLight(LightEntity lightEntity) {
        ColorPointLight light = (ColorPointLight)lightEntity.shimmerLight;
        light.x = (float)lightEntity.m_20182_().f_82479_;
        light.y = (float)lightEntity.m_20182_().f_82480_;
        light.z = (float)lightEntity.m_20182_().f_82481_;
        int color = lightEntity.getColor();
        if (color == 0) {
            color = CommonConfig.defaultLightColor;
        }
        light.setColor(color);
        light.radius = (float)lightEntity.getLightValue() / 2.0f;
        light.update();
    }

    public static void addLight(ColoredLightBlockEntity lightEntity) {
        int color = lightEntity.getColor();
        if (color == 0) {
            color = CommonConfig.defaultLightColor;
        }
        if (lightEntity.shimmerLight == null) {
            BlockPos pos = lightEntity.m_58899_();
            lightEntity.shimmerLight = LightManager.INSTANCE.addLight(new Vector3f((float)pos.m_123341_() + 0.5f, (float)pos.m_123342_() + 0.5f, (float)pos.m_123343_() + 0.5f), color, (float)((Integer)lightEntity.m_58900_().m_61143_((Property)LightBlock.LIGHT)).intValue() / 2.0f);
        } else {
            ColorPointLight light = (ColorPointLight)lightEntity.shimmerLight;
            light.setColor(color);
            light.radius = (float)((Integer)lightEntity.m_58900_().m_61143_((Property)LightBlock.LIGHT)).intValue() / 2.0f;
            light.update();
        }
    }

    public static void removeLight(ColoredLightBlockEntity lightEntity) {
        ((ColorPointLight)lightEntity.shimmerLight).remove();
        lightEntity.shimmerLight = null;
    }
}

