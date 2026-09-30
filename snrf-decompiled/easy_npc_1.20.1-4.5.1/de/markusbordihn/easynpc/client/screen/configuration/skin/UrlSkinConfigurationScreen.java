/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphics
 *  net.minecraft.client.gui.components.Button
 *  net.minecraft.client.gui.components.EditBox
 *  net.minecraft.client.gui.components.events.GuiEventListener
 *  net.minecraft.network.chat.Component
 *  net.minecraft.network.chat.FormattedText
 *  net.minecraft.util.FormattedCharSequence
 *  net.minecraft.world.entity.player.Inventory
 */
package de.markusbordihn.easynpc.client.screen.configuration.skin;

import de.markusbordihn.easynpc.Constants;
import de.markusbordihn.easynpc.client.screen.components.SkinSelectionButton;
import de.markusbordihn.easynpc.client.screen.components.Text;
import de.markusbordihn.easynpc.client.screen.components.TextButton;
import de.markusbordihn.easynpc.client.screen.components.TextField;
import de.markusbordihn.easynpc.client.screen.configuration.skin.PlayerSkinConfigurationScreen;
import de.markusbordihn.easynpc.client.screen.configuration.skin.SkinConfigurationScreen;
import de.markusbordihn.easynpc.client.texture.RemoteTextureManager;
import de.markusbordihn.easynpc.client.texture.TextureManager;
import de.markusbordihn.easynpc.client.texture.TextureModelKey;
import de.markusbordihn.easynpc.data.skin.SkinModel;
import de.markusbordihn.easynpc.data.skin.SkinType;
import de.markusbordihn.easynpc.entity.easynpc.data.SkinData;
import de.markusbordihn.easynpc.menu.configuration.skin.UrlSkinConfigurationMenu;
import de.markusbordihn.easynpc.network.ServerNetworkMessageHandler;
import de.markusbordihn.easynpc.screen.ScreenHelper;
import de.markusbordihn.easynpc.utils.TextUtils;
import de.markusbordihn.easynpc.validator.UrlValidator;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.world.entity.player.Inventory;

public class UrlSkinConfigurationScreen
extends SkinConfigurationScreen<UrlSkinConfigurationMenu> {
    private static final float SKIN_NAME_SCALING = 0.7f;
    private static final int ADD_SKIN_DELAY = 20;
    protected static int nextTextureSkinLocationChange = (int)Instant.now().getEpochSecond();
    protected final SkinData<?> skinData = this.easyNPC.getEasyNPCSkinData();
    protected Button addTextureSettingsButton = null;
    protected EditBox textureSkinLocationBox;
    protected int lastNumOfSkins = 0;
    private Button clearTextureSettingsButton = null;
    private String formerTextureSkinLocation = "";
    private boolean canTextureSkinLocationChange = true;

    public UrlSkinConfigurationScreen(UrlSkinConfigurationMenu menu, Inventory inventory, Component component) {
        super(menu, inventory, component);
    }

    private static void updateNextTextureSkinLocationChange() {
        nextTextureSkinLocationChange = (int)Instant.now().getEpochSecond() + 20;
    }

    private void renderSkins(GuiGraphics guiGraphics) {
        if (this.easyNPC == null) {
            return;
        }
        int positionTop = 119;
        int skinPosition = 0;
        this.skinButtons = new ArrayList();
        Set<UUID> textures = RemoteTextureManager.getTextureCacheKeys(this.skinModel);
        this.numOfSkins = textures.size();
        Object[] textureKeys = textures.toArray();
        if (this.lastNumOfSkins != this.numOfSkins) {
            this.checkSkinNavigationButtonState();
            this.lastNumOfSkins = this.numOfSkins;
        }
        for (int i = this.skinStartIndex; i < this.numOfSkins && i < this.skinStartIndex + this.maxSkinsPerPage; ++i) {
            int left = this.f_97735_ + 32 + skinPosition * 60;
            int top = this.f_97736_ + 65 + positionTop;
            UUID textureKey = (UUID)textureKeys[i];
            this.renderSkinEntity(left, top, this.skinModel, textureKey);
            int topNamePos = Math.round((float)(top - 76) / 0.7f);
            int leftNamePos = Math.round((float)(left - 21) / 0.7f);
            guiGraphics.m_280168_().m_85836_();
            guiGraphics.m_280168_().m_252880_(0.0f, 0.0f, 100.0f);
            guiGraphics.m_280168_().m_85841_(0.7f, 0.7f, 0.7f);
            String variantName = TextUtils.normalizeString(textureKey.toString(), 11);
            Text.drawString(guiGraphics, this.f_96547_, variantName, leftNamePos, topNamePos, 43520);
            guiGraphics.m_280168_().m_85849_();
            ++skinPosition;
        }
    }

    private void renderSkinEntity(int x, int y, SkinModel skinModel, UUID textureUUID) {
        TextureModelKey textureModelKey = new TextureModelKey(textureUUID, skinModel);
        SkinType skinType = RemoteTextureManager.getTextureSkinType(textureModelKey);
        SkinSelectionButton skinButton = new SkinSelectionButton(x - 24, y - 81, button -> {
            String skinURL = RemoteTextureManager.getTextureSkinURL(textureModelKey);
            ServerNetworkMessageHandler.skinChange(this.uuid, "", skinURL, textureUUID, skinType);
        });
        UUID skinUUID = this.skinData.getSkinUUID();
        skinButton.f_93623_ = !skinUUID.equals(textureUUID);
        ScreenHelper.renderEntityPlayerSkin(x + 4, y, (float)x - this.xMouse, (float)(y - 40) - this.yMouse, this.easyNPC, textureUUID, skinType);
        this.skinButtons.add(skinButton);
    }

    private void clearTextureSkinLocation() {
        if (!this.textureSkinLocationBox.m_94155_().isEmpty()) {
            this.textureSkinLocationBox.m_94144_("");
        }
    }

    private void addTextureSkinLocation() {
        String textureSkinLocationValue = this.textureSkinLocationBox.m_94155_();
        if (!textureSkinLocationValue.equals(this.formerTextureSkinLocation) && (textureSkinLocationValue.isEmpty() || UrlValidator.isValidUrl(textureSkinLocationValue))) {
            if (UrlValidator.isValidUrl(textureSkinLocationValue)) {
                log.debug("Setting remote user texture to {}", (Object)textureSkinLocationValue);
                TextureManager.clearLastErrorMessage();
                ServerNetworkMessageHandler.setRemoteSkin(this.uuid, textureSkinLocationValue);
            }
            this.addTextureSettingsButton.f_93623_ = false;
            this.formerTextureSkinLocation = textureSkinLocationValue;
            UrlSkinConfigurationScreen.updateNextTextureSkinLocationChange();
        }
    }

    private void validateTextureSkinLocation() {
        String textureSkinLocationValue = this.textureSkinLocationBox.m_94155_();
        if (!this.canTextureSkinLocationChange) {
            this.addTextureSettingsButton.f_93623_ = false;
            this.clearTextureSettingsButton.f_93623_ = true;
            return;
        }
        this.addTextureSettingsButton.f_93623_ = !textureSkinLocationValue.isEmpty() && UrlValidator.isValidUrl(textureSkinLocationValue);
        this.clearTextureSettingsButton.f_93623_ = !textureSkinLocationValue.isEmpty();
    }

    @Override
    public void m_7856_() {
        super.m_7856_();
        this.urlSkinButton.f_93623_ = false;
        TextureManager.clearLastErrorMessage();
        this.numOfSkins = RemoteTextureManager.getTextureCacheKeys(this.skinModel).size();
        this.textureSkinLocationBox = new TextField(this.f_96547_, this.contentLeftPos, this.f_97736_ + 50, 180);
        this.textureSkinLocationBox.m_94199_(255);
        this.textureSkinLocationBox.m_94144_("");
        this.textureSkinLocationBox.m_94151_(consumer -> this.validateTextureSkinLocation());
        this.m_142416_((GuiEventListener)this.textureSkinLocationBox);
        this.addTextureSettingsButton = (Button)this.m_142416_((GuiEventListener)new TextButton(this.textureSkinLocationBox.m_252754_() + this.textureSkinLocationBox.m_5711_() + 2, this.f_97736_ + 50, 65, "add", onPress -> this.addTextureSkinLocation()));
        this.addTextureSettingsButton.f_93623_ = false;
        this.clearTextureSettingsButton = (Button)this.m_142416_((GuiEventListener)new TextButton(this.addTextureSettingsButton.m_252754_() + this.addTextureSettingsButton.m_5711_() + 1, this.f_97736_ + 50, 55, "clear", onPress -> this.clearTextureSkinLocation()));
        this.clearTextureSettingsButton.f_93623_ = false;
        int skinButtonTop = this.f_97736_ + 187;
        int skinButtonLeft = this.contentLeftPos;
        int skinButtonRight = this.rightPos - 29;
        this.skinPreviousPageButton = (Button)this.m_142416_((GuiEventListener)new TextButton(skinButtonLeft, skinButtonTop, 20, (Component)Component.m_237113_((String)"<<"), onPress -> {
            this.skinStartIndex = Math.max(this.skinStartIndex - this.maxSkinsPerPage, 0);
            this.checkSkinNavigationButtonState();
        }));
        this.skinPreviousButton = (Button)this.m_142416_((GuiEventListener)new TextButton(skinButtonLeft + 20, skinButtonTop, 20, (Component)Component.m_237113_((String)"<"), onPress -> {
            if (this.skinStartIndex > 0) {
                --this.skinStartIndex;
            }
            this.checkSkinNavigationButtonState();
        }));
        this.skinNextPageButton = (Button)this.m_142416_((GuiEventListener)new TextButton(skinButtonRight, skinButtonTop, 20, (Component)Component.m_237113_((String)">>"), onPress -> {
            this.skinStartIndex = this.skinStartIndex >= 0 && this.skinStartIndex + this.maxSkinsPerPage < this.numOfSkins ? (this.skinStartIndex += this.maxSkinsPerPage) : (this.numOfSkins > this.maxSkinsPerPage ? this.numOfSkins - this.maxSkinsPerPage : this.numOfSkins);
            this.checkSkinNavigationButtonState();
        }));
        this.skinNextButton = (Button)this.m_142416_((GuiEventListener)new TextButton(skinButtonRight - 20, skinButtonTop, 20, (Component)Component.m_237113_((String)">"), onPress -> {
            if (this.skinStartIndex >= 0 && this.skinStartIndex < this.numOfSkins - this.maxSkinsPerPage) {
                ++this.skinStartIndex;
            }
            this.checkSkinNavigationButtonState();
        }));
        this.checkSkinNavigationButtonState();
    }

    @Override
    public void m_88315_(GuiGraphics guiGraphics, int x, int y, float partialTicks) {
        super.m_88315_(guiGraphics, x, y, partialTicks);
        if (this.addTextureSettingsButton != null) {
            Text.drawConfigString(guiGraphics, this.f_96547_, "use_a_skin_url", this.contentLeftPos, this.addTextureSettingsButton.m_252907_() - 10);
        }
        boolean bl = this.canTextureSkinLocationChange = Instant.now().getEpochSecond() >= (long)PlayerSkinConfigurationScreen.nextTextureSkinLocationChange;
        if (!this.canTextureSkinLocationChange) {
            guiGraphics.m_280168_().m_252880_(0.0f, 0.0f, 100.0f);
            guiGraphics.m_280218_(Constants.TEXTURE_CONFIGURATION, this.f_97735_ + 176, this.f_97736_ + 53, 82, 1, 8, 10);
            if (!TextureManager.hasLastErrorMessage()) {
                Text.drawConfigString(guiGraphics, this.f_96547_, "processing_url_skin", this.f_97735_ + 55, this.f_97736_ + 88);
            }
        }
        if (TextureManager.hasLastErrorMessage()) {
            List textComponents = this.f_96547_.m_92923_((FormattedText)Component.m_237113_((String)TextureManager.getLastErrorMessage()), this.f_97726_ - 14);
            int line = 0;
            for (FormattedCharSequence formattedCharSequence : textComponents) {
                int n = line++;
                Objects.requireNonNull(this.f_96547_);
                Text.drawString(guiGraphics, this.f_96547_, formattedCharSequence, this.f_97735_ + 10, this.f_97736_ + 71 + n * (9 + 2), 0xFF5555);
            }
        }
        if (!this.skinButtons.isEmpty()) {
            for (Button skinButton : this.skinButtons) {
                skinButton.m_88315_(guiGraphics, x, y, partialTicks);
            }
        }
        this.renderSkins(guiGraphics);
    }
}

