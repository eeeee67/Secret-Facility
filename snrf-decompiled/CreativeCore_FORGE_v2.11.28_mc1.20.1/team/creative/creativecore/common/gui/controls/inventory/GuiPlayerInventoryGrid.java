/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.Container
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.inventory.Slot
 */
package team.creative.creativecore.common.gui.controls.inventory;

import java.util.function.BiFunction;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.Slot;
import team.creative.creativecore.common.gui.controls.inventory.GuiInventoryGrid;
import team.creative.creativecore.common.gui.controls.inventory.GuiSlot;

public class GuiPlayerInventoryGrid
extends GuiInventoryGrid {
    public GuiPlayerInventoryGrid(Player player) {
        super("player", (Container)player.m_150109_(), 9, 4);
        this.setExpandableX();
    }

    @Override
    protected void createInventoryGrid(BiFunction<Container, Integer, Slot> slotFactory) {
        int i;
        for (i = 9; i < this.fixedSize; ++i) {
            this.addSlot(new GuiSlot(slotFactory.apply(this.container, i)));
        }
        for (i = 0; i < 9; ++i) {
            this.addSlot(new GuiSlot(slotFactory.apply(this.container, i)));
        }
    }
}

