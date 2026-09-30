/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.chat.Component
 *  net.minecraft.world.entity.player.Inventory
 */
package de.markusbordihn.easynpc.client.screen.testing;

import de.markusbordihn.easynpc.client.screen.testing.TestScreen;
import de.markusbordihn.easynpc.menu.testing.TestMenuWrapper;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class TestScreenWrapper
extends TestScreen<TestMenuWrapper> {
    public TestScreenWrapper(TestMenuWrapper menu, Inventory inventory, Component component) {
        super(menu, inventory, component);
    }
}

