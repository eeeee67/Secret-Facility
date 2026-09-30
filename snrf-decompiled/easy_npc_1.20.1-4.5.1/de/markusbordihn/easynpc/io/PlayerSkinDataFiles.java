/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package de.markusbordihn.easynpc.io;

import de.markusbordihn.easynpc.client.texture.PlayerTextureManager;
import de.markusbordihn.easynpc.data.skin.SkinModel;
import de.markusbordihn.easynpc.io.DataFileHandler;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class PlayerSkinDataFiles {
    protected static final Logger log = LogManager.getLogger((String)"Easy NPC");
    protected static final String DATA_FOLDER_NAME = "player_skin";

    private PlayerSkinDataFiles() {
    }

    public static void registerPlayerSkinData() {
        log.info("{} player skin data ...", (Object)"\ud83d\udde3 Register Easy NPC");
        Path skinDataFolder = PlayerSkinDataFiles.getPlayerSkinDataFolder();
        if (skinDataFolder == null) {
            return;
        }
        for (SkinModel skinModel : SkinModel.values()) {
            Path skinModelFolder;
            if (skinModel != SkinModel.HUMANOID && skinModel != SkinModel.HUMANOID_SLIM || (skinModelFolder = PlayerSkinDataFiles.getPlayerSkinDataFolder(skinModel)) == null || !Files.exists(skinModelFolder, new LinkOption[0]) || !Files.isDirectory(skinModelFolder, new LinkOption[0])) continue;
            for (String skinFileName : skinModelFolder.toFile().list()) {
                Path skinFilePath = skinModelFolder.resolve(skinFileName);
                File skinFile = skinFilePath.toFile();
                if (!skinFile.exists() || !skinFileName.endsWith(".png")) continue;
                PlayerTextureManager.registerTexture(skinModel, skinFile);
            }
        }
    }

    public static Path getPlayerSkinDataFolder() {
        return DataFileHandler.getOrCreateCacheFolder(DATA_FOLDER_NAME);
    }

    public static Path getPlayerSkinDataFolder(SkinModel skinModel) {
        Path playerSkinDataFolder = PlayerSkinDataFiles.getPlayerSkinDataFolder();
        if (playerSkinDataFolder == null) {
            return null;
        }
        String skinModelName = skinModel.getName();
        Path skinDataFolderPath = playerSkinDataFolder.resolve(skinModelName);
        try {
            if (Files.exists(skinDataFolderPath, new LinkOption[0]) && Files.isDirectory(skinDataFolderPath, new LinkOption[0])) {
                return skinDataFolderPath;
            }
            log.info("Created new player skin data folder {} at {}!", (Object)skinModelName, (Object)skinDataFolderPath);
            return Files.createDirectories(skinDataFolderPath, new FileAttribute[0]);
        }
        catch (IOException e) {
            log.error("Could not create player skin data folder {} at {}!", (Object)skinModelName, (Object)playerSkinDataFolder.resolve(skinModelName));
            return null;
        }
    }
}

