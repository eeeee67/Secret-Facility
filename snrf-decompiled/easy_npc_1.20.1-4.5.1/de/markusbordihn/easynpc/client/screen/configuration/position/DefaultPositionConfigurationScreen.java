/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphics
 *  net.minecraft.client.gui.components.Button
 *  net.minecraft.client.gui.components.EditBox
 *  net.minecraft.client.gui.components.events.GuiEventListener
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.network.chat.Component
 *  net.minecraft.world.entity.player.Inventory
 *  net.minecraft.world.phys.Vec3
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 *  net.minecraftforge.client.event.ScreenEvent$BackgroundRendered
 *  net.minecraftforge.common.MinecraftForge
 *  net.minecraftforge.eventbus.api.Event
 */
package de.markusbordihn.easynpc.client.screen.configuration.position;

import de.markusbordihn.easynpc.Constants;
import de.markusbordihn.easynpc.client.screen.components.Checkbox;
import de.markusbordihn.easynpc.client.screen.components.Text;
import de.markusbordihn.easynpc.client.screen.components.TextButton;
import de.markusbordihn.easynpc.client.screen.components.TextField;
import de.markusbordihn.easynpc.client.screen.configuration.position.PositionConfigurationScreen;
import de.markusbordihn.easynpc.data.attribute.EntityAttribute;
import de.markusbordihn.easynpc.entity.easynpc.data.AttributeData;
import de.markusbordihn.easynpc.menu.configuration.position.DefaultPositionConfigurationMenu;
import de.markusbordihn.easynpc.network.ServerNetworkMessageHandler;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.client.event.ScreenEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.Event;

@OnlyIn(value=Dist.CLIENT)
public class DefaultPositionConfigurationScreen
extends PositionConfigurationScreen<DefaultPositionConfigurationMenu> {
    private static final float POSITION_STEPS = 0.5f;
    protected EditBox positionXBox;
    protected EditBox positionYBox;
    protected EditBox positionZBox;
    protected Checkbox positionFreefallCheckbox;
    protected double positionX = 0.0;
    protected double positionY = 0.0;
    protected double positionZ = 0.0;
    protected Button positionXMinusButton;
    protected Button positionXPlusButton;
    protected Button positionYMinusButton;
    protected Button positionYPlusButton;
    protected Button positionZMinusButton;
    protected Button positionZPlusButton;

    public DefaultPositionConfigurationScreen(DefaultPositionConfigurationMenu menu, Inventory inventory, Component component) {
        super(menu, inventory, component);
    }

    @Override
    public void m_7856_() {
        super.m_7856_();
        this.defaultPositionButton.f_93623_ = false;
        Vec3 entityPosition = this.easyNPC.getEntity().m_20182_();
        this.positionX = entityPosition.f_82479_;
        this.positionY = entityPosition.f_82480_;
        this.positionZ = entityPosition.f_82481_;
        this.positionXBox = (EditBox)this.m_142416_((GuiEventListener)new TextField(this.f_96547_, this.contentLeftPos + 15, this.contentTopPos + 5, 60));
        this.positionXBox.m_94199_(8);
        this.positionXBox.m_94144_(String.valueOf(this.positionX));
        this.positionXBox.m_94151_(consumer -> {
            Double newPositionX = DefaultPositionConfigurationScreen.getDoubleValue(this.positionXBox.m_94155_());
            if (newPositionX != null) {
                this.positionX = newPositionX;
                ServerNetworkMessageHandler.positionChange(this.uuid, new Vec3(this.positionX, this.positionY, this.positionZ));
            }
        });
        this.positionXMinusButton = (Button)this.m_142416_((GuiEventListener)new TextButton(this.positionXBox.m_252754_() - 15, this.positionXBox.m_252907_(), 15, "-", button -> {
            this.positionX -= 0.5;
            this.positionXBox.m_94144_(String.valueOf(this.positionX));
        }));
        this.positionXPlusButton = (Button)this.m_142416_((GuiEventListener)new TextButton(this.positionXBox.m_252754_() + this.positionXBox.m_5711_() + 1, this.positionXBox.m_252907_(), 15, "+", button -> {
            this.positionX += 0.5;
            this.positionXBox.m_94144_(String.valueOf(this.positionX));
        }));
        this.positionYBox = (EditBox)this.m_142416_((GuiEventListener)new TextField(this.f_96547_, this.contentLeftPos + 111, this.contentTopPos + 5, 60));
        this.positionYBox.m_94199_(8);
        this.positionYBox.m_94144_(String.valueOf(this.positionY));
        this.positionYBox.m_94151_(consumer -> {
            Double newPositionY = DefaultPositionConfigurationScreen.getDoubleValue(this.positionYBox.m_94155_());
            if (newPositionY != null) {
                this.positionY = newPositionY;
                ServerNetworkMessageHandler.positionChange(this.uuid, new Vec3(this.positionX, this.positionY, this.positionZ));
            }
        });
        this.positionYMinusButton = (Button)this.m_142416_((GuiEventListener)new TextButton(this.positionYBox.m_252754_() - 15, this.positionYBox.m_252907_(), 15, (Component)Component.m_237113_((String)"-"), button -> {
            this.positionY -= 0.5;
            this.positionYBox.m_94144_(String.valueOf(this.positionY));
        }));
        this.positionYPlusButton = (Button)this.m_142416_((GuiEventListener)new TextButton(this.positionYBox.m_252754_() + this.positionYBox.m_5711_() + 1, this.positionYBox.m_252907_(), 15, (Component)Component.m_237113_((String)"+"), button -> {
            this.positionY += 0.5;
            this.positionYBox.m_94144_(String.valueOf(this.positionY));
        }));
        this.positionZBox = (EditBox)this.m_142416_((GuiEventListener)new TextField(this.f_96547_, this.contentLeftPos + 207, this.contentTopPos + 5, 60));
        this.positionZBox.m_94199_(8);
        this.positionZBox.m_94144_(String.valueOf(this.positionZ));
        this.positionZBox.m_94151_(consumer -> {
            Double newPositionZ = DefaultPositionConfigurationScreen.getDoubleValue(this.positionZBox.m_94155_());
            if (newPositionZ != null) {
                this.positionZ = newPositionZ;
                ServerNetworkMessageHandler.positionChange(this.uuid, new Vec3(this.positionX, this.positionY, this.positionZ));
            }
        });
        this.positionZMinusButton = (Button)this.m_142416_((GuiEventListener)new TextButton(this.positionZBox.m_252754_() - 15, this.positionZBox.m_252907_(), 15, (Component)Component.m_237113_((String)"-"), button -> {
            this.positionZ -= 0.5;
            this.positionZBox.m_94144_(String.valueOf(this.positionZ));
        }));
        this.positionZPlusButton = (Button)this.m_142416_((GuiEventListener)new TextButton(this.positionZBox.m_252754_() + this.positionZBox.m_5711_() + 1, this.positionZBox.m_252907_(), 15, (Component)Component.m_237113_((String)"+"), button -> {
            this.positionZ += 0.5;
            this.positionZBox.m_94144_(String.valueOf(this.positionZ));
        }));
        AttributeData attributeData = this.easyNPC.getEasyNPCAttributeData();
        this.positionFreefallCheckbox = (Checkbox)this.m_142416_((GuiEventListener)new Checkbox(this.contentLeftPos + 200, this.f_97736_ + 18, "free_fall", attributeData.getAttributeFreefall(), checkbox -> ServerNetworkMessageHandler.entityAttributeChange(this.uuid, EntityAttribute.FREEFALL, checkbox.selected())));
    }

    @Override
    public void m_88315_(GuiGraphics guiGraphics, int x, int y, float partialTicks) {
        super.m_88315_(guiGraphics, x, y, partialTicks);
        Text.drawString(guiGraphics, this.f_96547_, "Position X", this.positionXBox.m_252754_() + 5, this.positionXBox.m_252907_() - 10);
        Text.drawString(guiGraphics, this.f_96547_, "Position Y", this.positionYBox.m_252754_() + 5, this.positionYBox.m_252907_() - 10);
        Text.drawString(guiGraphics, this.f_96547_, "Position Z", this.positionZBox.m_252754_() + 5, this.positionZBox.m_252907_() - 10);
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
        guiGraphics.m_280218_(Constants.TEXTURE_DEMO_BACKGROUND, this.f_97735_, this.f_97736_ + 22, 0, 115, 250, 60);
        guiGraphics.m_280218_(Constants.TEXTURE_DEMO_BACKGROUND, this.f_97735_ + 243, this.f_97736_ + 22, 195, 115, 57, 60);
    }
}

