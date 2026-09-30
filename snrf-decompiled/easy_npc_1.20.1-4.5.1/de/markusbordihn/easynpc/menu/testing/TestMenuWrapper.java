/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.FriendlyByteBuf
 *  net.minecraft.world.entity.player.Inventory
 *  net.minecraft.world.inventory.MenuType
 */
package de.markusbordihn.easynpc.menu.testing;

import de.markusbordihn.easynpc.menu.ModMenuTypes;
import de.markusbordihn.easynpc.menu.testing.TestMenu;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.MenuType;

public class TestMenuWrapper
extends TestMenu {
    public TestMenuWrapper(int containerId, Inventory playerInventory, FriendlyByteBuf buffer) {
        super((MenuType)ModMenuTypes.TEST_MENU.get(), containerId, playerInventory);
    }
}

