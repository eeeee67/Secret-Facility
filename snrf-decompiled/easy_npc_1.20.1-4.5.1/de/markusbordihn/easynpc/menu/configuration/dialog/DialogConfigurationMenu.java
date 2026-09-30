/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.player.Inventory
 *  net.minecraft.world.inventory.MenuType
 */
package de.markusbordihn.easynpc.menu.configuration.dialog;

import de.markusbordihn.easynpc.data.dialog.DialogDataSet;
import de.markusbordihn.easynpc.menu.configuration.ConfigurationMenu;
import java.util.UUID;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.MenuType;

public class DialogConfigurationMenu
extends ConfigurationMenu {
    protected final DialogDataSet dialogDataSet;

    public DialogConfigurationMenu(MenuType<?> menuType, int windowId, Inventory playerInventory, UUID uuid, DialogDataSet dialogDataSet) {
        super(menuType, windowId, playerInventory, uuid);
        this.dialogDataSet = dialogDataSet;
    }

    public DialogDataSet getDialogDataSet() {
        return this.dialogDataSet;
    }
}

