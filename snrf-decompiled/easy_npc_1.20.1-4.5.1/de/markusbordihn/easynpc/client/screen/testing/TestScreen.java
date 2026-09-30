/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.systems.RenderSystem
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.GuiGraphics
 *  net.minecraft.client.gui.components.Button
 *  net.minecraft.client.gui.components.events.GuiEventListener
 *  net.minecraft.client.gui.screens.inventory.AbstractContainerScreen
 *  net.minecraft.client.renderer.GameRenderer
 *  net.minecraft.network.chat.Component
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.entity.player.Inventory
 *  net.minecraft.world.inventory.AbstractContainerMenu
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package de.markusbordihn.easynpc.client.screen.testing;

import com.mojang.blaze3d.systems.RenderSystem;
import de.markusbordihn.easynpc.Constants;
import de.markusbordihn.easynpc.client.screen.components.CloseButton;
import de.markusbordihn.easynpc.client.screen.components.Text;
import de.markusbordihn.easynpc.data.screen.ScreenContainerData;
import de.markusbordihn.easynpc.menu.testing.TestMenu;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class TestScreen<T extends AbstractContainerMenu>
extends AbstractContainerScreen<T> {
    private static final Logger log = LogManager.getLogger((String)"Easy NPC");
    protected final Minecraft minecraftInstance;
    private final TestMenu testMenu;
    private final ScreenContainerData containerData;
    protected Button closeButton = null;
    protected float xMouse;
    protected float yMouse;
    protected int bottomPos;
    protected int buttonLeftPos;
    protected int buttonTopPos;
    protected int contentLeftPos;
    protected int contentTopPos;
    protected int rightPos;
    private boolean isInitialized = false;

    public TestScreen(T menu, Inventory inventory, Component component) {
        super(menu, inventory, component);
        this.testMenu = (TestMenu)((Object)menu);
        this.containerData = this.testMenu.getContainerData();
        this.minecraftInstance = Minecraft.m_91087_();
        log.info("TestScreen created with menu: {} and component: {} and data: {}", menu, (Object)component, (Object)this.testMenu.getContainerData());
    }

    protected void define() {
        log.info("Define Container data with {}, {} and {}", (Object)this.containerData.getNpcUUID(), (Object)this.containerData.getDialogUUID(), (Object)this.containerData.getPageIndex());
    }

    protected void m_181908_() {
        super.m_181908_();
        if (!this.isInitialized && this.containerData.isSynced()) {
            this.define();
            this.isInitialized = true;
        }
    }

    protected void m_7856_() {
        super.m_7856_();
        this.f_97727_ = 243;
        this.f_97726_ = 318;
        this.f_97728_ = 8;
        this.f_97729_ = 7;
        this.f_97736_ = (this.f_96544_ - this.f_97727_) / 2 + 2;
        this.f_97735_ = (this.f_96543_ - this.f_97726_) / 2;
        this.rightPos = this.f_97735_ + this.f_97726_;
        this.bottomPos = this.f_97736_ + this.f_97727_;
        this.buttonLeftPos = this.f_97735_ + 17;
        this.buttonTopPos = this.f_97736_ + 17;
        this.contentLeftPos = this.f_97735_ + 7;
        this.contentTopPos = this.f_97736_ + 43;
        this.closeButton = (Button)this.m_142416_((GuiEventListener)new CloseButton(this.rightPos - 15, this.f_97736_ + 4, onPress -> this.closeScreen()));
        log.info("TestScreen initialized with {}, {} and {}", (Object)this.containerData.getNpcUUID(), (Object)this.containerData.getDialogUUID(), (Object)this.containerData.getPageIndex());
    }

    public void closeScreen() {
        if (this.minecraftInstance != null) {
            this.minecraftInstance.m_91152_(null);
        }
    }

    protected void m_7286_(GuiGraphics guiGraphics, float partialTicks, int mouseX, int mouseY) {
        RenderSystem.setShader(GameRenderer::m_172817_);
        RenderSystem.setShaderColor((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        RenderSystem.setShaderTexture((int)0, (ResourceLocation)Constants.TEXTURE_DEMO_BACKGROUND);
        guiGraphics.m_280218_(Constants.TEXTURE_DEMO_BACKGROUND, this.f_97735_, this.f_97736_, 0, 0, 210, 160);
        guiGraphics.m_280218_(Constants.TEXTURE_DEMO_BACKGROUND, this.f_97735_ + 153, this.f_97736_, 132, 0, 120, 160);
        guiGraphics.m_280218_(Constants.TEXTURE_DEMO_BACKGROUND, this.f_97735_, this.f_97736_ + 77, 0, 5, 210, 170);
        guiGraphics.m_280218_(Constants.TEXTURE_DEMO_BACKGROUND, this.f_97735_ + 153, this.f_97736_ + 77, 132, 5, 120, 170);
    }

    public void m_88315_(GuiGraphics guiGraphics, int x, int y, float partialTicks) {
        super.m_88315_(guiGraphics, x, y, partialTicks);
        if (!this.isInitialized) {
            return;
        }
        Text.drawString(guiGraphics, this.f_96547_, this.containerData.getNpcUUID().toString(), this.f_97735_ + 8, this.f_97736_ + 16, 0xFFFFFF);
    }
}

