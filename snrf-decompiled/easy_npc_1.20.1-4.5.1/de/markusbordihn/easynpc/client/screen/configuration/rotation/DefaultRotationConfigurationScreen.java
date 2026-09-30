/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphics
 *  net.minecraft.client.gui.components.Button
 *  net.minecraft.client.gui.components.events.GuiEventListener
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.network.chat.Component
 *  net.minecraft.world.entity.player.Inventory
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 *  net.minecraftforge.client.event.ScreenEvent$BackgroundRendered
 *  net.minecraftforge.common.MinecraftForge
 *  net.minecraftforge.eventbus.api.Event
 */
package de.markusbordihn.easynpc.client.screen.configuration.rotation;

import de.markusbordihn.easynpc.Constants;
import de.markusbordihn.easynpc.client.screen.components.Checkbox;
import de.markusbordihn.easynpc.client.screen.components.SliderButton;
import de.markusbordihn.easynpc.client.screen.components.Text;
import de.markusbordihn.easynpc.client.screen.components.TextButton;
import de.markusbordihn.easynpc.client.screen.configuration.rotation.RotationConfigurationScreen;
import de.markusbordihn.easynpc.data.model.ModelPart;
import de.markusbordihn.easynpc.data.rotation.CustomRotation;
import de.markusbordihn.easynpc.entity.easynpc.data.ModelData;
import de.markusbordihn.easynpc.menu.configuration.rotation.DefaultRotationConfigurationMenu;
import de.markusbordihn.easynpc.network.ServerNetworkMessageHandler;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.client.event.ScreenEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.Event;

@OnlyIn(value=Dist.CLIENT)
public class DefaultRotationConfigurationScreen
extends RotationConfigurationScreen<DefaultRotationConfigurationMenu> {
    protected final ModelData<?> modelData = this.easyNPC.getEasyNPCModelData();
    protected Button rootRotationXResetButton;
    protected Button rootRotationYResetButton;
    protected Button rootRotationZResetButton;
    protected SliderButton rootRotationXSliderButton;
    protected SliderButton rootRotationYSliderButton;
    protected SliderButton rootRotationZSliderButton;
    protected Checkbox rootRotationCheckbox;
    protected float rootRotationX = 0.0f;
    protected float rootRotationY = 0.0f;
    protected float rootRotationZ = 0.0f;

    public DefaultRotationConfigurationScreen(DefaultRotationConfigurationMenu menu, Inventory inventory, Component component) {
        super(menu, inventory, component);
    }

    @Override
    public void m_7856_() {
        super.m_7856_();
        this.defaultRotationButton.f_93623_ = false;
        CustomRotation rootRotations = this.modelData.getModelRootRotation();
        this.rootRotationX = rootRotations.m_123156_();
        this.rootRotationY = rootRotations.m_123157_();
        this.rootRotationZ = rootRotations.m_123158_();
        this.rootRotationXSliderButton = (SliderButton)this.m_142416_((GuiEventListener)new SliderButton(this.contentLeftPos, this.contentTopPos, 60, "rootRotationX", (float)Math.toDegrees(rootRotations.m_123156_()), SliderButton.Type.DEGREE, slider -> {
            this.rootRotationX = (float)Math.toRadians(slider.getTargetValue());
            ServerNetworkMessageHandler.rotationChange(this.uuid, ModelPart.ROOT, new CustomRotation(this.rootRotationX, this.rootRotationY, this.rootRotationZ));
        }));
        this.rootRotationXResetButton = (Button)this.m_142416_((GuiEventListener)new TextButton(this.rootRotationXSliderButton.m_252754_() + this.rootRotationXSliderButton.m_5711_(), this.contentTopPos, 10, (Component)Component.m_237113_((String)"\u21ba"), button -> {
            this.rootRotationX = 0.0f;
            this.rootRotationXSliderButton.reset();
        }));
        this.rootRotationYSliderButton = (SliderButton)this.m_142416_((GuiEventListener)new SliderButton(this.rootRotationXResetButton.m_252754_() + this.rootRotationXResetButton.m_5711_() + 5, this.contentTopPos, 60, "rootRotationY", (float)Math.toDegrees(rootRotations.m_123157_()), SliderButton.Type.DEGREE, slider -> {
            this.rootRotationY = (float)Math.toRadians(slider.getTargetValue());
            ServerNetworkMessageHandler.rotationChange(this.uuid, ModelPart.ROOT, new CustomRotation(this.rootRotationX, this.rootRotationY, this.rootRotationZ));
        }));
        this.rootRotationYResetButton = (Button)this.m_142416_((GuiEventListener)new TextButton(this.rootRotationYSliderButton.m_252754_() + this.rootRotationYSliderButton.m_5711_(), this.contentTopPos, 10, (Component)Component.m_237113_((String)"\u21ba"), button -> {
            this.rootRotationY = 0.0f;
            this.rootRotationYSliderButton.reset();
        }));
        this.rootRotationZSliderButton = (SliderButton)this.m_142416_((GuiEventListener)new SliderButton(this.rootRotationYResetButton.m_252754_() + this.rootRotationYResetButton.m_5711_() + 5, this.contentTopPos, 60, "rootRotationZ", (float)Math.toDegrees(rootRotations.m_123158_()), SliderButton.Type.DEGREE, slider -> {
            this.rootRotationZ = (float)Math.toRadians(slider.getTargetValue());
            ServerNetworkMessageHandler.rotationChange(this.uuid, ModelPart.ROOT, new CustomRotation(this.rootRotationX, this.rootRotationY, this.rootRotationZ));
        }));
        this.rootRotationZResetButton = (Button)this.m_142416_((GuiEventListener)new TextButton(this.rootRotationZSliderButton.m_252754_() + this.rootRotationZSliderButton.m_5711_(), this.contentTopPos, 10, (Component)Component.m_237113_((String)"\u21ba"), button -> {
            this.rootRotationZ = 0.0f;
            this.rootRotationZSliderButton.reset();
        }));
        this.rootRotationCheckbox = (Checkbox)this.m_142416_((GuiEventListener)new Checkbox(this.rootRotationZResetButton.m_252754_() + this.rootRotationZResetButton.m_5711_() + 5, this.contentTopPos + 2, "lock_rotation", this.modelData.getModelLockRotation(), checkbox -> ServerNetworkMessageHandler.modelLockRotationChange(this.uuid, checkbox.selected())));
    }

    @Override
    public void m_88315_(GuiGraphics guiGraphics, int x, int y, float partialTicks) {
        super.m_88315_(guiGraphics, x, y, partialTicks);
        Text.drawString(guiGraphics, this.f_96547_, "Rotation X", this.rootRotationXSliderButton.m_252754_() + 5, this.rootRotationXSliderButton.m_252907_() + 25);
        Text.drawString(guiGraphics, this.f_96547_, "Rotation Y", this.rootRotationYSliderButton.m_252754_() + 5, this.rootRotationYSliderButton.m_252907_() + 25);
        Text.drawString(guiGraphics, this.f_96547_, "Rotation Z", this.rootRotationZSliderButton.m_252754_() + 5, this.rootRotationZSliderButton.m_252907_() + 25);
    }

    public void m_280273_(GuiGraphics guiGraphics) {
        if (this.clientLevel != null) {
            guiGraphics.m_280024_(0, 0, this.f_96543_, this.f_96544_, 0x55000000, 0x55000000);
            MinecraftForge.EVENT_BUS.post((Event)new ScreenEvent.BackgroundRendered((Screen)this, guiGraphics));
        }
    }

    @Override
    protected void m_7286_(GuiGraphics guiGraphics, float partialTicks, int mouseX, int mouseY) {
        guiGraphics.m_280218_(Constants.TEXTURE_DEMO_BACKGROUND, this.f_97735_, this.f_97736_, 0, 0, 250, 70);
        guiGraphics.m_280218_(Constants.TEXTURE_DEMO_BACKGROUND, this.f_97735_ + 243, this.f_97736_, 195, 0, 57, 70);
        guiGraphics.m_280218_(Constants.TEXTURE_DEMO_BACKGROUND, this.f_97735_, this.f_97736_ + 22, 0, 105, 250, 70);
        guiGraphics.m_280218_(Constants.TEXTURE_DEMO_BACKGROUND, this.f_97735_ + 243, this.f_97736_ + 22, 195, 105, 57, 70);
    }
}

