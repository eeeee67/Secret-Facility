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
import de.markusbordihn.easynpc.menu.configuration.action.DialogActionConfigurationMenu;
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
public class DialogActionConfigurationScreen
extends ActionConfigurationScreen<DialogActionConfigurationMenu> {
    protected EditBox onOpenDialogActionBox;
    protected Checkbox onOpenDialogActionExecuteAsUserCheckbox;
    protected Checkbox onOpenDialogActionDebugCheckbox;
    protected Button onOpenDialogActionSaveButton;
    protected EditBox onCloseDialogActionBox;
    protected Checkbox onCloseDialogActionExecuteAsUserCheckbox;
    protected Checkbox onCloseDialogActionDebugCheckbox;
    protected Button onCloseDialogActionSaveButton;
    protected EditBox onButtonClickActionBox;
    protected Checkbox onButtonClickActionExecuteAsUserCheckbox;
    protected Checkbox onButtonClickActionDebugCheckbox;
    protected Button onButtonClickActionSaveButton;
    private ActionDataEntry lastOpenDialogActionDataEntry;
    private ActionDataEntry lastCloseDialogActionDataEntry;
    private ActionDataEntry lastButtonClickActionDataEntry;

    public DialogActionConfigurationScreen(DialogActionConfigurationMenu menu, Inventory inventory, Component component) {
        super(menu, inventory, component);
    }

    public void validateOpenDialogAction() {
        ActionDataEntry actionDataEntry = new ActionDataEntry(ActionType.COMMAND, this.onOpenDialogActionBox.m_94155_(), this.onOpenDialogActionExecuteAsUserCheckbox.selected(), this.onOpenDialogActionDebugCheckbox.selected());
        this.onOpenDialogActionSaveButton.f_93623_ = !actionDataEntry.equals(this.lastOpenDialogActionDataEntry);
    }

    public void validateCloseDialogAction() {
        ActionDataEntry actionDataEntry = new ActionDataEntry(ActionType.COMMAND, this.onCloseDialogActionBox.m_94155_(), this.onCloseDialogActionExecuteAsUserCheckbox.selected(), this.onCloseDialogActionDebugCheckbox.selected());
        this.onCloseDialogActionSaveButton.f_93623_ = !actionDataEntry.equals(this.lastCloseDialogActionDataEntry);
    }

    public void validateButtonClickAction() {
        ActionDataEntry actionDataEntry = new ActionDataEntry(ActionType.COMMAND, this.onButtonClickActionBox.m_94155_(), this.onButtonClickActionExecuteAsUserCheckbox.selected(), this.onButtonClickActionDebugCheckbox.selected());
        this.onButtonClickActionSaveButton.f_93623_ = !actionDataEntry.equals(this.lastButtonClickActionDataEntry);
    }

    @Override
    public void m_7856_() {
        ActionDataEntry onButtonClickActionDataEntry;
        ActionDataEntry closeDialogActionDataEntry;
        ActionDataEntry openDialogActionDataEntry;
        super.m_7856_();
        this.dialogActionButton.f_93623_ = false;
        int openDialogActionTop = this.f_97736_ + 50;
        this.lastOpenDialogActionDataEntry = openDialogActionDataEntry = this.actionDataSet.getActionEvent(ActionEventType.ON_OPEN_DIALOG);
        this.onOpenDialogActionBox = (EditBox)this.m_142416_((GuiEventListener)this.actionEditBox(this.contentLeftPos, openDialogActionTop, openDialogActionDataEntry));
        this.onOpenDialogActionBox.m_94151_(consumer -> this.validateOpenDialogAction());
        this.onOpenDialogActionExecuteAsUserCheckbox = (Checkbox)this.m_142416_((GuiEventListener)new Checkbox(this.contentLeftPos + 80, openDialogActionTop + 18, "execute_as_player", openDialogActionDataEntry != null && openDialogActionDataEntry.shouldExecuteAsUser(), checkbox -> this.validateOpenDialogAction()));
        this.onOpenDialogActionDebugCheckbox = (Checkbox)this.m_142416_((GuiEventListener)new Checkbox(this.contentLeftPos + 215, openDialogActionTop + 18, "debug", openDialogActionDataEntry != null && openDialogActionDataEntry.isDebugEnabled(), checkbox -> this.validateOpenDialogAction()));
        this.onOpenDialogActionSaveButton = (Button)this.m_142416_((GuiEventListener)new SaveButton(this.onOpenDialogActionBox.m_252754_() + this.onOpenDialogActionBox.m_5711_() + 5, openDialogActionTop - 1, onPress -> {
            ActionDataEntry actionDataEntry = new ActionDataEntry(ActionType.COMMAND, this.onOpenDialogActionBox.m_94155_(), this.onOpenDialogActionExecuteAsUserCheckbox.selected(), this.onOpenDialogActionDebugCheckbox.selected());
            ServerNetworkMessageHandler.actionEventChange(this.uuid, ActionEventType.ON_OPEN_DIALOG, actionDataEntry);
            this.lastOpenDialogActionDataEntry = actionDataEntry;
            this.onOpenDialogActionSaveButton.f_93623_ = false;
        }));
        this.onOpenDialogActionSaveButton.f_93623_ = false;
        int closeDialogActionTop = this.f_97736_ + 100;
        this.lastCloseDialogActionDataEntry = closeDialogActionDataEntry = this.actionDataSet.getActionEvent(ActionEventType.ON_CLOSE_DIALOG);
        this.onCloseDialogActionBox = (EditBox)this.m_142416_((GuiEventListener)this.actionEditBox(this.contentLeftPos, closeDialogActionTop, closeDialogActionDataEntry));
        this.onCloseDialogActionBox.m_94151_(consumer -> this.validateCloseDialogAction());
        this.onCloseDialogActionExecuteAsUserCheckbox = (Checkbox)this.m_142416_((GuiEventListener)new Checkbox(this.contentLeftPos + 80, closeDialogActionTop + 18, "execute_as_player", closeDialogActionDataEntry != null && closeDialogActionDataEntry.shouldExecuteAsUser(), checkbox -> this.validateCloseDialogAction()));
        this.onCloseDialogActionDebugCheckbox = (Checkbox)this.m_142416_((GuiEventListener)new Checkbox(this.contentLeftPos + 215, closeDialogActionTop + 18, "debug", closeDialogActionDataEntry != null && closeDialogActionDataEntry.isDebugEnabled(), checkbox -> this.validateCloseDialogAction()));
        this.onCloseDialogActionSaveButton = (Button)this.m_142416_((GuiEventListener)new SaveButton(this.onCloseDialogActionBox.m_252754_() + this.onCloseDialogActionBox.m_5711_() + 5, closeDialogActionTop - 1, onPress -> {
            ActionDataEntry actionDataEntry = new ActionDataEntry(ActionType.COMMAND, this.onCloseDialogActionBox.m_94155_(), this.onCloseDialogActionExecuteAsUserCheckbox.selected(), this.onCloseDialogActionDebugCheckbox.selected());
            ServerNetworkMessageHandler.actionEventChange(this.uuid, ActionEventType.ON_CLOSE_DIALOG, actionDataEntry);
            this.lastCloseDialogActionDataEntry = actionDataEntry;
            this.onCloseDialogActionSaveButton.f_93623_ = false;
        }));
        this.onCloseDialogActionSaveButton.f_93623_ = false;
        int onButtonClickActionTop = this.f_97736_ + 150;
        this.lastButtonClickActionDataEntry = onButtonClickActionDataEntry = this.actionDataSet.getActionEvent(ActionEventType.ON_BUTTON_CLICK);
        this.onButtonClickActionBox = (EditBox)this.m_142416_((GuiEventListener)this.actionEditBox(this.contentLeftPos, onButtonClickActionTop, onButtonClickActionDataEntry));
        this.onButtonClickActionBox.m_94151_(consumer -> this.validateButtonClickAction());
        this.onButtonClickActionExecuteAsUserCheckbox = (Checkbox)this.m_142416_((GuiEventListener)new Checkbox(this.contentLeftPos + 80, onButtonClickActionTop + 18, "execute_as_player", onButtonClickActionDataEntry != null && onButtonClickActionDataEntry.shouldExecuteAsUser(), checkbox -> this.validateButtonClickAction()));
        this.onButtonClickActionDebugCheckbox = (Checkbox)this.m_142416_((GuiEventListener)new Checkbox(this.contentLeftPos + 215, onButtonClickActionTop + 18, "debug", onButtonClickActionDataEntry != null && onButtonClickActionDataEntry.isDebugEnabled(), checkbox -> this.validateButtonClickAction()));
        this.onButtonClickActionSaveButton = (Button)this.m_142416_((GuiEventListener)new SaveButton(this.onButtonClickActionBox.m_252754_() + this.onButtonClickActionBox.m_5711_() + 5, onButtonClickActionTop - 1, onPress -> {
            ActionDataEntry actionDataEntry = new ActionDataEntry(ActionType.COMMAND, this.onButtonClickActionBox.m_94155_(), this.onButtonClickActionExecuteAsUserCheckbox.selected(), this.onButtonClickActionDebugCheckbox.selected());
            ServerNetworkMessageHandler.actionEventChange(this.uuid, ActionEventType.ON_BUTTON_CLICK, actionDataEntry);
            this.lastButtonClickActionDataEntry = actionDataEntry;
            this.onButtonClickActionSaveButton.f_93623_ = false;
        }));
        this.onButtonClickActionSaveButton.f_93623_ = false;
    }

    @Override
    public void m_88315_(GuiGraphics guiGraphics, int x, int y, float partialTicks) {
        super.m_88315_(guiGraphics, x, y, partialTicks);
        Text.drawConfigString(guiGraphics, this.f_96547_, "on_open_dialog", this.contentLeftPos, this.onOpenDialogActionSaveButton.m_252907_() - 10, 0);
        Text.drawConfigString(guiGraphics, this.f_96547_, "on_close_dialog", this.contentLeftPos, this.onCloseDialogActionSaveButton.m_252907_() - 10, 0);
        Text.drawConfigString(guiGraphics, this.f_96547_, "on_button_click", this.contentLeftPos, this.onButtonClickActionSaveButton.m_252907_() - 10, 0);
    }
}

