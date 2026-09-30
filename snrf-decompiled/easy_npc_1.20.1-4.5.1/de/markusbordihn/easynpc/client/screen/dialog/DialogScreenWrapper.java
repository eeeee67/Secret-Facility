/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.chat.Component
 *  net.minecraft.world.entity.player.Inventory
 */
package de.markusbordihn.easynpc.client.screen.dialog;

import de.markusbordihn.easynpc.client.screen.dialog.DialogScreen;
import de.markusbordihn.easynpc.menu.dialog.DialogMenuWrapper;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class DialogScreenWrapper
extends DialogScreen<DialogMenuWrapper> {
    public DialogScreenWrapper(DialogMenuWrapper menu, Inventory inventory, Component component) {
        super(menu, inventory, component);
    }
}

