/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.chat.Component
 *  net.minecraft.world.entity.player.Inventory
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 */
package de.markusbordihn.easynpc.client.screen.configuration.preset;

import de.markusbordihn.easynpc.client.screen.configuration.preset.ImportPresetConfigurationScreen;
import de.markusbordihn.easynpc.io.CustomPresetDataFiles;
import de.markusbordihn.easynpc.menu.configuration.preset.LocalImportPresetConfigurationMenu;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(value=Dist.CLIENT)
public class ImportLocalPresetConfigurationScreen
extends ImportPresetConfigurationScreen<LocalImportPresetConfigurationMenu> {
    private boolean dataLoaded = false;

    public ImportLocalPresetConfigurationScreen(LocalImportPresetConfigurationMenu menu, Inventory inventory, Component component) {
        super(menu, inventory, component);
        this.importPresetButtonLabel = "import_local_preset";
        this.importPresetHeaderLabel = "preset_local_for";
    }

    @Override
    public void m_7856_() {
        super.m_7856_();
        this.localImportPresetButton.f_93623_ = false;
    }

    public void m_181908_() {
        super.m_181908_();
        if (!this.dataLoaded && CustomPresetDataFiles.hasPresetFiles()) {
            ImportLocalPresetConfigurationScreen.updatePresets(CustomPresetDataFiles.getPresetResourceLocations(this.skinModel).toList());
            this.presetSelectionList.updatePresets();
            this.dataLoaded = true;
        }
    }
}

