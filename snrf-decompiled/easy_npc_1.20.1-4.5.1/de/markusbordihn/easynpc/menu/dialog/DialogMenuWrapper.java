/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.FriendlyByteBuf
 *  net.minecraft.world.entity.player.Inventory
 *  net.minecraft.world.inventory.MenuType
 */
package de.markusbordihn.easynpc.menu.dialog;

import de.markusbordihn.easynpc.menu.EasyNPCMenu;
import de.markusbordihn.easynpc.menu.ModMenuTypes;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.MenuType;

public class DialogMenuWrapper
extends EasyNPCMenu {
    public DialogMenuWrapper(int containerId, Inventory playerInventory, FriendlyByteBuf buffer) {
        super((MenuType)ModMenuTypes.DIALOG_MENU.get(), containerId, playerInventory);
    }
}

