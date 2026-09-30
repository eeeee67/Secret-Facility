/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.Container
 *  net.minecraft.world.inventory.Slot
 *  net.minecraft.world.item.ItemStack
 */
package de.markusbordihn.easynpc.menu.slots;

import de.markusbordihn.easynpc.item.configuration.EasyNPCPresetItem;
import net.minecraft.world.Container;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public class PresetSlot
extends Slot {
    public PresetSlot(Container container, int index, int x, int y) {
        super(container, index, x, y);
    }

    public boolean m_5857_(ItemStack itemStack) {
        return !itemStack.m_41619_() && EasyNPCPresetItem.hasPreset(itemStack);
    }
}

