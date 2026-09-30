/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.FriendlyByteBuf
 *  net.minecraft.network.chat.Component
 *  net.minecraft.world.MenuProvider
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.player.Inventory
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.inventory.AbstractContainerMenu
 *  net.minecraft.world.inventory.MenuType
 */
package de.markusbordihn.easynpc.menu.configuration.main;

import de.markusbordihn.easynpc.data.dialog.DialogType;
import de.markusbordihn.easynpc.menu.ModMenuTypes;
import de.markusbordihn.easynpc.menu.configuration.ConfigurationMenu;
import java.util.UUID;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;

public class MainConfigurationMenu
extends ConfigurationMenu {
    protected final DialogType dialogType;

    public MainConfigurationMenu(int windowId, Inventory playerInventory, UUID uuid, DialogType dialogType) {
        super((MenuType)ModMenuTypes.MAIN_CONFIGURATION_MENU.get(), windowId, playerInventory, uuid);
        this.dialogType = dialogType;
    }

    public MainConfigurationMenu(int windowId, Inventory playerInventory, FriendlyByteBuf data) {
        this(windowId, playerInventory, data.m_130259_(), (DialogType)data.m_130066_(DialogType.class));
    }

    public static MenuProvider getMenuProvider(final UUID uuid, final Entity entity, final DialogType dialogType) {
        return new MenuProvider(){

            public Component m_5446_() {
                return Component.m_237113_((String)("Main Configuration for " + entity.m_7755_().getString()));
            }

            public AbstractContainerMenu m_7208_(int windowId, Inventory inventory, Player serverPlayer) {
                return new MainConfigurationMenu(windowId, inventory, uuid, dialogType);
            }
        };
    }

    public DialogType getDialogType() {
        return this.dialogType;
    }
}

