/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.registries.Registries
 *  net.minecraft.network.chat.Component
 *  net.minecraft.resources.ResourceKey
 *  net.minecraft.world.item.CreativeModeTab
 *  net.minecraft.world.item.DyeColor
 *  net.minecraft.world.item.ItemStack
 *  net.minecraftforge.eventbus.api.IEventBus
 *  net.minecraftforge.registries.DeferredRegister
 *  net.minecraftforge.registries.RegistryObject
 */
package com.github.talrey.createdeco.forge;

import com.github.talrey.createdeco.BlockRegistry;
import java.util.function.Supplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class CreativeTabsImpl {
    private static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create((ResourceKey)Registries.f_279569_, (String)"createdeco");
    private static final RegistryObject<CreativeModeTab> PROPS = TABS.register("props_tab", () -> CreativeTabsImpl.group("props_tab", () -> BlockRegistry.GREEN_CAGE_LAMPS.get("Brass").asStack()));
    private static final RegistryObject<CreativeModeTab> BRICKS = TABS.register("bricks_tab", () -> CreativeTabsImpl.group("bricks_tab", () -> BlockRegistry.BRICKS.get(DyeColor.LIGHT_BLUE).get("blue_bricks").asStack()));

    public static void register(IEventBus eventBus) {
        TABS.register(eventBus);
    }

    public static CreativeModeTab props() {
        return (CreativeModeTab)PROPS.get();
    }

    private static CreativeModeTab group(String name, Supplier<ItemStack> item) {
        CreativeModeTab tab = CreativeModeTab.builder().m_257737_(item).m_257941_((Component)Component.m_264568_((String)("itemGroup.createdeco." + name), (String)"Create Deco Props")).m_257652_();
        return tab;
    }
}

