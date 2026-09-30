/*
 * Decompiled with CFR 0.152.
 */
package team.creative.creativecore.common.gui.flow;

import java.util.List;
import team.creative.creativecore.common.gui.Align;
import team.creative.creativecore.common.gui.GuiChildControl;
import team.creative.creativecore.common.gui.VAlign;
import team.creative.creativecore.common.gui.flow.GuiFlowFitX;
import team.creative.creativecore.common.gui.flow.GuiStackX;
import team.creative.creativecore.common.gui.flow.GuiStackY;

public abstract class GuiFlow {
    public static final GuiStackX STACK_X = new GuiStackX();
    public static final GuiFlowFitX FIT_X = new GuiFlowFitX();
    public static final GuiStackY STACK_Y = new GuiStackY();

    public abstract int minWidth(List<? extends GuiChildControl> var1, int var2, int var3);

    public abstract int preferredWidth(List<? extends GuiChildControl> var1, int var2, int var3);

    public abstract int minHeight(List<? extends GuiChildControl> var1, int var2, int var3, int var4);

    public abstract int preferredHeight(List<? extends GuiChildControl> var1, int var2, int var3, int var4);

    public abstract void flowX(List<? extends GuiChildControl> var1, int var2, Align var3, int var4, int var5, boolean var6);

    public abstract void flowY(List<? extends GuiChildControl> var1, int var2, VAlign var3, int var4, int var5, int var6, boolean var7);

    public static boolean areChildrenExpandableX(List<? extends GuiChildControl> controls) {
        for (GuiChildControl guiChildControl : controls) {
            if (!guiChildControl.isExpandableX()) continue;
            return true;
        }
        return false;
    }

    public static boolean areChildrenExpandableY(List<? extends GuiChildControl> controls) {
        for (GuiChildControl guiChildControl : controls) {
            if (!guiChildControl.isExpandableY()) continue;
            return true;
        }
        return false;
    }
}

