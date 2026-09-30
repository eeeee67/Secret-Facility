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
package de.markusbordihn.easynpc.menu.configuration.objective;

import de.markusbordihn.easynpc.data.objective.ObjectiveDataSet;
import de.markusbordihn.easynpc.menu.ModMenuTypes;
import de.markusbordihn.easynpc.menu.configuration.objective.ObjectiveConfigurationMenu;
import java.util.UUID;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;

public class AttackObjectiveConfigurationMenu
extends ObjectiveConfigurationMenu {
    public AttackObjectiveConfigurationMenu(int windowId, Inventory playerInventory, UUID uuid, ObjectiveDataSet objectiveDataSet) {
        super((MenuType)ModMenuTypes.ATTACK_OBJECTIVE_CONFIGURATION_MENU.get(), windowId, playerInventory, uuid, objectiveDataSet);
    }

    public AttackObjectiveConfigurationMenu(int windowId, Inventory playerInventory, FriendlyByteBuf data) {
        this(windowId, playerInventory, data.m_130259_(), new ObjectiveDataSet(data.m_130260_()));
    }

    public static MenuProvider getMenuProvider(final UUID uuid, final Entity entity, final ObjectiveDataSet objectiveDataSet) {
        return new MenuProvider(){

            public Component m_5446_() {
                return Component.m_237113_((String)("Attack Objective for " + entity.m_7755_().getString()));
            }

            public AbstractContainerMenu m_7208_(int windowId, Inventory inventory, Player serverPlayer) {
                return new AttackObjectiveConfigurationMenu(windowId, inventory, uuid, objectiveDataSet);
            }
        };
    }
}

