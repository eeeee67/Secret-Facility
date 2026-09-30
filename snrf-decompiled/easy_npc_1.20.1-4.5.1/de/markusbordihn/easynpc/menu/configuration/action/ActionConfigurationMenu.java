/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.player.Inventory
 *  net.minecraft.world.inventory.MenuType
 */
package de.markusbordihn.easynpc.menu.configuration.action;

import de.markusbordihn.easynpc.data.action.ActionEventSet;
import de.markusbordihn.easynpc.menu.configuration.ConfigurationMenu;
import java.util.UUID;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.MenuType;

public class ActionConfigurationMenu
extends ConfigurationMenu {
    protected final ActionEventSet actionDataSet;

    public ActionConfigurationMenu(MenuType<?> menuType, int windowId, Inventory playerInventory, UUID uuid, ActionEventSet actionDataSet) {
        super(menuType, windowId, playerInventory, uuid);
        this.actionDataSet = actionDataSet;
    }

    public ActionEventSet getActionEventSet() {
        return this.actionDataSet;
    }
}

