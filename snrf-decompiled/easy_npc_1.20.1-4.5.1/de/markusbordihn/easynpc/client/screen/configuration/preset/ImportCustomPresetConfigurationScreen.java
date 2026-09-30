/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.chat.Component
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.entity.player.Inventory
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 */
package de.markusbordihn.easynpc.client.screen.configuration.preset;

import de.markusbordihn.easynpc.client.screen.configuration.preset.ImportPresetConfigurationScreen;
import de.markusbordihn.easynpc.data.cache.CacheManager;
import de.markusbordihn.easynpc.menu.configuration.preset.CustomImportPresetConfigurationMenu;
import de.markusbordihn.easynpc.network.NetworkMessageHandlerManager;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(value=Dist.CLIENT)
public class ImportCustomPresetConfigurationScreen
extends ImportPresetConfigurationScreen<CustomImportPresetConfigurationMenu> {
    private boolean dataLoaded = false;

    public ImportCustomPresetConfigurationScreen(CustomImportPresetConfigurationMenu menu, Inventory inventory, Component component) {
        super(menu, inventory, component);
        this.importPresetButtonLabel = "import_custom_preset";
        this.importPresetHeaderLabel = "preset_custom_for";
    }

    @Override
    public void loadPreset(ResourceLocation resourceLocation) {
        NetworkMessageHandlerManager.getServerHandler().importCustomPreset(this.uuid, resourceLocation);
    }

    @Override
    public void m_7856_() {
        super.m_7856_();
        this.customImportPresetButton.f_93623_ = false;
    }

    public void m_181908_() {
        super.m_181908_();
        if (!this.dataLoaded && CacheManager.hasCustomPresets()) {
            ImportPresetConfigurationScreen.updatePresets(CacheManager.getCustomPresets(this.skinModel).stream().toList());
            this.presetSelectionList.updatePresets();
            this.dataLoaded = true;
        }
    }
}

