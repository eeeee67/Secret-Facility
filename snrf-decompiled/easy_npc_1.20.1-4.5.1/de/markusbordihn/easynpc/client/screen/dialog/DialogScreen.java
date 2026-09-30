/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.systems.RenderSystem
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.GuiGraphics
 *  net.minecraft.client.gui.components.Button
 *  net.minecraft.client.gui.components.events.GuiEventListener
 *  net.minecraft.client.renderer.GameRenderer
 *  net.minecraft.network.chat.Component
 *  net.minecraft.network.chat.FormattedText
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.util.FormattedCharSequence
 *  net.minecraft.world.entity.player.Inventory
 *  net.minecraft.world.entity.player.Player
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package de.markusbordihn.easynpc.client.screen.dialog;

import com.mojang.blaze3d.systems.RenderSystem;
import de.markusbordihn.easynpc.Constants;
import de.markusbordihn.easynpc.client.screen.EasyNPCScreen;
import de.markusbordihn.easynpc.client.screen.components.CloseButton;
import de.markusbordihn.easynpc.client.screen.components.SpriteButton;
import de.markusbordihn.easynpc.client.screen.components.Text;
import de.markusbordihn.easynpc.client.screen.components.TextButton;
import de.markusbordihn.easynpc.data.action.ActionEventType;
import de.markusbordihn.easynpc.data.dialog.DialogButtonData;
import de.markusbordihn.easynpc.data.dialog.DialogDataEntry;
import de.markusbordihn.easynpc.data.dialog.DialogScreenLayout;
import de.markusbordihn.easynpc.data.dialog.DialogUtils;
import de.markusbordihn.easynpc.menu.EasyNPCMenu;
import de.markusbordihn.easynpc.screen.ScreenHelper;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class DialogScreen<T extends EasyNPCMenu>
extends EasyNPCScreen<T> {
    protected static final Logger log = LogManager.getLogger((String)"Easy NPC");
    private static final int BUTTON_WIDTH = 126;
    private static final int MIDDLE_BUTTON_WIDTH = 200;
    private static final int LARGE_BUTTON_WIDTH = 250;
    private static final int MAX_NUMBER_OF_PIXEL_PER_LINE = 180;
    private static final int MAX_NUMBER_OF_DIALOG_LINES = 10;
    private static DialogScreenLayout dialogScreenLayout = DialogScreenLayout.UNKNOWN;
    protected final ArrayList<Button> dialogButtons = new ArrayList();
    protected Button closeButton = null;
    protected Button dialogForwardButton = null;
    protected Button dialogBackwardButton = null;
    protected String dialog;
    protected Component dialogComponent;
    protected int numberOfDialogLines = 1;
    protected int dialogPageIndex = 0;
    private List<FormattedCharSequence> cachedDialogComponents = Collections.emptyList();

    public DialogScreen(T menu, Inventory inventory, Component component) {
        super(menu, inventory, component);
    }

    private static void setDialogScreenLayout(DialogScreenLayout dialogScreenLayout) {
        DialogScreen.dialogScreenLayout = dialogScreenLayout;
    }

    protected void renderDialog(GuiGraphics guiGraphics) {
        RenderSystem.setShader(GameRenderer::m_172817_);
        RenderSystem.setShaderColor((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        RenderSystem.setShaderTexture((int)0, (ResourceLocation)Constants.TEXTURE_DIALOG);
        int dialogTopPosition = this.f_97736_ + 20;
        switch (dialogScreenLayout) {
            case COMPACT_TEXT_ONLY: 
            case COMPACT_TEXT_WITH_ONE_BUTTON: 
            case COMPACT_TEXT_WITH_TWO_BUTTONS: 
            case COMPACT_TEXT_WITH_TWO_LARGE_BUTTONS: 
            case COMPACT_TEXT_WITH_THREE_BUTTONS: 
            case COMPACT_TEXT_WITH_FOUR_BUTTONS: 
            case COMPACT_TEXT_WITH_FIVE_BUTTONS: 
            case COMPACT_TEXT_WITH_SIX_BUTTONS: {
                guiGraphics.m_280218_(Constants.TEXTURE_DIALOG, this.f_97735_ + 70, dialogTopPosition, 0, 120, 205, 78);
                break;
            }
            default: {
                guiGraphics.m_280218_(Constants.TEXTURE_DIALOG, this.f_97735_ + 70, dialogTopPosition, 0, 0, 205, 118);
            }
        }
        if (!this.cachedDialogComponents.isEmpty()) {
            for (int line = this.dialogPageIndex * 10; line < this.numberOfDialogLines && line < 10 * (this.dialogPageIndex + 1); ++line) {
                Objects.requireNonNull(this.f_96547_);
                int textTopPosition = dialogTopPosition + 6 + (line - this.dialogPageIndex * 10) * (9 + 2);
                FormattedCharSequence formattedCharSequence = this.cachedDialogComponents.get(line);
                Text.drawString(guiGraphics, this.f_96547_, formattedCharSequence, this.f_97735_ + 87, textTopPosition, 0);
            }
        }
    }

    private void setDialogText(DialogDataEntry dialogData) {
        if (dialogData == null) {
            return;
        }
        Minecraft minecraft = this.f_96541_;
        String dialogText = dialogData.getDialogText(this.getEasyNPC().getLivingEntity(), (Player)(minecraft != null ? minecraft.f_91074_ : null));
        if (dialogText == null || dialogText.isBlank()) {
            return;
        }
        this.dialogComponent = Component.m_237113_((String)dialogText);
        this.cachedDialogComponents = this.f_96547_.m_92923_((FormattedText)this.dialogComponent, 180);
        Objects.requireNonNull(this.f_96547_);
        this.numberOfDialogLines = Math.min(128 / 9, this.cachedDialogComponents.size());
    }

    private void addDialogButton(DialogButtonData dialogButtonData) {
        if (dialogButtonData == null) {
            return;
        }
        int dialogButtonMaxTextLength = switch (dialogScreenLayout) {
            case DialogScreenLayout.COMPACT_TEXT_WITH_ONE_BUTTON, DialogScreenLayout.COMPACT_TEXT_WITH_THREE_BUTTONS, DialogScreenLayout.TEXT_WITH_ONE_BUTTON, DialogScreenLayout.TEXT_WITH_TWO_BUTTONS, DialogScreenLayout.TEXT_WITH_THREE_BUTTONS -> 41;
            case DialogScreenLayout.COMPACT_TEXT_WITH_TWO_LARGE_BUTTONS -> 32;
            default -> 22;
        };
        Component dialogButtonText = dialogButtonData.getButtonName(dialogButtonMaxTextLength);
        TextButton dialogButton = new TextButton(this.f_97735_ + 70, this.f_97736_ + 55, 198, dialogButtonText, onPress -> {
            if (this.hasActionEventSet() && this.getActionEventSet().hasActionEvent(ActionEventType.ON_BUTTON_CLICK)) {
                this.networkMessageHandler.triggerActionEvent(this.getNpcUUID(), ActionEventType.ON_BUTTON_CLICK);
            }
            if (dialogButtonData.hasActionData()) {
                UUID buttonId = dialogButtonData.getId();
                this.networkMessageHandler.triggerDialogButtonAction(this.getNpcUUID(), this.getDialogUUID(), buttonId);
            } else {
                this.closeScreen();
            }
        });
        dialogButton.f_93624_ = dialogButtonData.getName() != null && !dialogButtonData.getName().isBlank();
        this.dialogButtons.add(dialogButton);
    }

    private Button renderDialogButton(int buttonIndex, int width, int left, int top) {
        Button dialogButton = this.dialogButtons.get(buttonIndex);
        dialogButton.m_93674_(width);
        dialogButton.m_252865_(left);
        dialogButton.m_253211_(top);
        return (Button)this.m_142416_((GuiEventListener)dialogButton);
    }

    private void renderDialogButtons() {
        switch (dialogScreenLayout) {
            case COMPACT_TEXT_ONLY: 
            case TEXT_ONLY: {
                break;
            }
            case COMPACT_TEXT_WITH_ONE_BUTTON: {
                this.renderDialogButton(0, 250, this.f_97735_ + 18, this.f_97736_ + 140);
                break;
            }
            case COMPACT_TEXT_WITH_TWO_BUTTONS: {
                Button firstCompactDialogButton = this.renderDialogButton(0, 126, this.f_97735_ + 10, this.f_97736_ + 140);
                this.renderDialogButton(1, 126, firstCompactDialogButton.m_252754_() + firstCompactDialogButton.m_5711_() + 10, firstCompactDialogButton.m_252907_());
                break;
            }
            case COMPACT_TEXT_WITH_TWO_LARGE_BUTTONS: {
                Button firstCompactLargeDialogButton = this.renderDialogButton(0, 200, this.f_97735_ + 75, this.f_97736_ + 115);
                this.renderDialogButton(1, 200, firstCompactLargeDialogButton.m_252754_(), firstCompactLargeDialogButton.m_252907_() + firstCompactLargeDialogButton.m_93694_() + 10);
                break;
            }
            case TEXT_WITH_ONE_BUTTON: {
                this.renderDialogButton(0, 250, this.f_97735_ + 18, this.f_97736_ + 170);
                break;
            }
            case TEXT_WITH_TWO_BUTTONS: {
                Button firstTwoDialogButton = this.renderDialogButton(0, 250, this.f_97735_ + 18, this.f_97736_ + 145);
                this.renderDialogButton(1, 250, firstTwoDialogButton.m_252754_(), firstTwoDialogButton.m_252907_() + firstTwoDialogButton.m_93694_() + 10);
                break;
            }
            case COMPACT_TEXT_WITH_THREE_BUTTONS: 
            case TEXT_WITH_THREE_BUTTONS: {
                Button firstThreeDialogButton = this.renderDialogButton(0, 250, this.f_97735_ + 18, this.f_97736_ + 140);
                Button secondThreeDialogButton = this.renderDialogButton(1, 250, firstThreeDialogButton.m_252754_(), firstThreeDialogButton.m_252907_() + firstThreeDialogButton.m_93694_() + 5);
                this.renderDialogButton(2, 250, secondThreeDialogButton.m_252754_(), secondThreeDialogButton.m_252907_() + secondThreeDialogButton.m_93694_() + 5);
                break;
            }
            case COMPACT_TEXT_WITH_FOUR_BUTTONS: 
            case TEXT_WITH_FOUR_BUTTONS: {
                Button firstFourDialogButton = this.renderDialogButton(0, 126, this.f_97735_ + 10, this.f_97736_ + 150);
                Button secondFourDialogButton = this.renderDialogButton(1, 126, firstFourDialogButton.m_252754_() + firstFourDialogButton.m_5711_() + 10, firstFourDialogButton.m_252907_());
                Button thirdFourDialogButton = this.renderDialogButton(2, 126, firstFourDialogButton.m_252754_(), firstFourDialogButton.m_252907_() + firstFourDialogButton.m_93694_() + 10);
                this.renderDialogButton(3, 126, secondFourDialogButton.m_252754_(), thirdFourDialogButton.m_252907_());
                break;
            }
            case COMPACT_TEXT_WITH_FIVE_BUTTONS: 
            case TEXT_WITH_FIVE_BUTTONS: {
                Button firstFiveDialogButton = this.renderDialogButton(0, 126, this.f_97735_ + 10, this.f_97736_ + 140);
                Button secondFiveDialogButton = this.renderDialogButton(1, 126, firstFiveDialogButton.m_252754_() + firstFiveDialogButton.m_5711_() + 10, firstFiveDialogButton.m_252907_());
                Button thirdFiveDialogButton = this.renderDialogButton(2, 126, firstFiveDialogButton.m_252754_(), firstFiveDialogButton.m_252907_() + firstFiveDialogButton.m_93694_() + 5);
                this.renderDialogButton(3, 126, secondFiveDialogButton.m_252754_(), thirdFiveDialogButton.m_252907_());
                this.renderDialogButton(4, 126, firstFiveDialogButton.m_252754_(), thirdFiveDialogButton.m_252907_() + thirdFiveDialogButton.m_93694_() + 5);
                break;
            }
            case COMPACT_TEXT_WITH_SIX_BUTTONS: 
            case TEXT_WITH_SIX_BUTTONS: {
                Button firstSixDialogButton = this.renderDialogButton(0, 126, this.f_97735_ + 10, this.f_97736_ + 140);
                Button secondSixDialogButton = this.renderDialogButton(1, 126, firstSixDialogButton.m_252754_() + firstSixDialogButton.m_5711_() + 10, firstSixDialogButton.m_252907_());
                Button thirdSixDialogButton = this.renderDialogButton(2, 126, firstSixDialogButton.m_252754_(), firstSixDialogButton.m_252907_() + firstSixDialogButton.m_93694_() + 5);
                this.renderDialogButton(3, 126, secondSixDialogButton.m_252754_(), thirdSixDialogButton.m_252907_());
                Button fifthSixDialogButton = this.renderDialogButton(4, 126, firstSixDialogButton.m_252754_(), thirdSixDialogButton.m_252907_() + thirdSixDialogButton.m_93694_() + 5);
                this.renderDialogButton(5, 126, secondSixDialogButton.m_252754_(), fifthSixDialogButton.m_252907_());
                break;
            }
            default: {
                log.warn("Unknown dialog screen layout {} for {} with {} line(s)", (Object)dialogScreenLayout, (Object)this.getDialogDataSet(), (Object)this.numberOfDialogLines);
            }
        }
    }

    private void defineDialogNavigationButtons() {
        int dialogNavigationButtonTopPosition = dialogScreenLayout == DialogScreenLayout.COMPACT_TEXT_ONLY || dialogScreenLayout == DialogScreenLayout.COMPACT_TEXT_WITH_ONE_BUTTON || dialogScreenLayout == DialogScreenLayout.COMPACT_TEXT_WITH_TWO_BUTTONS || dialogScreenLayout == DialogScreenLayout.COMPACT_TEXT_WITH_TWO_LARGE_BUTTONS || dialogScreenLayout == DialogScreenLayout.COMPACT_TEXT_WITH_THREE_BUTTONS || dialogScreenLayout == DialogScreenLayout.COMPACT_TEXT_WITH_FOUR_BUTTONS || dialogScreenLayout == DialogScreenLayout.COMPACT_TEXT_WITH_FIVE_BUTTONS || dialogScreenLayout == DialogScreenLayout.COMPACT_TEXT_WITH_SIX_BUTTONS ? this.f_97736_ + 95 : this.f_97736_ + 136;
        this.dialogForwardButton = (Button)this.m_142416_((GuiEventListener)new SpriteButton(this.f_97735_ + 257, dialogNavigationButtonTopPosition, 12, 12, Constants.TEXTURE_DIALOG, 206, 2, 12, 12, onPress -> {
            int n = this.dialogPageIndex = this.dialogPageIndex < this.numberOfDialogLines / 10 ? this.dialogPageIndex + 1 : 0;
            if (this.dialogBackwardButton != null) {
                boolean bl = this.dialogBackwardButton.f_93623_ = this.dialogPageIndex > 0;
            }
            if (this.dialogForwardButton != null) {
                this.dialogForwardButton.f_93623_ = this.dialogPageIndex < this.numberOfDialogLines / 10;
            }
        }));
        this.dialogForwardButton.f_93623_ = this.dialogPageIndex < this.numberOfDialogLines / 10;
        this.dialogBackwardButton = (Button)this.m_142416_((GuiEventListener)new SpriteButton(this.f_97735_ + 245, dialogNavigationButtonTopPosition, 12, 12, Constants.TEXTURE_DIALOG, 207, 28, 12, 12, onPress -> {
            int n = this.dialogPageIndex = this.dialogPageIndex > 0 ? this.dialogPageIndex - 1 : this.numberOfDialogLines / 10;
            if (this.dialogForwardButton != null) {
                boolean bl = this.dialogForwardButton.f_93623_ = this.dialogPageIndex < this.numberOfDialogLines / 10;
            }
            if (this.dialogBackwardButton != null) {
                this.dialogBackwardButton.f_93623_ = this.dialogPageIndex > 0;
            }
        }));
        this.dialogBackwardButton.f_93623_ = this.dialogPageIndex > 0;
    }

    @Override
    public void m_7856_() {
        super.m_7856_();
        this.f_97727_ = 200;
        this.f_97726_ = 280;
        this.f_97728_ = 10;
        this.f_97729_ = 8;
        this.f_97736_ = (this.f_96544_ - this.f_97727_) / 2;
        this.f_97735_ = (this.f_96543_ - this.f_97726_) / 2;
    }

    @Override
    public void defineScreen() {
        super.defineScreen();
        DialogDataEntry dialogData = this.getDialogData();
        DialogScreen.setDialogScreenLayout(DialogUtils.getDialogScreenLayout(this.getDialogData(), this.f_96547_));
        log.debug("Prepare Dialog Screen {} with page index {} for {} with {} line(s) and layout {}", (Object)this.getDialogUUID(), (Object)this.getPageIndex(), (Object)this.getDialogDataSet(), (Object)this.numberOfDialogLines, (Object)dialogScreenLayout);
        this.closeButton = (Button)this.m_142416_((GuiEventListener)new CloseButton(this.f_97735_ + this.f_97726_ - 13, this.f_97736_ + 4, onPress -> this.closeScreen()));
        this.setDialogText(dialogData);
        log.debug("Dialog with {} line(s) and layout {}", (Object)this.numberOfDialogLines, (Object)dialogScreenLayout);
        if (this.numberOfDialogLines > 10) {
            this.defineDialogNavigationButtons();
        }
        if (this.hasActionEventSet() && this.getActionEventSet().hasActionEvent(ActionEventType.ON_OPEN_DIALOG)) {
            this.networkMessageHandler.triggerActionEvent(this.getNpcUUID(), ActionEventType.ON_OPEN_DIALOG);
        }
        if (this.hasDialogDataSet() && dialogData.getNumberOfButtons() > 0) {
            this.dialogButtons.ensureCapacity(dialogData.getNumberOfButtons());
            for (DialogButtonData dialogButtonData : dialogData.getButtons()) {
                if (dialogButtonData == null) continue;
                this.addDialogButton(dialogButtonData);
            }
            this.renderDialogButtons();
        }
    }

    @Override
    public void m_88315_(GuiGraphics guiGraphics, int x, int y, float partialTicks) {
        if (this.getEasyNPC() == null) {
            return;
        }
        super.m_88315_(guiGraphics, x, y, partialTicks);
        int avatarPositionTop = 60 + this.getEasyNPC().getEasyNPCDialogData().getEntityDialogTop();
        int left = this.f_97735_ + 40;
        int top = this.f_97736_ + 70 + avatarPositionTop;
        ScreenHelper.renderEntityDialog(left, top, Math.round((double)(left - 140) - (double)this.xMouse * 0.25), Math.round((double)(top - 120) - (double)this.yMouse * 0.5), this.getEasyNPC());
        this.renderDialog(guiGraphics);
    }

    protected void m_280003_(GuiGraphics guiGraphics, int x, int y) {
        Text.drawString(guiGraphics, this.f_96547_, this.f_96539_, this.f_97728_, this.f_97729_);
    }

    @Override
    protected void m_7286_(GuiGraphics guiGraphics, float partialTicks, int mouseX, int mouseY) {
        RenderSystem.setShader(GameRenderer::m_172817_);
        RenderSystem.setShaderColor((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        RenderSystem.setShaderTexture((int)0, (ResourceLocation)Constants.TEXTURE_DEMO_BACKGROUND);
        switch (dialogScreenLayout) {
            case UNKNOWN: {
                break;
            }
            case COMPACT_TEXT_ONLY: 
            case COMPACT_TEXT_WITH_ONE_BUTTON: 
            case COMPACT_TEXT_WITH_TWO_BUTTONS: 
            case COMPACT_TEXT_WITH_TWO_LARGE_BUTTONS: {
                guiGraphics.m_280218_(Constants.TEXTURE_DEMO_BACKGROUND, this.f_97735_, this.f_97736_, 0, 0, 200, 170);
                guiGraphics.m_280218_(Constants.TEXTURE_DEMO_BACKGROUND, this.f_97735_ + 200, this.f_97736_, 165, 0, 85, 170);
                break;
            }
            default: {
                guiGraphics.m_280218_(Constants.TEXTURE_DEMO_BACKGROUND, this.f_97735_, this.f_97736_, 0, 0, 210, 140);
                guiGraphics.m_280218_(Constants.TEXTURE_DEMO_BACKGROUND, this.f_97735_ + 200, this.f_97736_, 165, 0, 85, 140);
                guiGraphics.m_280218_(Constants.TEXTURE_DEMO_BACKGROUND, this.f_97735_, this.f_97736_ + 70, 0, 30, 210, 140);
                guiGraphics.m_280218_(Constants.TEXTURE_DEMO_BACKGROUND, this.f_97735_ + 200, this.f_97736_ + 70, 165, 30, 85, 140);
            }
        }
    }

    @Override
    public void m_7379_() {
        if (this.hasActionEventSet() && this.getActionEventSet().hasActionEvent(ActionEventType.ON_CLOSE_DIALOG)) {
            this.networkMessageHandler.triggerActionEvent(this.getNpcUUID(), ActionEventType.ON_CLOSE_DIALOG);
        }
        super.m_7379_();
    }
}

