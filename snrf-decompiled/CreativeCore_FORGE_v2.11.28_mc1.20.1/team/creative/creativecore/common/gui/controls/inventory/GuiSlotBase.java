/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.systems.RenderSystem
 *  com.mojang.blaze3d.vertex.PoseStack
 *  net.minecraft.client.gui.GuiGraphics
 *  net.minecraft.network.chat.Component
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.TooltipFlag
 *  net.minecraft.world.item.TooltipFlag$Default
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 */
package team.creative.creativecore.common.gui.controls.inventory;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.List;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import team.creative.creativecore.client.render.GuiRenderHelper;
import team.creative.creativecore.common.gui.GuiChildControl;
import team.creative.creativecore.common.gui.GuiControl;
import team.creative.creativecore.common.gui.style.ControlFormatting;
import team.creative.creativecore.common.gui.style.display.DisplayColor;
import team.creative.creativecore.common.util.math.geo.Rect;

public abstract class GuiSlotBase
extends GuiControl {
    public static final int SLOT_SIZE = 18;
    @OnlyIn(value=Dist.CLIENT)
    private static DisplayColor HOVER;

    public GuiSlotBase(String name) {
        super(name);
    }

    @Override
    public void init() {
    }

    @Override
    public void closed() {
    }

    @Override
    public void tick() {
    }

    @Override
    public ControlFormatting getControlFormatting() {
        return ControlFormatting.SLOT;
    }

    public abstract ItemStack getStack();

    protected abstract ItemStack getStackToRender();

    @Override
    public List<Component> getTooltip() {
        if (this.getStack().m_41619_()) {
            return super.getTooltip();
        }
        return this.getStack().m_41651_(this.getPlayer(), (TooltipFlag)TooltipFlag.Default.f_256752_);
    }

    @Override
    @OnlyIn(value=Dist.CLIENT)
    protected void renderContent(GuiGraphics graphics, GuiChildControl control, Rect rect, int mouseX, int mouseY) {
        if (HOVER == null) {
            HOVER = new DisplayColor(1.0f, 1.0f, 1.0f, 0.3f);
        }
        PoseStack pose = graphics.m_280168_();
        pose.m_252880_(1.0f, 1.0f, 10.0f);
        ItemStack stack = this.getStackToRender();
        GuiRenderHelper.drawItemStack(pose, stack, 1.0f);
        GuiRenderHelper.drawItemStackDecorations(pose, stack);
        pose.m_252880_(-1.0f, -1.0f, 10.0f);
        if (rect.inside(mouseX, mouseY) && this.enabled) {
            RenderSystem.enableBlend();
            HOVER.render(pose, rect.getWidth(), rect.getHeight());
        }
    }

    @Override
    public boolean mouseClicked(Rect rect, double x, double y, int button) {
        return true;
    }

    @Override
    public void flowX(int width, int preferred) {
    }

    @Override
    public void flowY(int width, int height, int preferred) {
    }

    @Override
    protected int maxWidth(int availableWidth) {
        return 18;
    }

    @Override
    protected int maxHeight(int width, int availableHeight) {
        return 18;
    }

    @Override
    protected int preferredWidth(int availableWidth) {
        return 18;
    }

    @Override
    protected int preferredHeight(int width, int availableHeight) {
        return 18;
    }

    @Override
    protected int minWidth(int availableWidth) {
        return 18;
    }

    @Override
    protected int minHeight(int width, int availableHeight) {
        return 18;
    }
}

