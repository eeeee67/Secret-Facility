/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.Holder$Reference
 *  net.minecraft.network.chat.Component
 *  net.minecraft.sounds.SoundEvent
 *  net.minecraft.sounds.SoundEvents
 */
package team.creative.creativecore.common.gui.controls.tree;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import team.creative.creativecore.common.gui.GuiControl;
import team.creative.creativecore.common.gui.GuiParent;
import team.creative.creativecore.common.gui.controls.simple.GuiButton;
import team.creative.creativecore.common.gui.controls.simple.GuiButtonHoldSlim;
import team.creative.creativecore.common.gui.controls.simple.GuiCheckBox;
import team.creative.creativecore.common.gui.controls.simple.GuiLabel;
import team.creative.creativecore.common.gui.controls.tree.GuiTree;
import team.creative.creativecore.common.gui.flow.GuiFlow;
import team.creative.creativecore.common.gui.style.ControlFormatting;
import team.creative.creativecore.common.util.math.geo.Rect;
import team.creative.creativecore.common.util.type.itr.FilterIterator;

public class GuiTreeItem
extends GuiParent {
    public final GuiTree tree;
    private GuiTreeItem parentItem;
    private final List<GuiTreeItem> items = new ArrayList<GuiTreeItem>();
    private int level = 0;
    private boolean open = true;
    private boolean selected = false;
    private GuiCheckBox checkbox;
    private final GuiLabel label;
    private GuiButton button;
    private ItemClickState state = null;
    protected boolean moving = false;

    public GuiTreeItem(String name, GuiTree tree) {
        super(name);
        this.tree = tree;
        if (tree.hasCheckboxes()) {
            this.add((GuiControl)this.getOrCreateCheckbox());
        }
        this.label = new GuiLabel("title");
        this.add((GuiControl)this.label);
        this.flow = GuiFlow.STACK_X;
        this.spacing = 5;
    }

    public GuiTreeItem setTranslate(String translate) {
        this.label.setTranslate(translate);
        return this;
    }

    public GuiTreeItem setTitle(Component component) {
        this.label.setTitle(component);
        return this;
    }

    public GuiTreeItem setTitle(List<Component> components) {
        this.label.setTitle(components);
        return this;
    }

    public void resetCheckboxPartial() {
        if (this.checkbox != null) {
            this.checkbox.partial = false;
        }
    }

    protected GuiCheckBox getOrCreateCheckbox() {
        if (this.checkbox != null) {
            return this.checkbox;
        }
        this.checkbox = new GuiCheckBox("box", true).consumeChanged(x -> {
            if (this.parentItem != null && this.tree.hasCheckboxesPartial()) {
                this.parentItem.childCheckedChanged((boolean)x);
            }
            this.setChecked((boolean)x);
        });
        return this.checkbox;
    }

    public boolean isMoving() {
        return this.moving;
    }

    public void setMoving(boolean moving) {
        this.moving = moving;
    }

    public boolean opened() {
        return this.open;
    }

    public void toggle() {
        if (this.button != null) {
            this.open = !this.open;
            this.button.setTitle((Component)Component.m_237113_((String)(this.open ? "-" : "+")));
            this.tree.updateTree();
        }
    }

    public boolean isAtLeastPartiallyChecked() {
        return this.checkbox != null && (this.checkbox.value || this.checkbox.partial);
    }

    public boolean isChecked() {
        return this.checkbox != null && this.checkbox.value;
    }

    protected void setChecked(boolean value) {
        if (this.checkbox != null) {
            this.checkbox.value = value;
            this.checkbox.partial = false;
        }
        if (this.tree.hasCheckboxesPartial()) {
            for (GuiTreeItem item : this.items) {
                item.setChecked(value);
            }
        }
    }

    protected void childCheckedChanged(boolean value) {
        if (this.checkbox == null) {
            return;
        }
        if (this.checkbox.value) {
            return;
        }
        if (value) {
            if (this.checkbox.partial) {
                return;
            }
            this.checkbox.partial = true;
            if (this.parentItem != null) {
                this.parentItem.childCheckedChanged(true);
            }
        } else {
            if (!this.checkbox.partial) {
                return;
            }
            for (GuiTreeItem item : this.items) {
                if (!item.isAtLeastPartiallyChecked()) continue;
                return;
            }
            this.checkbox.partial = false;
            if (this.parentItem != null) {
                this.parentItem.childCheckedChanged(false);
            }
        }
    }

    protected void updateControls() {
        if (this.tree.hasCheckboxes() == (this.checkbox != null) && this.items.isEmpty() == (this.button == null)) {
            return;
        }
        this.clear();
        if (this.items.isEmpty()) {
            this.button = null;
        } else {
            this.button = (GuiButton)new GuiButtonHoldSlim("expand", x -> this.toggle()).setTitle((Component)Component.m_237113_((String)"-"));
            this.add((GuiControl)this.button);
        }
        if (this.tree.hasCheckboxes()) {
            this.add((GuiControl)this.getOrCreateCheckbox());
        } else if (this.checkbox != null) {
            this.checkbox = null;
        }
        this.add((GuiControl)this.label);
    }

    public GuiTreeItem getParentItem() {
        return this.parentItem;
    }

    public void clearItems() {
        for (GuiTreeItem item : this.items) {
            item.parentItem = null;
            item.removed();
            this.updateControls();
        }
        this.items.clear();
    }

    public boolean removeItem(GuiTreeItem item) {
        if (this.items.remove(item)) {
            item.parentItem = null;
            item.removed();
            this.updateControls();
            return true;
        }
        return false;
    }

    public void removed() {
    }

    public void insertItemAfter(GuiTreeItem before, GuiTreeItem item) {
        this.insertItemAfter(this.indexOf(before), item);
    }

    public void insertItemAfter(int index, GuiTreeItem item) {
        item.parentItem = this;
        item.updateLevel();
        this.items.add(index + 1, item);
        item.added();
        this.updateControls();
    }

    public void insertItem(GuiTreeItem before, GuiTreeItem item) {
        this.insertItem(this.indexOf(before), item);
    }

    public void insertItem(int index, GuiTreeItem item) {
        item.parentItem = this;
        item.updateLevel();
        this.items.add(index, item);
        item.added();
        this.updateControls();
    }

    public void addItem(GuiTreeItem item) {
        item.parentItem = this;
        item.updateLevel();
        this.items.add(item);
        item.added();
        this.updateControls();
    }

    public void added() {
    }

    protected void updateLevel() {
        this.level = this.parentItem.level + 1;
        for (GuiTreeItem item : this.items) {
            item.updateLevel();
        }
    }

    public int getLevel() {
        return this.level;
    }

    public Iterable<GuiTreeItem> items() {
        return this.items;
    }

    public Iterable<GuiTreeItem> itemsChecked() {
        return new FilterIterator<GuiTreeItem>(this.items, GuiTreeItem::isAtLeastPartiallyChecked);
    }

    public GuiTreeItem getItem(int index) {
        return this.items.get(index);
    }

    public int indexOf(GuiTreeItem item) {
        return this.items.indexOf(item);
    }

    public int itemsCount() {
        return this.items.size();
    }

    public boolean isChild(GuiTreeItem item) {
        for (GuiTreeItem child : this.items) {
            if (child != item && !child.isChild(item)) continue;
            return true;
        }
        return false;
    }

    @Override
    public void mouseMoved(Rect rect, double x, double y) {
        super.mouseMoved(rect, x, y);
        if (this.state == ItemClickState.CLICKED && !this.tree.isDragged() && !rect.inside(x, y)) {
            this.tree.startDrag(this);
            this.state = ItemClickState.DRAGGED;
        }
    }

    @Override
    public void mouseReleased(Rect rect, double x, double y, int button) {
        super.mouseReleased(rect, x, y, button);
        if (this.state == ItemClickState.CLICKED) {
            this.tree.select(this);
            GuiTreeItem.playSound((Holder.Reference<SoundEvent>)SoundEvents.f_12490_);
            this.state = null;
        } else if (this.state == ItemClickState.DRAGGED) {
            this.state = null;
            if (this.tree.endDrag()) {
                GuiTreeItem.playSound((Holder.Reference<SoundEvent>)SoundEvents.f_12490_, 0.1f, 2.0f);
            }
        }
    }

    @Override
    public boolean mouseClicked(Rect rect, double x, double y, int button) {
        if (super.mouseClicked(rect, x, y, button)) {
            return true;
        }
        this.state = ItemClickState.CLICKED;
        return true;
    }

    @Override
    public boolean mouseDoubleClicked(Rect rect, double x, double y, int button) {
        this.toggle();
        this.tree.select(this);
        GuiTreeItem.playSound((Holder.Reference<SoundEvent>)SoundEvents.f_12490_);
        return true;
    }

    @Override
    public boolean testForDoubleClick(Rect rect, double x, double y, int button) {
        return button == 0;
    }

    protected void updateColor() {
        if (this.selected) {
            this.label.setDefaultColor(-256);
        } else {
            this.label.setDefaultColor(-1);
        }
    }

    @Override
    public ControlFormatting getControlFormatting() {
        if (this.state == ItemClickState.DRAGGED) {
            return ControlFormatting.OUTLINE;
        }
        return super.getControlFormatting();
    }

    public boolean selected() {
        return this.selected;
    }

    protected void select() {
        this.selected = true;
        this.updateColor();
    }

    protected void deselect() {
        this.selected = false;
        this.updateColor();
    }

    private static enum ItemClickState {
        CLICKED,
        DRAGGED;

    }
}

