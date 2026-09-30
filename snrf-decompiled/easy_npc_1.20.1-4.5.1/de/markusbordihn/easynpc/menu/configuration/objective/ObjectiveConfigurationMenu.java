/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.player.Inventory
 *  net.minecraft.world.inventory.MenuType
 */
package de.markusbordihn.easynpc.menu.configuration.objective;

import de.markusbordihn.easynpc.data.objective.ObjectiveDataSet;
import de.markusbordihn.easynpc.menu.configuration.ConfigurationMenu;
import java.util.UUID;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.MenuType;

public class ObjectiveConfigurationMenu
extends ConfigurationMenu {
    protected final ObjectiveDataSet objectiveDataSet;

    public ObjectiveConfigurationMenu(MenuType<?> menuType, int windowId, Inventory playerInventory, UUID uuid, ObjectiveDataSet objectiveDataSet) {
        super(menuType, windowId, playerInventory, uuid);
        this.objectiveDataSet = objectiveDataSet;
    }

    public ObjectiveDataSet getObjectiveDataSet() {
        return this.objectiveDataSet;
    }
}

