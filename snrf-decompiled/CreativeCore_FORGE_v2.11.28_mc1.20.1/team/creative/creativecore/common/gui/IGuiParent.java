/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.player.Player
 */
package team.creative.creativecore.common.gui;

import net.minecraft.world.entity.player.Player;
import team.creative.creativecore.common.gui.GuiControl;
import team.creative.creativecore.common.gui.GuiLayer;
import team.creative.creativecore.common.gui.event.GuiEvent;
import team.creative.creativecore.common.gui.integration.IGuiIntegratedParent;
import team.creative.creativecore.common.util.math.geo.Rect;

public interface IGuiParent {
    public boolean isContainer();

    public boolean isClient();

    public Player getPlayer();

    public void closeTopLayer();

    public void closeLayer(GuiLayer var1);

    public void raiseEvent(GuiEvent var1);

    public void reflow();

    public boolean hasGui();

    public boolean isParent(IGuiParent var1);

    public Rect toScreenRect(GuiControl var1, Rect var2);

    public Rect toLayerRect(GuiControl var1, Rect var2);

    public IGuiIntegratedParent getIntegratedParent();
}

