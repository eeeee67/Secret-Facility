/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.equipment.toolbox.ToolboxMenu
 *  com.simibubi.create.content.equipment.toolbox.ToolboxScreen
 *  com.simibubi.create.foundation.gui.menu.AbstractSimiContainerScreen
 *  net.minecraft.network.chat.Component
 *  net.minecraft.world.entity.player.Inventory
 */
package com.railwayteam.railways.content.conductor.toolbox;

import com.railwayteam.railways.content.conductor.toolbox.MountedToolboxContainer;
import com.simibubi.create.content.equipment.toolbox.ToolboxMenu;
import com.simibubi.create.content.equipment.toolbox.ToolboxScreen;
import com.simibubi.create.foundation.gui.menu.AbstractSimiContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class MountedToolboxScreen
extends ToolboxScreen {
    public MountedToolboxScreen(MountedToolboxContainer container, Inventory inv, Component title) {
        super((ToolboxMenu)container, inv, title);
    }

    public static AbstractSimiContainerScreen<MountedToolboxContainer> create(MountedToolboxContainer container, Inventory inv, Component title) {
        return new MountedToolboxScreen(container, inv, title);
    }
}

