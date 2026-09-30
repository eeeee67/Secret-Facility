/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphics
 *  net.minecraft.client.gui.components.Button
 *  net.minecraft.client.gui.components.EditBox
 *  net.minecraft.client.gui.components.events.GuiEventListener
 *  net.minecraft.network.chat.Component
 *  net.minecraft.world.entity.player.Inventory
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 */
package de.markusbordihn.easynpc.client.screen.configuration.actions;

import de.markusbordihn.easynpc.client.screen.components.Checkbox;
import de.markusbordihn.easynpc.client.screen.components.SaveButton;
import de.markusbordihn.easynpc.client.screen.components.Text;
import de.markusbordihn.easynpc.client.screen.configuration.actions.ActionConfigurationScreen;
import de.markusbordihn.easynpc.data.action.ActionDataEntry;
import de.markusbordihn.easynpc.data.action.ActionEventType;
import de.markusbordihn.easynpc.data.action.ActionType;
import de.markusbordihn.easynpc.menu.configuration.action.BasicActionConfigurationMenu;
import de.markusbordihn.easynpc.network.ServerNetworkMessageHandler;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(value=Dist.CLIENT)
public class BasicActionConfigurationScreen
extends ActionConfigurationScreen<BasicActionConfigurationMenu> {
    protected EditBox onInteractionActionBox;
    protected Checkbox onInteractionActionExecuteAsUserCheckbox;
    protected Checkbox onInteractionActionDebugCheckbox;
    protected Button onInteractionActionSaveButton;
    protected EditBox onHurtActionBox;
    protected Checkbox onHurtActionExecuteAsUserCheckbox;
    protected Checkbox onHurtActionDebugCheckbox;
    protected Button onHurtActionSaveButton;
    protected EditBox onDeathActionBox;
    protected Checkbox onDeathActionExecuteAsUserCheckbox;
    protected Checkbox onDeathActionDebugCheckbox;
    protected Button onDeathActionSaveButton;
    private ActionDataEntry lastInteractionActionDataEntry;
    private ActionDataEntry lastHurtActionDataEntry;
    private ActionDataEntry lastDeathActionDataEntry;

    public BasicActionConfigurationScreen(BasicActionConfigurationMenu menu, Inventory inventory, Component component) {
        super(menu, inventory, component);
    }

    public void validateInteractionAction() {
        ActionDataEntry actionDataEntry = new ActionDataEntry(ActionType.COMMAND, this.onInteractionActionBox.m_94155_(), this.onInteractionActionExecuteAsUserCheckbox.selected(), this.onInteractionActionDebugCheckbox.selected());
        this.onInteractionActionSaveButton.f_93623_ = !actionDataEntry.equals(this.lastInteractionActionDataEntry);
    }

    public void validateOnHurtAction() {
        ActionDataEntry actionDataEntry = new ActionDataEntry(ActionType.COMMAND, this.onHurtActionBox.m_94155_(), this.onHurtActionExecuteAsUserCheckbox.selected(), this.onHurtActionDebugCheckbox.selected());
        this.onHurtActionSaveButton.f_93623_ = !actionDataEntry.equals(this.lastHurtActionDataEntry);
    }

    public void validateOnDeathAction() {
        ActionDataEntry actionDataEntry = new ActionDataEntry(ActionType.COMMAND, this.onDeathActionBox.m_94155_(), this.onDeathActionExecuteAsUserCheckbox.selected(), this.onDeathActionDebugCheckbox.selected());
        this.onDeathActionSaveButton.f_93623_ = !actionDataEntry.equals(this.lastDeathActionDataEntry);
    }

    @Override
    public void m_7856_() {
        ActionDataEntry onDeathActionDataEntry;
        ActionDataEntry onHurtActionDataEntry;
        ActionDataEntry interactionActionDataEntry;
        super.m_7856_();
        this.basicActionButton.f_93623_ = false;
        int interactionActionTop = this.f_97736_ + 50;
        this.lastInteractionActionDataEntry = interactionActionDataEntry = this.actionDataSet.getActionEvent(ActionEventType.ON_INTERACTION);
        this.onInteractionActionBox = (EditBox)this.m_142416_((GuiEventListener)this.actionEditBox(this.contentLeftPos, interactionActionTop, interactionActionDataEntry));
        this.onInteractionActionBox.m_94151_(consumer -> this.validateInteractionAction());
        this.onInteractionActionExecuteAsUserCheckbox = (Checkbox)this.m_142416_((GuiEventListener)new Checkbox(this.contentLeftPos + 80, interactionActionTop + 18, "execute_as_player", interactionActionDataEntry != null && interactionActionDataEntry.shouldExecuteAsUser(), checkbox -> this.validateInteractionAction()));
        this.onInteractionActionDebugCheckbox = (Checkbox)this.m_142416_((GuiEventListener)new Checkbox(this.contentLeftPos + 215, interactionActionTop + 18, "debug", interactionActionDataEntry != null && interactionActionDataEntry.isDebugEnabled(), checkbox -> this.validateInteractionAction()));
        this.onInteractionActionSaveButton = (Button)this.m_142416_((GuiEventListener)new SaveButton(this.onInteractionActionBox.m_252754_() + this.onInteractionActionBox.m_5711_() + 5, interactionActionTop - 1, onPress -> {
            ActionDataEntry actionDataEntry = new ActionDataEntry(ActionType.COMMAND, this.onInteractionActionBox.m_94155_(), this.onInteractionActionExecuteAsUserCheckbox.selected(), this.onInteractionActionDebugCheckbox.selected());
            ServerNetworkMessageHandler.actionEventChange(this.uuid, ActionEventType.ON_INTERACTION, actionDataEntry);
            this.lastInteractionActionDataEntry = actionDataEntry;
            this.onInteractionActionSaveButton.f_93623_ = false;
        }));
        this.onInteractionActionSaveButton.f_93623_ = false;
        int onHurtActionTop = interactionActionTop + 50;
        this.lastHurtActionDataEntry = onHurtActionDataEntry = this.actionDataSet.getActionEvent(ActionEventType.ON_HURT);
        this.onHurtActionBox = (EditBox)this.m_142416_((GuiEventListener)this.actionEditBox(this.contentLeftPos, onHurtActionTop, onHurtActionDataEntry));
        this.onHurtActionBox.m_94151_(consumer -> this.validateOnHurtAction());
        this.onHurtActionExecuteAsUserCheckbox = (Checkbox)this.m_142416_((GuiEventListener)new Checkbox(this.contentLeftPos + 80, onHurtActionTop + 18, "execute_as_player", onHurtActionDataEntry != null && onHurtActionDataEntry.shouldExecuteAsUser(), checkbox -> this.validateOnHurtAction()));
        this.onHurtActionDebugCheckbox = (Checkbox)this.m_142416_((GuiEventListener)new Checkbox(this.contentLeftPos + 215, onHurtActionTop + 18, "debug", onHurtActionDataEntry != null && onHurtActionDataEntry.isDebugEnabled(), checkbox -> this.validateOnHurtAction()));
        this.onHurtActionSaveButton = (Button)this.m_142416_((GuiEventListener)new SaveButton(this.onHurtActionBox.m_252754_() + this.onHurtActionBox.m_5711_() + 5, onHurtActionTop - 1, onPress -> {
            ActionDataEntry actionDataEntry = new ActionDataEntry(ActionType.COMMAND, this.onHurtActionBox.m_94155_(), this.onHurtActionExecuteAsUserCheckbox.selected(), this.onHurtActionDebugCheckbox.selected());
            ServerNetworkMessageHandler.actionEventChange(this.uuid, ActionEventType.ON_HURT, actionDataEntry);
            this.lastHurtActionDataEntry = actionDataEntry;
            this.onHurtActionSaveButton.f_93623_ = false;
        }));
        this.onHurtActionSaveButton.f_93623_ = false;
        int onDeathActionTop = onHurtActionTop + 50;
        this.lastDeathActionDataEntry = onDeathActionDataEntry = this.actionDataSet.getActionEvent(ActionEventType.ON_DEATH);
        this.onDeathActionBox = (EditBox)this.m_142416_((GuiEventListener)this.actionEditBox(this.contentLeftPos, onDeathActionTop, onDeathActionDataEntry));
        this.onDeathActionBox.m_94151_(consumer -> this.validateOnDeathAction());
        this.onDeathActionExecuteAsUserCheckbox = (Checkbox)this.m_142416_((GuiEventListener)new Checkbox(this.contentLeftPos + 80, onDeathActionTop + 18, "execute_as_player", onDeathActionDataEntry != null && onDeathActionDataEntry.shouldExecuteAsUser(), checkbox -> this.validateOnDeathAction()));
        this.onDeathActionDebugCheckbox = (Checkbox)this.m_142416_((GuiEventListener)new Checkbox(this.contentLeftPos + 215, onDeathActionTop + 18, "debug", onDeathActionDataEntry != null && onDeathActionDataEntry.isDebugEnabled(), checkbox -> this.validateOnDeathAction()));
        this.onDeathActionSaveButton = (Button)this.m_142416_((GuiEventListener)new SaveButton(this.onDeathActionBox.m_252754_() + this.onDeathActionBox.m_5711_() + 5, onDeathActionTop - 1, onPress -> {
            ActionDataEntry actionDataEntry = new ActionDataEntry(ActionType.COMMAND, this.onDeathActionBox.m_94155_(), this.onDeathActionExecuteAsUserCheckbox.selected(), this.onDeathActionDebugCheckbox.selected());
            ServerNetworkMessageHandler.actionEventChange(this.uuid, ActionEventType.ON_DEATH, actionDataEntry);
            this.lastDeathActionDataEntry = actionDataEntry;
            this.onDeathActionSaveButton.f_93623_ = false;
        }));
        this.onDeathActionSaveButton.f_93623_ = false;
    }

    @Override
    public void m_88315_(GuiGraphics guiGraphics, int x, int y, float partialTicks) {
        super.m_88315_(guiGraphics, x, y, partialTicks);
        Text.drawConfigString(guiGraphics, this.f_96547_, "on_interaction", this.contentLeftPos, this.onInteractionActionSaveButton.m_252907_() - 10, 0);
        Text.drawConfigString(guiGraphics, this.f_96547_, "on_hurt", this.contentLeftPos, this.onHurtActionSaveButton.m_252907_() - 10, 0);
        Text.drawConfigString(guiGraphics, this.f_96547_, "on_death", this.contentLeftPos, this.onDeathActionSaveButton.m_252907_() - 10, 0);
    }
}

