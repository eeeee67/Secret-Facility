/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.Container
 *  net.minecraft.world.inventory.Slot
 *  net.minecraft.world.item.ItemStack
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package de.markusbordihn.easynpc.menu.configuration.trading;

import de.markusbordihn.easynpc.menu.configuration.trading.TradingConfigurationMenu;
import net.minecraft.world.Container;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ItemResultSlot
extends Slot {
    protected static final Logger log = LogManager.getLogger((String)"Easy NPC");
    final TradingConfigurationMenu menu;

    ItemResultSlot(TradingConfigurationMenu menu, Container container, int index, int x, int y) {
        super(container, index, x, y);
        this.menu = menu;
    }

    public void m_5852_(ItemStack itemStack) {
        super.m_5852_(itemStack);
        this.menu.setTradingChanged();
    }
}

