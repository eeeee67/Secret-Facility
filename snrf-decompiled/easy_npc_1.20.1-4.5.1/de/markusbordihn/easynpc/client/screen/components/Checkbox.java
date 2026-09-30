/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.platform.GlStateManager$DestFactor
 *  com.mojang.blaze3d.platform.GlStateManager$SourceFactor
 *  com.mojang.blaze3d.systems.RenderSystem
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.Font
 *  net.minecraft.client.gui.GuiGraphics
 *  net.minecraft.client.gui.components.AbstractButton
 *  net.minecraft.client.gui.narration.NarratedElementType
 *  net.minecraft.client.gui.narration.NarrationElementOutput
 *  net.minecraft.network.chat.Component
 *  net.minecraft.resources.ResourceLocation
 */
package de.markusbordihn.easynpc.client.screen.components;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import de.markusbordihn.easynpc.client.screen.components.Text;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractButton;
import net.minecraft.client.gui.narration.NarratedElementType;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

public class Checkbox
extends AbstractButton {
    private static final ResourceLocation TEXTURE = new ResourceLocation("easy_npc", "textures/gui/checkbox.png");
    protected final OnChange onChange;
    private final boolean showLabel;
    private final Font font;
    private boolean selected;

    public Checkbox(int left, int top, String label, boolean selected, OnChange onChange) {
        this(left, top, (Component)(label != null && !label.isBlank() && Character.isLowerCase(label.codePointAt(0)) ? Component.m_237115_((String)("text.easy_npc.config." + label)) : Component.m_237113_((String)(label != null ? label : ""))), selected, true, onChange);
    }

    public Checkbox(int left, int top, String label, Object data, boolean selected, OnChange onChange) {
        this(left, top, (Component)(label != null && !label.isBlank() && Character.isLowerCase(label.codePointAt(0)) ? Component.m_237110_((String)("text.easy_npc.config." + label), (Object[])new Object[]{data}) : Component.m_237113_((String)(label != null ? label : ""))), selected, true, onChange);
    }

    public Checkbox(int left, int top, String label, boolean selected) {
        this(left, top, (Component)Component.m_237115_((String)("text.easy_npc.config." + label)), selected, true);
    }

    public Checkbox(int left, int top, Component component, boolean selected, boolean showLabel) {
        this(left, top, component, selected, showLabel, null);
    }

    public Checkbox(int left, int top, Component component, boolean selected, boolean showLabel, OnChange onChange) {
        super(left, top, 16, 16, component);
        this.selected = selected;
        this.showLabel = showLabel;
        Minecraft minecraft = Minecraft.m_91087_();
        this.font = minecraft.f_91062_;
        this.onChange = onChange;
    }

    public void m_5691_() {
        boolean bl = this.selected = !this.selected;
        if (this.onChange != null) {
            this.onChange.onChange(this);
        }
    }

    public boolean selected() {
        return this.selected;
    }

    public void m_168797_(NarrationElementOutput narrationElementOutput) {
        narrationElementOutput.m_169146_(NarratedElementType.TITLE, (Component)this.m_5646_());
        if (this.f_93623_) {
            if (this.m_93696_()) {
                narrationElementOutput.m_169146_(NarratedElementType.USAGE, (Component)Component.m_237115_((String)"narration.checkbox.usage.focused"));
            } else {
                narrationElementOutput.m_169146_(NarratedElementType.USAGE, (Component)Component.m_237115_((String)"narration.checkbox.usage.hovered"));
            }
        }
    }

    public void m_87963_(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
        this.renderButton(guiGraphics, mouseX, mouseY, partialTicks);
    }

    public void renderButton(GuiGraphics guiGraphics, int left, int top, float partialTicks) {
        RenderSystem.enableDepthTest();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.blendFunc((GlStateManager.SourceFactor)GlStateManager.SourceFactor.SRC_ALPHA, (GlStateManager.DestFactor)GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
        guiGraphics.m_280163_(TEXTURE, this.m_252754_(), this.m_252907_(), this.f_93623_ ? (this.m_198029_() ? 16.0f : 0.0f) : 32.0f, this.selected ? 16.0f : 0.0f, 16, 16, 64, 64);
        if (this.showLabel) {
            Text.drawString(guiGraphics, this.font, this.m_6035_(), this.m_252754_() + 18, this.m_252907_() + (this.f_93619_ - 8) / 2);
        }
    }

    public static interface OnChange {
        public void onChange(Checkbox var1);
    }
}

