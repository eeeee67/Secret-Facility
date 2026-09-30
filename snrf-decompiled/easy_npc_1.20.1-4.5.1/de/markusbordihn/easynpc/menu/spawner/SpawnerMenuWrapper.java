/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.FriendlyByteBuf
 *  net.minecraft.world.Container
 *  net.minecraft.world.entity.player.Inventory
 *  net.minecraft.world.inventory.ContainerData
 *  net.minecraft.world.inventory.MenuType
 */
package de.markusbordihn.easynpc.menu.spawner;

import de.markusbordihn.easynpc.menu.ModMenuTypes;
import de.markusbordihn.easynpc.menu.spawner.SpawnerMenu;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.MenuType;

public class SpawnerMenuWrapper
extends SpawnerMenu {
    public SpawnerMenuWrapper(int windowId, Inventory playerInventory, Container container, ContainerData containerData) {
        super((MenuType)ModMenuTypes.SPAWNER_MENU.get(), windowId, playerInventory, container, containerData);
    }

    public SpawnerMenuWrapper(int windowId, Inventory playerInventory, FriendlyByteBuf buffer) {
        super((MenuType)ModMenuTypes.SPAWNER_MENU.get(), windowId, playerInventory);
    }
}

