/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.Util
 *  net.minecraft.client.gui.GuiGraphics
 *  net.minecraft.client.gui.components.Button
 *  net.minecraft.client.gui.components.EditBox
 *  net.minecraft.client.gui.components.events.GuiEventListener
 *  net.minecraft.network.chat.Component
 *  net.minecraft.network.chat.FormattedText
 *  net.minecraft.util.FormattedCharSequence
 *  net.minecraft.world.entity.player.Inventory
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 */
package de.markusbordihn.easynpc.client.screen.configuration.preset;

import de.markusbordihn.easynpc.client.screen.components.Text;
import de.markusbordihn.easynpc.client.screen.components.TextButton;
import de.markusbordihn.easynpc.client.screen.components.TextField;
import de.markusbordihn.easynpc.client.screen.configuration.preset.ExportPresetConfigurationScreen;
import de.markusbordihn.easynpc.io.CustomPresetDataFiles;
import de.markusbordihn.easynpc.menu.configuration.preset.CustomExportPresetConfigurationMenu;
import de.markusbordihn.easynpc.network.ServerNetworkMessageHandler;
import java.io.File;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import net.minecraft.Util;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.world.entity.player.Inventory;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(value=Dist.CLIENT)
public class ExportCustomPresetConfigurationScreen
extends ExportPresetConfigurationScreen<CustomExportPresetConfigurationMenu> {
    protected Button exportPresetButton;
    protected Button openCustomExportPresetFolder;
    protected int numberOfTextLines = 1;
    private EditBox nameBox;
    private List<FormattedCharSequence> textComponents = Collections.emptyList();
    private File customPresetFile;
    private String customPresetFileName = "";

    public ExportCustomPresetConfigurationScreen(CustomExportPresetConfigurationMenu menu, Inventory inventory, Component component) {
        super(menu, inventory, component);
    }

    private void validateName() {
        String nameValue = this.nameBox.m_94155_();
        this.exportPresetButton.f_93623_ = nameValue != null && !nameValue.isEmpty();
        this.customPresetFileName = nameValue;
        this.textComponents = this.f_96547_.m_92923_((FormattedText)Component.m_237110_((String)"text.easy_npc.config.export_preset_text", (Object[])new Object[]{this.customPresetFile.getParentFile(), this.customPresetFileName}), this.f_97726_ - 25);
        this.numberOfTextLines = this.textComponents.size();
    }

    @Override
    public void m_7856_() {
        super.m_7856_();
        this.customExportPresetButton.f_93623_ = false;
        this.customPresetFile = CustomPresetDataFiles.getPresetFile(this.skinModel, this.uuid);
        this.customPresetFileName = this.customPresetFile.getName();
        this.nameBox = new TextField(this.f_96547_, this.contentLeftPos + 5, this.bottomPos - 65, 270);
        this.nameBox.m_94199_(64);
        this.nameBox.m_94144_(this.customPresetFileName);
        this.nameBox.m_94151_(consumer -> this.validateName());
        this.m_142416_((GuiEventListener)this.nameBox);
        this.textComponents = this.f_96547_.m_92923_((FormattedText)Component.m_237110_((String)"text.easy_npc.config.export_preset_text", (Object[])new Object[]{this.customPresetFile.getParentFile(), this.customPresetFile.getName()}), this.f_97726_ - 25);
        this.numberOfTextLines = this.textComponents.size();
        this.openCustomExportPresetFolder = (Button)this.m_142416_((GuiEventListener)new TextButton(this.contentLeftPos + 5, this.bottomPos - 95, 275, "open_custom_export_preset_folder", button -> Util.m_137581_().m_137644_(this.customPresetFile.getParentFile())));
        this.exportPresetButton = (Button)this.m_142416_((GuiEventListener)new TextButton(this.contentLeftPos + 65, this.bottomPos - 40, 150, "export", button -> {
            ServerNetworkMessageHandler.exportPreset(this.uuid, this.nameBox.m_94155_());
            this.exportPresetButton.f_93623_ = false;
        }));
    }

    @Override
    public void m_88315_(GuiGraphics guiGraphics, int x, int y, float partialTicks) {
        super.m_88315_(guiGraphics, x, y, partialTicks);
        if (!this.textComponents.isEmpty()) {
            for (int line = 0; line < this.numberOfTextLines; ++line) {
                FormattedCharSequence formattedCharSequence = this.textComponents.get(line);
                Objects.requireNonNull(this.f_96547_);
                Text.drawString(guiGraphics, this.f_96547_, formattedCharSequence, this.f_97735_ + 15, this.f_97736_ + 45 + line * (9 + 2));
            }
        }
    }
}

