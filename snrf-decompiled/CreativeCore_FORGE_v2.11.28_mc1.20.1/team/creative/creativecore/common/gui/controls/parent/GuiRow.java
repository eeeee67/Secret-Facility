/*
 * Decompiled with CFR 0.152.
 */
package team.creative.creativecore.common.gui.controls.parent;

import team.creative.creativecore.common.gui.Align;
import team.creative.creativecore.common.gui.GuiChildControl;
import team.creative.creativecore.common.gui.GuiControl;
import team.creative.creativecore.common.gui.GuiParent;
import team.creative.creativecore.common.gui.VAlign;
import team.creative.creativecore.common.gui.controls.parent.GuiColumn;
import team.creative.creativecore.common.gui.flow.GuiFlow;

public class GuiRow
extends GuiParent {
    public GuiRow() {
        super(GuiFlow.STACK_X);
        this.spacing = 0;
        this.setExpandableX();
        this.align = Align.STRETCH;
        this.valign = VAlign.STRETCH;
    }

    public GuiRow(GuiColumn ... cols) {
        this();
        for (int i = 0; i < cols.length; ++i) {
            this.addColumn(cols[i]);
        }
    }

    public GuiRow addColumn(GuiColumn col) {
        super.addControl(col);
        return this;
    }

    public GuiColumn removeCol(int index) {
        return (GuiColumn)((GuiChildControl)this.controls.remove((int)index)).control;
    }

    public GuiColumn getCol(int index) {
        return (GuiColumn)((GuiChildControl)this.controls.get((int)index)).control;
    }

    public int colCount() {
        return this.controls.size();
    }

    @Override
    @Deprecated
    public GuiChildControl addControl(GuiControl control) {
        throw new UnsupportedOperationException();
    }
}

