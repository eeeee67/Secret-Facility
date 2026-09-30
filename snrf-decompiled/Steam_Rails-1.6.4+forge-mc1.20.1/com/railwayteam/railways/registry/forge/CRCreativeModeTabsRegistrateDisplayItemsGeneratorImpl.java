/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.foundation.data.CreateRegistrate
 *  com.tterrag.registrate.util.entry.RegistryEntry
 *  net.minecraft.resources.ResourceKey
 *  net.minecraft.world.item.CreativeModeTab
 *  net.minecraftforge.registries.RegistryObject
 */
package com.railwayteam.railways.registry.forge;

import com.railwayteam.railways.registry.CRCreativeModeTabs;
import com.railwayteam.railways.registry.forge.CRCreativeModeTabsImpl;
import com.simibubi.create.foundation.data.CreateRegistrate;
import com.tterrag.registrate.util.entry.RegistryEntry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraftforge.registries.RegistryObject;

public class CRCreativeModeTabsRegistrateDisplayItemsGeneratorImpl {
    public static boolean isInCreativeTab(RegistryEntry<?> entry, ResourceKey<CreativeModeTab> tab) {
        RegistryObject<CreativeModeTab> tabObject = tab == CRCreativeModeTabs.getBaseTabKey() ? CRCreativeModeTabsImpl.MAIN_TAB : (tab == CRCreativeModeTabs.getTracksTabKey() ? CRCreativeModeTabsImpl.TRACKS_TAB : (tab == CRCreativeModeTabs.getPalettesTabKey() ? CRCreativeModeTabsImpl.PALETTES_TAB : CRCreativeModeTabsImpl.MAIN_TAB));
        return CreateRegistrate.isInCreativeTab(entry, tabObject);
    }
}

