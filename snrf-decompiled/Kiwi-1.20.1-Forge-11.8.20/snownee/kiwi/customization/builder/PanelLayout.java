/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Preconditions
 *  com.google.common.collect.Lists
 *  net.minecraft.client.gui.components.AbstractWidget
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.client.renderer.Rect2i
 *  org.joml.Vector2f
 *  org.joml.Vector2i
 *  org.joml.Vector2ic
 */
package snownee.kiwi.customization.builder;

import com.google.common.base.Preconditions;
import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.renderer.Rect2i;
import org.joml.Vector2f;
import org.joml.Vector2i;
import org.joml.Vector2ic;

public class PanelLayout {
    private final Vector2i pos = new Vector2i();
    private final Vector2i lastPos = new Vector2i();
    private final Rect2i bounds = new Rect2i(0, 0, 0, 0);
    private final int[] padding;
    private final List<AbstractWidget> widgets = Lists.newArrayList();

    public PanelLayout(int padding) {
        this(padding, padding, padding, padding);
    }

    public PanelLayout(int left, int top, int right, int bottom) {
        this.padding = new int[]{left, top, right, bottom};
    }

    public void addWidget(AbstractWidget widget) {
        this.widgets.add(widget);
    }

    public void bind(Screen screen, Vector2i pos, Vector2f anchor) {
        Preconditions.checkArgument((!this.widgets.isEmpty() ? 1 : 0) != 0);
        int minX = Integer.MAX_VALUE;
        int minY = Integer.MAX_VALUE;
        int maxX = Integer.MIN_VALUE;
        int maxY = Integer.MIN_VALUE;
        for (AbstractWidget widget : this.widgets) {
            screen.f_169369_.add(widget);
            screen.f_96540_.add(widget);
            screen.f_169368_.add(widget);
            minX = Math.min(minX, widget.m_252754_());
            minY = Math.min(minY, widget.m_252907_());
            maxX = Math.max(maxX, widget.m_252754_() + widget.m_5711_());
            maxY = Math.max(maxY, widget.m_252907_() + widget.m_93694_());
        }
        this.bounds.m_173056_(maxX - minX + this.padding[0] + this.padding[2]);
        this.bounds.m_173058_(maxY - minY + this.padding[1] + this.padding[3]);
        this.bounds.m_173047_(this.bounds.m_110085_() - this.padding[0]);
        this.bounds.m_173054_(this.bounds.m_110086_() - this.padding[1]);
        this.pos.set((Vector2ic)pos);
        this.lastPos.set((int)((float)this.bounds.m_110090_() * anchor.x) - this.padding[0], (int)((float)this.bounds.m_110091_() * anchor.y) - this.padding[1]);
        this.update();
    }

    public Vector2i getAnchoredPos() {
        return this.pos;
    }

    public void update() {
        int deltaX = this.pos.x - this.lastPos.x;
        int deltaY = this.pos.y - this.lastPos.y;
        if (deltaX == 0 && deltaY == 0) {
            return;
        }
        for (AbstractWidget widget : this.widgets) {
            widget.m_264152_(widget.m_252754_() + deltaX, widget.m_252907_() + deltaY);
        }
        this.lastPos.set((Vector2ic)this.pos);
        this.bounds.m_173047_(this.bounds.m_110085_() + deltaX);
        this.bounds.m_173054_(this.bounds.m_110086_() + deltaY);
    }

    public Rect2i bounds() {
        return this.bounds;
    }

    public List<AbstractWidget> widgets() {
        return this.widgets;
    }
}

