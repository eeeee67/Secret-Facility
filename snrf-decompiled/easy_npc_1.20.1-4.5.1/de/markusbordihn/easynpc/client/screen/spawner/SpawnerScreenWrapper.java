/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.chat.Component
 *  net.minecraft.world.entity.player.Inventory
 */
package de.markusbordihn.easynpc.client.screen.spawner;

import de.markusbordihn.easynpc.client.screen.spawner.SpawnerScreen;
import de.markusbordihn.easynpc.menu.spawner.SpawnerMenuWrapper;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class SpawnerScreenWrapper
extends SpawnerScreen<SpawnerMenuWrapper> {
    public SpawnerScreenWrapper(SpawnerMenuWrapper menu, Inventory inventory, Component component) {
        super(menu, inventory, component);
    }
}

