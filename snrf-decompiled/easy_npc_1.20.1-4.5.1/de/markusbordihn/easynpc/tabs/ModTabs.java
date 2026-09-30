/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.registries.Registries
 *  net.minecraft.network.chat.Component
 *  net.minecraft.resources.ResourceKey
 *  net.minecraft.world.item.CreativeModeTab
 *  net.minecraft.world.item.CreativeModeTab$DisplayItemsGenerator
 *  net.minecraft.world.item.Item
 *  net.minecraftforge.registries.DeferredRegister
 *  net.minecraftforge.registries.RegistryObject
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package de.markusbordihn.easynpc.tabs;

import de.markusbordihn.easynpc.item.ModItems;
import de.markusbordihn.easynpc.tabs.ConfigItems;
import de.markusbordihn.easynpc.tabs.SpawnEggs;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ModTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_TABS = DeferredRegister.create((ResourceKey)Registries.f_279569_, (String)"easy_npc");
    public static final RegistryObject<CreativeModeTab> TAB_CONFIG_ITEMS = CREATIVE_TABS.register("config_items", () -> CreativeModeTab.builder().m_257737_(() -> ((Item)ModItems.EASY_NPC_WAND.get()).m_7968_()).m_257501_((CreativeModeTab.DisplayItemsGenerator)new ConfigItems()).m_257941_((Component)Component.m_237115_((String)"itemGroup.easy_npc.config_items")).m_257652_());
    public static final RegistryObject<CreativeModeTab> TAB_SPAWN_EGGS = CREATIVE_TABS.register("spawn_eggs", () -> CreativeModeTab.builder().m_257737_(() -> ((Item)ModItems.FAIRY_NPC_SPAWN_EGG.get()).m_7968_()).m_257501_((CreativeModeTab.DisplayItemsGenerator)new SpawnEggs()).m_257941_((Component)Component.m_237115_((String)"itemGroup.easy_npc.spawn_eggs")).m_257652_());
    protected static final Logger log = LogManager.getLogger((String)"Easy NPC");

    protected ModTabs() {
    }
}

