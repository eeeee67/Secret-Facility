/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.registries.Registries
 *  net.minecraft.network.chat.Component
 *  net.minecraft.resources.ResourceKey
 *  net.minecraft.world.item.CreativeModeTab
 *  net.minecraft.world.item.CreativeModeTab$DisplayItemsGenerator
 *  net.minecraft.world.item.CreativeModeTabs
 *  net.minecraft.world.item.DyeColor
 *  net.minecraftforge.eventbus.api.IEventBus
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber$Bus
 *  net.minecraftforge.registries.DeferredRegister
 *  net.minecraftforge.registries.RegistryObject
 */
package com.railwayteam.railways.registry.forge;

import com.railwayteam.railways.registry.CRBlocks;
import com.railwayteam.railways.registry.CRCreativeModeTabs;
import com.railwayteam.railways.registry.CRItems;
import com.railwayteam.railways.registry.CRPalettes;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.DyeColor;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

@Mod.EventBusSubscriber(bus=Mod.EventBusSubscriber.Bus.MOD)
public class CRCreativeModeTabsImpl {
    private static final DeferredRegister<CreativeModeTab> TAB_REGISTER = DeferredRegister.create((ResourceKey)Registries.f_279569_, (String)"railways");
    public static final RegistryObject<CreativeModeTab> MAIN_TAB = TAB_REGISTER.register("main", () -> CreativeModeTab.builder().m_257941_((Component)Component.m_237115_((String)"itemGroup.railways")).withTabsBefore(new ResourceKey[]{CreativeModeTabs.f_256731_}).m_257737_(() -> CRItems.ITEM_CONDUCTOR_CAP.get(DyeColor.BLUE).asStack()).m_257501_((CreativeModeTab.DisplayItemsGenerator)new CRCreativeModeTabs.RegistrateDisplayItemsGenerator(CRCreativeModeTabs.Tabs.MAIN)).m_257652_());
    public static final RegistryObject<CreativeModeTab> TRACKS_TAB = TAB_REGISTER.register("tracks", () -> CreativeModeTab.builder().m_257941_((Component)Component.m_237115_((String)"itemGroup.railways_tracks")).withTabsBefore(new ResourceKey[]{MAIN_TAB.getKey()}).m_257737_(() -> CRBlocks.DARK_OAK_TRACK.asStack()).m_257501_((CreativeModeTab.DisplayItemsGenerator)new CRCreativeModeTabs.RegistrateDisplayItemsGenerator(CRCreativeModeTabs.Tabs.TRACK)).m_257652_());
    public static final RegistryObject<CreativeModeTab> PALETTES_TAB = TAB_REGISTER.register("palettes", () -> CreativeModeTab.builder().m_257941_((Component)Component.m_237115_((String)"itemGroup.railways_palettes")).withTabsBefore(new ResourceKey[]{TRACKS_TAB.getKey()}).m_257737_(() -> CRPalettes.Styles.BOILER.get(DyeColor.RED).asStack()).m_257501_((CreativeModeTab.DisplayItemsGenerator)new CRCreativeModeTabs.RegistrateDisplayItemsGenerator(CRCreativeModeTabs.Tabs.PALETTES)).m_257652_());

    public static void register(IEventBus modEventBus) {
        TAB_REGISTER.register(modEventBus);
    }

    public static ResourceKey<CreativeModeTab> getBaseTabKey() {
        return MAIN_TAB.getKey();
    }

    public static ResourceKey<CreativeModeTab> getTracksTabKey() {
        return TRACKS_TAB.getKey();
    }

    public static ResourceKey<CreativeModeTab> getPalettesTabKey() {
        return PALETTES_TAB.getKey();
    }
}

