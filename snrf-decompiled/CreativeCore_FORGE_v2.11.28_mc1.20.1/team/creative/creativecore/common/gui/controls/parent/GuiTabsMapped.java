/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.chat.Component
 */
package team.creative.creativecore.common.gui.controls.parent;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.network.chat.Component;
import team.creative.creativecore.common.gui.GuiParent;
import team.creative.creativecore.common.gui.controls.parent.GuiTabs;

public class GuiTabsMapped<K>
extends GuiTabs {
    private List<K> keys = new ArrayList<K>();

    public GuiTabsMapped(String name) {
        super(name);
    }

    @Override
    @Deprecated
    public GuiParent createTab(Component component) {
        throw new UnsupportedOperationException();
    }

    public GuiParent createTab(K key, Component component) {
        this.keys.add(key);
        return super.createTab(component);
    }

    public K getSelected() {
        int index = this.index();
        if (index < this.keys.size()) {
            return this.keys.get(index);
        }
        return null;
    }

    public K getSelected(K defaultValue) {
        int index = this.index();
        if (index < this.keys.size()) {
            return this.keys.get(index);
        }
        return defaultValue;
    }

    public void select(K key) {
        int index = this.keys.indexOf(key);
        if (index != -1) {
            this.select((K)index);
        }
    }
}

