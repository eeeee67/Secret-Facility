/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphics
 *  net.minecraft.client.gui.components.Button
 *  net.minecraft.client.gui.components.Button$Builder
 *  net.minecraft.client.gui.components.Button$OnPress
 *  net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipPositioner
 *  net.minecraft.util.Mth
 *  net.minecraft.world.item.ItemStack
 */
package snownee.kiwi.customization.builder;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipPositioner;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemStack;
import snownee.kiwi.util.NotNullByDefault;

@NotNullByDefault
public class ItemButton
extends Button {
    private final ItemStack itemStack;
    private final boolean inContainer;
    private ClientTooltipPositioner tooltipPositioner;
    private float hoverProgress;

    protected ItemButton(Builder builder) {
        super((Button.Builder)builder);
        this.itemStack = builder.itemStack;
        this.inContainer = builder.inContainer;
    }

    public static Builder builder(ItemStack itemStack, boolean inContainer, Button.OnPress pOnPress) {
        return new Builder(itemStack, inContainer, pOnPress);
    }

    public ItemStack getItem() {
        return this.itemStack;
    }

    protected void m_87963_(GuiGraphics pGuiGraphics, int pMouseX, int pMouseY, float pPartialTick) {
        int x = this.m_252754_();
        int y = this.m_252907_();
        int width = this.m_5711_() - 1;
        int height = this.m_93694_() - 1;
        if (this.inContainer) {
            pGuiGraphics.m_280509_(x + 1, y + 1, x + width - 1, y + height - 1, 0x222222 | (int)(this.f_93625_ * 255.0f) << 24);
        } else {
            pGuiGraphics.m_280509_(x, y, x + width, y + height, 0x222222 | (int)(this.f_93625_ * 255.0f) << 24);
        }
        this.hoverProgress += this.m_198029_() ? pPartialTick * 0.2f : -pPartialTick * 0.2f;
        this.hoverProgress = Mth.m_14036_((float)this.hoverProgress, (float)(this.inContainer ? 0.0f : 0.4f), (float)1.0f);
        int lineColor = 0xFFFFFF | (int)(this.hoverProgress * 255.0f) << 24;
        pGuiGraphics.m_280509_(x, y, x + 1, y + height, lineColor);
        pGuiGraphics.m_280509_(x + width - 1, y, x + width, y + height, lineColor);
        pGuiGraphics.m_280509_(x + 1, y, x + width - 1, y + 1, lineColor);
        pGuiGraphics.m_280509_(x + 1, y + height - 1, x + width - 1, y + height, lineColor);
        pGuiGraphics.m_280480_(this.itemStack, x + 2, y + 2);
    }

    public void setTooltipPositioner(ClientTooltipPositioner tooltipPositioner) {
        this.tooltipPositioner = tooltipPositioner;
    }

    protected ClientTooltipPositioner m_262860_() {
        return this.tooltipPositioner != null ? this.tooltipPositioner : super.m_262860_();
    }

    public static class Builder
    extends Button.Builder {
        private final ItemStack itemStack;
        private final boolean inContainer;

        protected Builder(ItemStack itemStack, boolean inContainer, Button.OnPress pOnPress) {
            super(itemStack.m_41786_(), pOnPress);
            this.itemStack = itemStack;
            this.inContainer = inContainer;
        }

        public ItemButton build() {
            return new ItemButton(this);
        }
    }
}

