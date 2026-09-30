/*
 * Decompiled with CFR 0.152.
 */
package team.creative.creativecore.common.gui.controls.parent;

import team.creative.creativecore.common.gui.Align;
import team.creative.creativecore.common.gui.GuiControl;
import team.creative.creativecore.common.gui.VAlign;
import team.creative.creativecore.common.gui.controls.parent.GuiColumn;
import team.creative.creativecore.common.gui.controls.parent.GuiRow;

public class GuiLeftRightBox
extends GuiRow {
    private final GuiColumn left = (GuiColumn)new GuiColumn().setExpandableX();
    private final GuiColumn right;

    public GuiLeftRightBox() {
        super.addColumn(this.left);
        this.right = new GuiColumn();
        this.right.align = Align.RIGHT;
        super.addColumn(this.right);
        this.setExpandableX();
    }

    @Override
    public boolean isExpandableX() {
        return this.expandableX;
    }

    public GuiLeftRightBox addLeft(GuiControl control) {
        this.left.add(control);
        return this;
    }

    public GuiLeftRightBox addRight(GuiControl control) {
        this.right.add(control);
        return this;
    }

    @Override
    public GuiLeftRightBox setVAlign(VAlign valign) {
        this.left.setVAlign(valign);
        this.right.setVAlign(valign);
        return this;
    }

    @Override
    @Deprecated
    public GuiRow addColumn(GuiColumn col) {
        throw new UnsupportedOperationException();
    }
}

