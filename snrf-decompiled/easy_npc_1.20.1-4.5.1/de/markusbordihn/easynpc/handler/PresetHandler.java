/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.nbt.DoubleTag
 *  net.minecraft.nbt.ListTag
 *  net.minecraft.nbt.NbtIo
 *  net.minecraft.nbt.Tag
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.server.MinecraftServer
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.phys.Vec3
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package de.markusbordihn.easynpc.handler;

import de.markusbordihn.easynpc.entity.LivingEntityManager;
import de.markusbordihn.easynpc.entity.easynpc.EasyNPC;
import de.markusbordihn.easynpc.entity.easynpc.data.NavigationData;
import de.markusbordihn.easynpc.entity.easynpc.data.PresetData;
import de.markusbordihn.easynpc.entity.easynpc.data.SkinData;
import de.markusbordihn.easynpc.io.CustomPresetDataFiles;
import de.markusbordihn.easynpc.io.WorldPresetDataFiles;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Path;
import java.util.UUID;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.DoubleTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.NbtIo;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class PresetHandler {
    protected static final Logger log = LogManager.getLogger((String)"Easy NPC");

    private PresetHandler() {
    }

    public static boolean importPreset(ServerLevel serverLevel, CompoundTag compoundTag, Vec3 position, UUID uuid) {
        if (position != null) {
            ListTag posTag = new ListTag();
            posTag.add((Object)DoubleTag.m_128500_((double)position.f_82479_));
            posTag.add((Object)DoubleTag.m_128500_((double)position.f_82480_));
            posTag.add((Object)DoubleTag.m_128500_((double)position.f_82481_));
            compoundTag.m_128365_("Pos", (Tag)posTag);
        }
        if (uuid != null) {
            compoundTag.m_128362_("UUID", uuid);
        }
        if (!PresetHandler.importPreset(serverLevel, compoundTag)) {
            return false;
        }
        if (position != null) {
            NavigationData<?> navigationData;
            UUID compoundUUID = compoundTag.m_128342_("UUID");
            EasyNPC<?> easyNPC = LivingEntityManager.getEasyNPCEntityByUUID(compoundUUID, serverLevel);
            NavigationData<?> navigationData2 = navigationData = easyNPC != null ? easyNPC.getEasyNPCNavigationData() : null;
            if (navigationData == null) {
                log.warn("[{}] Warning: Importing preset, no navigation data available for {}", (Object)serverLevel, easyNPC);
            } else if (!easyNPC.getEntity().m_20182_().equals((Object)position)) {
                navigationData.setHomePosition(new BlockPos((int)position.f_82479_, (int)position.f_82480_, (int)position.f_82481_));
            }
        }
        return true;
    }

    public static boolean importPreset(ServerLevel serverLevel, CompoundTag compoundTag) {
        Entity entity;
        UUID existingUUID;
        EntityType entityType;
        if (serverLevel == null || compoundTag == null) {
            log.error("[{}] Error importing preset ", (Object)serverLevel);
            return false;
        }
        if (compoundTag.m_128456_()) {
            log.error("[{}] Empty preset data for import", (Object)serverLevel);
            return false;
        }
        EntityType entityType2 = entityType = compoundTag.m_128441_("id") ? (EntityType)EntityType.m_20632_((String)compoundTag.m_128461_("id")).orElse(null) : null;
        if (entityType == null) {
            log.error("[{}] Error importing preset, invalid entity type", (Object)serverLevel);
            return false;
        }
        UUID uUID = existingUUID = compoundTag.m_128441_("UUID") ? compoundTag.m_128342_("UUID") : null;
        if (existingUUID != null && LivingEntityManager.getEasyNPCEntityByUUID(existingUUID, serverLevel) != null) {
            EasyNPC<?> existingEasyNPC = LivingEntityManager.getEasyNPCEntityByUUID(existingUUID, serverLevel);
            if (compoundTag.m_128441_("id") && !compoundTag.m_128461_("id").isEmpty() && compoundTag.m_128461_("id").equals(existingEasyNPC.getEntityTypeId()) && existingEasyNPC.getEasyNPCPresetData() != null) {
                log.debug("[{}] Update preset data for existing entity {}!", (Object)serverLevel, existingEasyNPC);
                existingEasyNPC.getEasyNPCPresetData().importPresetData(compoundTag);
                return true;
            }
            LivingEntityManager.discardEasyNPCEntityByUUID(existingUUID, serverLevel);
        }
        if (!((entity = entityType.m_20615_((Level)serverLevel)) instanceof EasyNPC)) {
            log.error("[{}] Error importing preset, invalid entity with type {}", (Object)serverLevel, (Object)entityType);
            return false;
        }
        EasyNPC easyNPCEntity = (EasyNPC)entity;
        PresetData presetData = easyNPCEntity.getEasyNPCPresetData();
        if (presetData == null) {
            log.error("[{}] Error importing preset, no preset data available for {}", (Object)serverLevel, (Object)easyNPCEntity);
            return false;
        }
        presetData.importPresetData(compoundTag);
        if (!serverLevel.m_7967_(easyNPCEntity.getEntity())) {
            log.error("[{}] Error spawning entity", (Object)easyNPCEntity);
            return false;
        }
        log.debug("[{}] Imported preset data for {}", (Object)serverLevel, (Object)easyNPCEntity);
        return true;
    }

    public static boolean importCustomPreset(ServerLevel serverLevel, ResourceLocation presetLocation, Vec3 position, UUID uuid) {
        if (serverLevel == null || presetLocation == null) {
            log.error("[{}] Error importing custom preset ", (Object)serverLevel);
            return false;
        }
        Path presetFile = CustomPresetDataFiles.getPresetsResourceLocationPath(presetLocation);
        if (presetFile == null || !presetFile.toFile().exists()) {
            log.error("[{}] Error importing custom preset, no preset file found at {}", (Object)serverLevel, (Object)presetLocation);
            return false;
        }
        try {
            CompoundTag compoundTag = NbtIo.m_128937_((File)presetFile.toFile());
            return PresetHandler.importPreset(serverLevel, compoundTag, position, uuid);
        }
        catch (IOException exception) {
            log.error("[{}] Error reading custom preset file {}", (Object)serverLevel, (Object)presetFile, (Object)exception);
            return false;
        }
    }

    public static boolean importDataPreset(ServerLevel serverLevel, ResourceLocation presetLocation, Vec3 position, UUID uuid) {
        if (serverLevel == null || presetLocation == null) {
            log.error("[{}] Error importing data preset ", (Object)serverLevel);
            return false;
        }
        MinecraftServer minecraftServer = serverLevel.m_7654_();
        if (minecraftServer.m_177941_().m_213713_(presetLocation).isEmpty()) {
            log.error("[{}] Error importing data preset, no preset file found at {}", (Object)serverLevel, (Object)presetLocation);
            return false;
        }
        try {
            CompoundTag compoundTag = NbtIo.m_128939_((InputStream)minecraftServer.m_177941_().m_215595_(presetLocation));
            return PresetHandler.importPreset(serverLevel, compoundTag, position, uuid);
        }
        catch (IOException exception) {
            log.error("[{}] Error reading data preset file {}", (Object)serverLevel, (Object)presetLocation, (Object)exception);
            return false;
        }
    }

    public static boolean importDefaultPreset(ServerLevel serverLevel, ResourceLocation presetLocation, Vec3 position, UUID uuid) {
        if (serverLevel == null || presetLocation == null) {
            log.error("[{}] Error importing default preset ", (Object)serverLevel);
            return false;
        }
        MinecraftServer minecraftServer = serverLevel.m_7654_();
        if (minecraftServer.m_177941_().m_213713_(presetLocation).isEmpty()) {
            log.error("[{}] Error importing data preset, no preset file found at {}", (Object)serverLevel, (Object)presetLocation);
            return false;
        }
        try {
            CompoundTag compoundTag = NbtIo.m_128939_((InputStream)minecraftServer.m_177941_().m_215595_(presetLocation));
            return PresetHandler.importPreset(serverLevel, compoundTag, position, uuid);
        }
        catch (IOException exception) {
            log.error("[{}] Error reading default preset file {}", (Object)serverLevel, (Object)presetLocation, (Object)exception);
            return false;
        }
    }

    public static boolean importWorldPreset(ServerLevel serverLevel, ResourceLocation presetLocation, Vec3 position, UUID uuid) {
        if (serverLevel == null || presetLocation == null) {
            log.error("[{}] Error importing world preset ", (Object)serverLevel);
            return false;
        }
        Path presetFile = WorldPresetDataFiles.getPresetsResourceLocationPath(presetLocation);
        if (presetFile == null || !presetFile.toFile().exists()) {
            log.error("[{}] Error importing world preset, no preset file found at {}", (Object)serverLevel, (Object)presetLocation);
            return false;
        }
        try {
            CompoundTag compoundTag = NbtIo.m_128937_((File)presetFile.toFile());
            return PresetHandler.importPreset(serverLevel, compoundTag, position, uuid);
        }
        catch (IOException exception) {
            log.error("[{}] Error reading world preset file {}", (Object)serverLevel, (Object)presetFile, (Object)exception);
            return false;
        }
    }

    public static boolean exportCustomPreset(EasyNPC<?> easyNPC, String name) {
        SkinData<?> skinData = easyNPC.getEasyNPCSkinData();
        if (skinData == null) {
            log.warn("[{}] Error no skin data available!", easyNPC);
            return false;
        }
        File presetFile = CustomPresetDataFiles.getPresetFile(skinData.getSkinModel(), name);
        return PresetHandler.exportPreset(easyNPC, presetFile);
    }

    public static boolean exportWorldPreset(EasyNPC<?> easyNPC, String name) {
        SkinData<?> skinData = easyNPC.getEasyNPCSkinData();
        if (skinData == null) {
            log.warn("[{}] Error no skin data available!", easyNPC);
            return false;
        }
        File presetFile = WorldPresetDataFiles.getPresetFile(skinData.getSkinModel(), name);
        return PresetHandler.exportPreset(easyNPC, presetFile);
    }

    public static boolean exportPreset(EasyNPC<?> easyNPC, File file) {
        if (easyNPC == null || file == null) {
            log.error("[{}] Error exporting preset {} !", easyNPC, (Object)file);
            return false;
        }
        PresetData<?> presetData = easyNPC.getEasyNPCPresetData();
        if (presetData == null) {
            log.error("[{}] Error no preset data available!", easyNPC);
            return false;
        }
        CompoundTag compoundTag = presetData.exportPresetData();
        if (compoundTag == null || compoundTag.m_128456_()) {
            log.error("[{}] Error exporting custom preset {}!", easyNPC, (Object)file);
            return false;
        }
        return PresetHandler.exportPreset(file, compoundTag);
    }

    public static boolean exportPreset(File file, CompoundTag compoundTag) {
        if (file == null || compoundTag == null) {
            log.error("Error exporting preset file {} with {} !", (Object)file, (Object)compoundTag);
            return false;
        }
        if (compoundTag.m_128456_()) {
            log.error("Empty preset data for export to {} !", (Object)file);
            return false;
        }
        try {
            NbtIo.m_128944_((CompoundTag)compoundTag, (File)file);
            return true;
        }
        catch (IOException exception) {
            log.error("Failed to export preset file {} with {} !", (Object)file, (Object)compoundTag, (Object)exception);
            return false;
        }
    }
}

