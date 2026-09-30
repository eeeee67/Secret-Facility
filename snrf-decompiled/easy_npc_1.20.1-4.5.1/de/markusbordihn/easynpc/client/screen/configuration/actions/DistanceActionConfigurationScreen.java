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
import de.markusbordihn.easynpc.menu.configuration.action.DistanceActionConfigurationMenu;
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
public class DistanceActionConfigurationScreen
extends ActionConfigurationScreen<DistanceActionConfigurationMenu> {
    protected EditBox onNearActionBox;
    protected Checkbox onNearActionExecuteAsUserCheckbox;
    protected Checkbox onNearActionDebugCheckbox;
    protected Button onNearActionSaveButton;
    protected EditBox onCloseActionBox;
    protected Checkbox onCloseActionExecuteAsUserCheckbox;
    protected Checkbox onCloseActionDebugCheckbox;
    protected Button onCloseActionSaveButton;
    protected EditBox onVeryCloseActionBox;
    protected Checkbox onVeryCloseActionExecuteAsUserCheckbox;
    protected Checkbox onVeryCloseActionDebugCheckbox;
    protected Button onVeryCloseActionSaveButton;
    protected EditBox onTouchActionBox;
    protected Checkbox onTouchActionExecuteAsUserCheckbox;
    protected Checkbox onTouchActionDebugCheckbox;
    protected Button onTouchActionSaveButton;
    private ActionDataEntry lastNearActionDataEntry;
    private ActionDataEntry lastCloseActionDataEntry;
    private ActionDataEntry lastVeryCloseActionDataEntry;
    private ActionDataEntry lastTouchActionDataEntry;

    public DistanceActionConfigurationScreen(DistanceActionConfigurationMenu menu, Inventory inventory, Component component) {
        super(menu, inventory, component);
    }

    public void validateNearAction() {
        ActionDataEntry actionDataEntry = new ActionDataEntry(ActionType.COMMAND, this.onNearActionBox.m_94155_(), this.onNearActionExecuteAsUserCheckbox.selected(), this.onNearActionDebugCheckbox.selected());
        this.onNearActionSaveButton.f_93623_ = !actionDataEntry.equals(this.lastNearActionDataEntry);
    }

    public void validateCloseAction() {
        ActionDataEntry actionDataEntry = new ActionDataEntry(ActionType.COMMAND, this.onCloseActionBox.m_94155_(), this.onCloseActionExecuteAsUserCheckbox.selected(), this.onCloseActionDebugCheckbox.selected());
        this.onCloseActionSaveButton.f_93623_ = !actionDataEntry.equals(this.lastCloseActionDataEntry);
    }

    public void validateVeryCloseAction() {
        ActionDataEntry actionDataEntry = new ActionDataEntry(ActionType.COMMAND, this.onVeryCloseActionBox.m_94155_(), this.onVeryCloseActionExecuteAsUserCheckbox.selected(), this.onVeryCloseActionDebugCheckbox.selected());
        this.onVeryCloseActionSaveButton.f_93623_ = !actionDataEntry.equals(this.lastVeryCloseActionDataEntry);
    }

    public void validateTouchAction() {
        ActionDataEntry actionDataEntry = new ActionDataEntry(ActionType.COMMAND, this.onTouchActionBox.m_94155_(), this.onTouchActionExecuteAsUserCheckbox.selected(), this.onTouchActionDebugCheckbox.selected());
        this.onTouchActionSaveButton.f_93623_ = !actionDataEntry.equals(this.lastTouchActionDataEntry);
    }

    @Override
    public void m_7856_() {
        ActionDataEntry touchActionDataEntry;
        ActionDataEntry veryCloseActionDataEntry;
        ActionDataEntry closeActionDataEntry;
        ActionDataEntry nearActionDataEntry;
        super.m_7856_();
        this.distanceActionButton.f_93623_ = false;
        int nearActionTop = this.f_97736_ + 50;
        this.lastNearActionDataEntry = nearActionDataEntry = this.actionDataSet.getActionEvent(ActionEventType.ON_DISTANCE_NEAR);
        this.onNearActionBox = (EditBox)this.m_142416_((GuiEventListener)this.actionEditBox(this.contentLeftPos, nearActionTop, nearActionDataEntry));
        this.onNearActionBox.m_94151_(consumer -> this.validateNearAction());
        this.onNearActionExecuteAsUserCheckbox = (Checkbox)this.m_142416_((GuiEventListener)new Checkbox(this.contentLeftPos + 80, nearActionTop + 18, "execute_as_player", nearActionDataEntry != null && nearActionDataEntry.shouldExecuteAsUser(), checkbox -> this.validateNearAction()));
        this.onNearActionDebugCheckbox = (Checkbox)this.m_142416_((GuiEventListener)new Checkbox(this.contentLeftPos + 215, nearActionTop + 18, "debug", nearActionDataEntry != null && nearActionDataEntry.isDebugEnabled(), checkbox -> this.validateNearAction()));
        this.onNearActionSaveButton = (Button)this.m_142416_((GuiEventListener)new SaveButton(this.onNearActionBox.m_252754_() + this.onNearActionBox.m_5711_() + 5, nearActionTop - 1, onPress -> {
            ActionDataEntry actionDataEntry = new ActionDataEntry(ActionType.COMMAND, this.onNearActionBox.m_94155_(), this.onNearActionExecuteAsUserCheckbox.selected(), this.onNearActionDebugCheckbox.selected());
            ServerNetworkMessageHandler.actionEventChange(this.uuid, ActionEventType.ON_DISTANCE_NEAR, actionDataEntry);
            this.lastNearActionDataEntry = actionDataEntry;
            this.onNearActionSaveButton.f_93623_ = false;
        }));
        this.onNearActionSaveButton.f_93623_ = false;
        int closeActionTop = this.f_97736_ + 100;
        this.lastCloseActionDataEntry = closeActionDataEntry = this.actionDataSet.getActionEvent(ActionEventType.ON_DISTANCE_CLOSE);
        this.onCloseActionBox = (EditBox)this.m_142416_((GuiEventListener)this.actionEditBox(this.contentLeftPos, closeActionTop, closeActionDataEntry));
        this.onCloseActionBox.m_94151_(consumer -> this.validateCloseAction());
        this.onCloseActionExecuteAsUserCheckbox = (Checkbox)this.m_142416_((GuiEventListener)new Checkbox(this.contentLeftPos + 80, closeActionTop + 18, "execute_as_player", closeActionDataEntry != null && closeActionDataEntry.shouldExecuteAsUser(), checkbox -> this.validateCloseAction()));
        this.onCloseActionDebugCheckbox = (Checkbox)this.m_142416_((GuiEventListener)new Checkbox(this.contentLeftPos + 215, closeActionTop + 18, "debug", closeActionDataEntry != null && closeActionDataEntry.isDebugEnabled(), checkbox -> this.validateCloseAction()));
        this.onCloseActionSaveButton = (Button)this.m_142416_((GuiEventListener)new SaveButton(this.onCloseActionBox.m_252754_() + this.onCloseActionBox.m_5711_() + 5, closeActionTop - 1, onPress -> {
            ActionDataEntry actionDataEntry = new ActionDataEntry(ActionType.COMMAND, this.onCloseActionBox.m_94155_(), this.onCloseActionExecuteAsUserCheckbox.selected(), this.onCloseActionDebugCheckbox.selected());
            ServerNetworkMessageHandler.actionEventChange(this.uuid, ActionEventType.ON_DISTANCE_CLOSE, actionDataEntry);
            this.lastCloseActionDataEntry = actionDataEntry;
            this.onCloseActionSaveButton.f_93623_ = false;
        }));
        this.onCloseActionSaveButton.f_93623_ = false;
        int veryCloseActionTop = this.f_97736_ + 150;
        this.lastVeryCloseActionDataEntry = veryCloseActionDataEntry = this.actionDataSet.getActionEvent(ActionEventType.ON_DISTANCE_VERY_CLOSE);
        this.onVeryCloseActionBox = (EditBox)this.m_142416_((GuiEventListener)this.actionEditBox(this.contentLeftPos, veryCloseActionTop, veryCloseActionDataEntry));
        this.onVeryCloseActionBox.m_94151_(consumer -> this.validateVeryCloseAction());
        this.onVeryCloseActionExecuteAsUserCheckbox = (Checkbox)this.m_142416_((GuiEventListener)new Checkbox(this.contentLeftPos + 80, veryCloseActionTop + 18, "execute_as_player", veryCloseActionDataEntry != null && veryCloseActionDataEntry.shouldExecuteAsUser(), checkbox -> this.validateVeryCloseAction()));
        this.onVeryCloseActionDebugCheckbox = (Checkbox)this.m_142416_((GuiEventListener)new Checkbox(this.contentLeftPos + 215, veryCloseActionTop + 18, "debug", veryCloseActionDataEntry != null && veryCloseActionDataEntry.isDebugEnabled(), checkbox -> this.validateVeryCloseAction()));
        this.onVeryCloseActionSaveButton = (Button)this.m_142416_((GuiEventListener)new SaveButton(this.onVeryCloseActionBox.m_252754_() + this.onVeryCloseActionBox.m_5711_() + 5, veryCloseActionTop - 1, onPress -> {
            ActionDataEntry actionDataEntry = new ActionDataEntry(ActionType.COMMAND, this.onVeryCloseActionBox.m_94155_(), this.onVeryCloseActionExecuteAsUserCheckbox.selected(), this.onVeryCloseActionDebugCheckbox.selected());
            ServerNetworkMessageHandler.actionEventChange(this.uuid, ActionEventType.ON_DISTANCE_VERY_CLOSE, actionDataEntry);
            this.lastVeryCloseActionDataEntry = actionDataEntry;
            this.onVeryCloseActionSaveButton.f_93623_ = false;
        }));
        this.onVeryCloseActionSaveButton.f_93623_ = false;
        int touchActionTop = this.f_97736_ + 200;
        this.lastTouchActionDataEntry = touchActionDataEntry = this.actionDataSet.getActionEvent(ActionEventType.ON_DISTANCE_TOUCH);
        this.onTouchActionBox = (EditBox)this.m_142416_((GuiEventListener)this.actionEditBox(this.contentLeftPos, touchActionTop, touchActionDataEntry));
        this.onTouchActionBox.m_94151_(consumer -> this.validateTouchAction());
        this.onTouchActionExecuteAsUserCheckbox = (Checkbox)this.m_142416_((GuiEventListener)new Checkbox(this.contentLeftPos + 80, touchActionTop + 18, "execute_as_player", touchActionDataEntry != null && touchActionDataEntry.shouldExecuteAsUser(), checkbox -> this.validateTouchAction()));
        this.onTouchActionDebugCheckbox = (Checkbox)this.m_142416_((GuiEventListener)new Checkbox(this.contentLeftPos + 215, touchActionTop + 18, "debug", touchActionDataEntry != null && touchActionDataEntry.isDebugEnabled(), checkbox -> this.validateTouchAction()));
        this.onTouchActionSaveButton = (Button)this.m_142416_((GuiEventListener)new SaveButton(this.onTouchActionBox.m_252754_() + this.onTouchActionBox.m_5711_() + 5, touchActionTop - 1, onPress -> {
            ActionDataEntry actionDataEntry = new ActionDataEntry(ActionType.COMMAND, this.onTouchActionBox.m_94155_(), this.onTouchActionExecuteAsUserCheckbox.selected(), this.onTouchActionDebugCheckbox.selected());
            ServerNetworkMessageHandler.actionEventChange(this.uuid, ActionEventType.ON_DISTANCE_TOUCH, actionDataEntry);
            this.lastTouchActionDataEntry = actionDataEntry;
            this.onTouchActionSaveButton.f_93623_ = false;
        }));
        this.onTouchActionSaveButton.f_93623_ = false;
    }

    @Override
    public void m_88315_(GuiGraphics guiGraphics, int x, int y, float partialTicks) {
        super.m_88315_(guiGraphics, x, y, partialTicks);
        Text.drawConfigString(guiGraphics, this.f_96547_, "on_distance_near", this.contentLeftPos, this.onNearActionSaveButton.m_252907_() - 10, 0);
        Text.drawConfigString(guiGraphics, this.f_96547_, "on_distance_close", this.contentLeftPos, this.onCloseActionSaveButton.m_252907_() - 10, 0);
        Text.drawConfigString(guiGraphics, this.f_96547_, "on_distance_very_close", this.contentLeftPos, this.onVeryCloseActionSaveButton.m_252907_() - 10, 0);
        Text.drawConfigString(guiGraphics, this.f_96547_, "on_distance_touch", this.contentLeftPos, this.onTouchActionSaveButton.m_252907_() - 10, 0);
    }
}

