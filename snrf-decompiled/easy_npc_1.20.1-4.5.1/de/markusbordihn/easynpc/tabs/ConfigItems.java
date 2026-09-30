/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.item.CreativeModeTab$DisplayItemsGenerator
 *  net.minecraft.world.item.CreativeModeTab$ItemDisplayParameters
 *  net.minecraft.world.item.CreativeModeTab$Output
 *  net.minecraft.world.level.ItemLike
 */
package de.markusbordihn.easynpc.tabs;

import de.markusbordihn.easynpc.item.ModItems;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.level.ItemLike;

public class ConfigItems
implements CreativeModeTab.DisplayItemsGenerator {
    protected ConfigItems() {
    }

    public void m_257865_(CreativeModeTab.ItemDisplayParameters itemDisplayParameters, CreativeModeTab.Output output) {
        output.m_246326_((ItemLike)ModItems.EASY_NPC_WAND.get());
        output.m_246326_((ItemLike)ModItems.MOVE_EASY_NPC.get());
        output.m_246326_((ItemLike)ModItems.EASY_NPC_PRESET_EMPTY_ITEM.get());
        output.m_246326_((ItemLike)ModItems.EASY_NPC_SPAWNER.get());
    }
}

