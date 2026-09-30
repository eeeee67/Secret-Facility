/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphics
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.client.gui.screens.inventory.AbstractContainerScreen
 *  net.minecraft.network.chat.Component
 *  net.minecraft.world.entity.player.Inventory
 *  net.minecraft.world.inventory.AbstractContainerMenu
 */
package team.creative.creativecore.common.gui.integration;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import team.creative.creativecore.common.gui.GuiLayer;
import team.creative.creativecore.common.gui.IScaleableGuiScreen;
import team.creative.creativecore.common.gui.integration.ContainerIntegration;
import team.creative.creativecore.common.gui.integration.IGuiIntegratedParent;
import team.creative.creativecore.common.gui.integration.ScreenEventListener;

public class ContainerScreenIntegration
extends AbstractContainerScreen<ContainerIntegration>
implements IScaleableGuiScreen {
    protected ScreenEventListener listener = new ScreenEventListener((IGuiIntegratedParent)this.m_6262_(), (Screen)this);

    public ContainerScreenIntegration(ContainerIntegration screenContainer, Inventory inv) {
        super((AbstractContainerMenu)screenContainer, inv, (Component)Component.m_237113_((String)"gui-api"));
    }

    protected void m_7856_() {
        this.m_7787_(this.listener);
    }

    protected void m_232761_() {
        super.m_232761_();
        for (GuiLayer layer : ((ContainerIntegration)this.m_6262_()).getLayers()) {
            layer.reflow();
        }
    }

    public boolean m_7979_(double x, double y, int button, double dragX, double dragY) {
        return this.m_7222_() != null && this.m_7282_() && button == 0 && this.m_7222_().m_7979_(x, y, button, dragX, dragY);
    }

    public void m_88315_(GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
        ((ContainerIntegration)this.m_6262_()).render(graphics, (Screen)this, this.listener, mouseX, mouseY);
        int minX = Integer.MAX_VALUE;
        int minY = Integer.MAX_VALUE;
        int maxX = Integer.MIN_VALUE;
        int maxY = Integer.MIN_VALUE;
        for (GuiLayer layer : ((ContainerIntegration)this.m_6262_()).getLayers()) {
            int offsetX = (this.f_96543_ - layer.getWidth()) / 2;
            int offsetY = (this.f_96544_ - layer.getHeight()) / 2;
            minX = Math.min(minX, offsetX + (int)layer.rect.minX);
            minY = Math.min(minY, offsetY + (int)layer.rect.minY);
            maxX = Math.max(maxX, offsetX + (int)layer.rect.maxX);
            maxY = Math.max(maxY, offsetY + (int)layer.rect.maxY);
        }
        this.f_97735_ = minX;
        this.f_97736_ = minY;
        this.f_97726_ = maxX - minX;
        this.f_97727_ = maxY - minY;
    }

    @Override
    public void clientTick() {
        for (GuiLayer layer : ((ContainerIntegration)this.m_6262_()).getLayers()) {
            layer.tick();
        }
    }

    @Override
    public int getWidth() {
        int width = 0;
        for (GuiLayer layer : ((ContainerIntegration)this.m_6262_()).getLayers()) {
            width = Math.max(width, layer.getWidth());
        }
        return width;
    }

    @Override
    public int getHeight() {
        int height = 0;
        for (GuiLayer layer : ((ContainerIntegration)this.m_6262_()).getLayers()) {
            height = Math.max(height, layer.getHeight());
        }
        return height;
    }

    protected void m_7286_(GuiGraphics graphics, float partialTicks, int x, int y) {
    }

    public void m_94757_(double x, double y) {
        this.listener.m_94757_(x, y);
    }

    public boolean m_7933_(int keyCode, int scanCode, int modifiers) {
        if (this.listener.m_7933_(keyCode, scanCode, modifiers)) {
            return true;
        }
        return super.m_7933_(keyCode, scanCode, modifiers);
    }

    public boolean m_7920_(int keyCode, int scanCode, int modifiers) {
        if (this.listener.m_7920_(keyCode, scanCode, modifiers)) {
            return true;
        }
        return super.m_7920_(keyCode, scanCode, modifiers);
    }

    public boolean m_5534_(char codePoint, int modifiers) {
        if (this.listener.m_5534_(codePoint, modifiers)) {
            return true;
        }
        return super.m_5534_(codePoint, modifiers);
    }
}

