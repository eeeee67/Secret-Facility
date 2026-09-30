/*
 * Decompiled with CFR 0.152.
 */
package team.creative.creativecore.common.gui.flow;

import java.util.ArrayList;
import java.util.List;
import team.creative.creativecore.common.gui.Align;
import team.creative.creativecore.common.gui.GuiChildControl;
import team.creative.creativecore.common.gui.VAlign;
import team.creative.creativecore.common.gui.flow.GuiFlow;
import team.creative.creativecore.common.gui.flow.GuiStackX;

public class GuiFlowFitX
extends GuiStackX {
    @Override
    public int minWidth(List<? extends GuiChildControl> controls, int spacing, int availableWidth) {
        boolean has = false;
        int width = -spacing;
        for (GuiChildControl guiChildControl : controls) {
            int min = guiChildControl.getMinWidth(availableWidth);
            if (min != -1) {
                width = Math.max(min, width);
                has = true;
            }
            width += spacing;
        }
        return has ? width : -1;
    }

    @Override
    public int minHeight(List<? extends GuiChildControl> controls, int spacing, int width, int availableHeight) {
        int line = 0;
        int lineHeight = 0;
        int total = 0;
        for (GuiChildControl guiChildControl : controls) {
            if (guiChildControl.getY() == line) {
                lineHeight = Math.max(lineHeight, guiChildControl.getMaxHeight(availableHeight));
                continue;
            }
            line = guiChildControl.getY();
            total += lineHeight + spacing;
            lineHeight = guiChildControl.getMaxHeight(availableHeight);
        }
        return total += lineHeight;
    }

    @Override
    public int preferredHeight(List<? extends GuiChildControl> controls, int spacing, int width, int availableHeight) {
        int line = 0;
        int lineHeight = 0;
        int total = 0;
        for (GuiChildControl guiChildControl : controls) {
            if (guiChildControl.getY() == line) {
                lineHeight = Math.max(lineHeight, guiChildControl.getPreferredHeight(availableHeight));
                continue;
            }
            line = guiChildControl.getY();
            total += lineHeight + spacing;
            lineHeight = guiChildControl.getPreferredHeight(availableHeight);
        }
        return total += lineHeight;
    }

    @Override
    public void flowX(List<? extends GuiChildControl> controls, int spacing, Align align, int width, int preferred, boolean endless) {
        if (endless) {
            super.flowX(controls, spacing, align, width, preferred, true);
            return;
        }
        int rowIndex = 0;
        int x = 0;
        ArrayList<GuiChildControl> row = new ArrayList<GuiChildControl>();
        for (int i = 0; i < controls.size(); ++i) {
            GuiChildControl child = controls.get(i);
            int pref = child.getPreferredWidth(width);
            if (width - x >= pref) {
                child.setY(rowIndex);
                row.add(child);
                x += pref + spacing;
                continue;
            }
            super.flowX(row, spacing, align, width, Math.min(width, x), false);
            row.clear();
            child.setY(++rowIndex);
            row.add(child);
            x = pref + spacing;
        }
        if (!row.isEmpty()) {
            super.flowX(row, spacing, align, width, Math.min(width, x), false);
        }
    }

    @Override
    public void flowY(List<? extends GuiChildControl> controls, int spacing, VAlign valign, int width, int height, int preferred, boolean endless) {
        if (endless) {
            super.flowY(controls, spacing, valign, width, height, preferred, true);
            return;
        }
        ArrayList<GuiRowControl> rows = new ArrayList<GuiRowControl>();
        ArrayList<GuiChildControl> row = new ArrayList<GuiChildControl>();
        int line = 0;
        for (GuiChildControl guiChildControl : controls) {
            if (guiChildControl.getY() != line) {
                rows.add(new GuiRowControl(new ArrayList<GuiChildControl>(row), spacing, valign, width));
                line = guiChildControl.getY();
                row.clear();
            }
            row.add(guiChildControl);
        }
        if (!row.isEmpty()) {
            rows.add(new GuiRowControl(new ArrayList<GuiChildControl>(row), spacing, valign, width));
        }
        GuiFlow.STACK_Y.flowY(rows, spacing, valign, width, height, preferred, false);
        for (GuiChildControl guiChildControl : rows) {
            for (GuiChildControl child : ((GuiRowControl)guiChildControl).controls) {
                child.setY(guiChildControl.getY() + child.getY());
            }
        }
    }

    public static class GuiRowControl
    extends GuiChildControl {
        final List<GuiChildControl> controls;
        final int spacing;
        final int width;
        final VAlign valign;

        public GuiRowControl(List<GuiChildControl> controls, int spacing, VAlign valign, int width) {
            super(null);
            this.controls = controls;
            this.spacing = spacing;
            this.valign = valign;
            this.width = width;
        }

        @Override
        public int getContentWidth() {
            return this.getWidth();
        }

        @Override
        public int getMinWidth(int availableWidth) {
            return GuiFlow.STACK_X.minWidth(this.controls, this.spacing, availableWidth);
        }

        @Override
        public int getMaxWidth(int availableWidth) {
            return -1;
        }

        @Override
        public int getPreferredWidth(int availableWidth) {
            return GuiFlow.STACK_X.preferredWidth(this.controls, this.spacing, availableWidth);
        }

        @Override
        public int getContentHeight() {
            return this.getHeight();
        }

        @Override
        public int getMinHeight(int availableHeight) {
            return GuiFlow.STACK_X.minHeight(this.controls, this.spacing, this.width, availableHeight);
        }

        @Override
        public int getMaxHeight(int availableHeight) {
            return -1;
        }

        @Override
        public int getPreferredHeight(int availableHeight) {
            return GuiFlow.STACK_X.preferredHeight(this.controls, this.spacing, this.width, availableHeight);
        }

        @Override
        public void flowX() {
        }

        @Override
        public void flowY() {
            GuiFlow.STACK_X.flowY(this.controls, this.spacing, this.valign, this.width, this.getHeight(), this.getPreferredHeight(this.getHeight()), false);
        }

        @Override
        public boolean isExpandableX() {
            return false;
        }

        @Override
        public boolean isExpandableY() {
            return false;
        }
    }
}

