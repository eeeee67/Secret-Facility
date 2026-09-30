/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.player.Inventory
 *  net.minecraft.world.inventory.MenuType
 */
package de.markusbordihn.easynpc.menu.configuration.trading;

import de.markusbordihn.easynpc.menu.configuration.ConfigurationMenu;
import java.util.UUID;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.MenuType;

public class TradingConfigurationMenu
extends ConfigurationMenu {
    public TradingConfigurationMenu(MenuType<?> menuType, int windowId, Inventory playerInventory, UUID uuid, int pageIndex) {
        super(menuType, windowId, playerInventory, uuid, pageIndex);
    }

    public void setTradingChanged() {
    }
}

