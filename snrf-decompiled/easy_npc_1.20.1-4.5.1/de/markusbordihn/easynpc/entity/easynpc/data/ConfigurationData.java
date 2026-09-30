/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.world.entity.PathfinderMob
 */
package de.markusbordihn.easynpc.entity.easynpc.data;

import de.markusbordihn.easynpc.data.configuration.ConfigurationType;
import de.markusbordihn.easynpc.entity.easynpc.EasyNPC;
import de.markusbordihn.easynpc.menu.MenuManager;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.PathfinderMob;

public interface ConfigurationData<T extends PathfinderMob>
extends EasyNPC<T> {
    default public void openMainConfigurationMenu(ServerPlayer serverPlayer) {
        if (this.supportsConfiguration()) {
            MenuManager.getMenuHandler().openConfigurationMenu(ConfigurationType.MAIN, serverPlayer, this, 0);
        } else {
            log.error("Configuration is not supported for {} ...", (Object)this);
        }
    }

    default public boolean supportsConfiguration() {
        return true;
    }

    default public boolean supportsPoseConfiguration() {
        return true;
    }

    default public boolean supportsStandardPoseConfiguration() {
        return true;
    }

    default public boolean supportsAdvancedPoseConfiguration() {
        return true;
    }

    default public boolean supportsCustomPoseConfiguration() {
        return true;
    }

    default public boolean supportsScalingConfiguration() {
        return true;
    }

    default public boolean supportsSkinConfiguration() {
        return true;
    }

    default public boolean supportsNoneSkinConfiguration() {
        return true;
    }

    default public boolean supportsDefaultSkinConfiguration() {
        return true;
    }

    default public boolean supportsUrlSkinConfiguration() {
        return true;
    }

    default public boolean supportsPlayerSkinConfiguration() {
        return false;
    }

    default public boolean supportsCustomSkinConfiguration() {
        return true;
    }
}

