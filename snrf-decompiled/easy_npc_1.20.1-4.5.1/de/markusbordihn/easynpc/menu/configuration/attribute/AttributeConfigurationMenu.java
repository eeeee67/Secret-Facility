/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.player.Inventory
 *  net.minecraft.world.inventory.MenuType
 */
package de.markusbordihn.easynpc.menu.configuration.attribute;

import de.markusbordihn.easynpc.menu.configuration.ConfigurationMenu;
import java.util.UUID;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.MenuType;

public class AttributeConfigurationMenu
extends ConfigurationMenu {
    public AttributeConfigurationMenu(MenuType<?> menuType, int windowId, Inventory playerInventory, UUID uuid) {
        super(menuType, windowId, playerInventory, uuid);
    }
}

