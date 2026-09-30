/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.platform.NativeImage
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.renderer.texture.DynamicTexture
 *  net.minecraft.client.renderer.texture.TextureManager
 *  net.minecraft.resources.ResourceLocation
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package de.markusbordihn.easynpc.client.texture;

import com.mojang.blaze3d.platform.NativeImage;
import de.markusbordihn.easynpc.client.texture.TextureModelKey;
import de.markusbordihn.easynpc.data.skin.SkinModel;
import de.markusbordihn.easynpc.validator.UrlValidator;
import java.awt.image.BufferedImage;
import java.awt.image.RenderedImage;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import javax.imageio.ImageIO;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.resources.ResourceLocation;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class TextureManager {
    protected static final Logger log = LogManager.getLogger((String)"Easy NPC");
    private static final String TEXTURE_PREFIX = "easy_npc_client_texture_";
    private static final String LOG_PREFIX = "[Texture Manager]";
    private static final Map<TextureModelKey, String> errorMessageMap = new HashMap<TextureModelKey, String>();
    private static String lastErrorMessage;

    private TextureManager() {
    }

    public static ResourceLocation addCustomTexture(TextureModelKey textureModelKey, File file) {
        BufferedImage image;
        log.info("{} Registering texture {} with UUID {}.", (Object)LOG_PREFIX, (Object)file.getName(), (Object)textureModelKey.getUUID());
        if (file == null || !file.exists() || !file.canRead() || file.isDirectory()) {
            log.error("{} Texture file {} is invalid!", (Object)LOG_PREFIX, (Object)file);
            return null;
        }
        try {
            image = ImageIO.read(file);
        }
        catch (IOException | IllegalArgumentException exception) {
            log.error("{} Unable to load Texture file {} because of:", (Object)LOG_PREFIX, (Object)file, (Object)exception);
            return null;
        }
        if (image == null) {
            log.error("{} Unable to get any valid texture from file {}!", (Object)LOG_PREFIX, (Object)file);
            return null;
        }
        if (image.getWidth() < 32 || image.getHeight() < 32 || image.getWidth() % 32 != 0 || image.getHeight() % 32 != 0) {
            log.error("{} Unable to get any valid texture from file {}, got {}x{}!", (Object)LOG_PREFIX, (Object)file, (Object)image.getWidth(), (Object)image.getHeight());
            return null;
        }
        return TextureManager.registerTexture(textureModelKey, file);
    }

    private static ResourceLocation registerTexture(TextureModelKey textureModelKey, File file) {
        NativeImage nativeImage;
        Minecraft client = Minecraft.m_91087_();
        net.minecraft.client.renderer.texture.TextureManager textureManager = client.m_91097_();
        NativeImage nativeImage2 = nativeImage = textureModelKey.getSkinModel() == SkinModel.HUMANOID || textureModelKey.getSkinModel() == SkinModel.HUMANOID_SLIM ? TextureManager.getNativePlayerImage(file) : TextureManager.getNativeImage(file);
        if (nativeImage == null) {
            log.error("{} Unable to create native image for file {}.", (Object)LOG_PREFIX, (Object)file);
            return null;
        }
        DynamicTexture dynamicTexture = new DynamicTexture(nativeImage);
        String resourceName = TextureManager.getResourceName(textureModelKey);
        ResourceLocation resourceLocation = textureManager.m_118490_(resourceName, dynamicTexture);
        log.debug("{} Registered image {} as texture {} with {}.", (Object)LOG_PREFIX, (Object)nativeImage, (Object)dynamicTexture, (Object)resourceLocation);
        return resourceLocation;
    }

    public static ResourceLocation addRemoteTexture(TextureModelKey textureModelKey, String remoteUrl, Path targetDirectory) {
        BufferedImage image;
        if (!UrlValidator.isValidUrl(remoteUrl)) {
            TextureManager.urlLoadErrorMessage(textureModelKey, remoteUrl, "Invalid URL");
            return null;
        }
        ResourceLocation cachedTexture = TextureManager.getCachedTexture(textureModelKey, targetDirectory);
        if (cachedTexture != null) {
            log.debug("{} Found downloaded file in cache, will re-used {} for {}", (Object)LOG_PREFIX, (Object)cachedTexture, (Object)remoteUrl);
            return cachedTexture;
        }
        try {
            URL remoteImageURL = new URL(remoteUrl);
            HttpURLConnection connection = (HttpURLConnection)remoteImageURL.openConnection();
            if (connection.getResponseCode() == 301 || connection.getResponseCode() == 302) {
                String redirectUrl = connection.getHeaderField("Location");
                log.debug("{} Following redirect from {} > {}", (Object)LOG_PREFIX, (Object)remoteUrl, (Object)redirectUrl);
                remoteUrl = redirectUrl;
            } else if (connection.getResponseCode() != 200) {
                TextureManager.urlLoadErrorMessage(textureModelKey, remoteUrl, connection.getResponseMessage());
                return null;
            }
        }
        catch (IOException | IllegalArgumentException exception) {
            TextureManager.urlLoadErrorMessage(textureModelKey, remoteUrl, exception.getMessage());
            return null;
        }
        try {
            image = ImageIO.read(new URL(remoteUrl));
        }
        catch (IOException | IllegalArgumentException exception) {
            TextureManager.processingErrorMessage(textureModelKey, remoteUrl, exception.getMessage());
            return null;
        }
        if (image == null) {
            TextureManager.processingErrorMessage(textureModelKey, remoteUrl, "Unable to get any valid texture");
            return null;
        }
        if (image.getWidth() < 32 || image.getHeight() < 32 || image.getWidth() % 32 != 0 || image.getHeight() % 32 != 0) {
            TextureManager.processingErrorMessage(textureModelKey, remoteUrl, String.format("Got %dx%d, but expected 32x32 or multiple of 32", image.getWidth(), image.getHeight()));
            return null;
        }
        UUID uuid = textureModelKey.getUUID();
        File file = targetDirectory.resolve(TextureManager.getFileName(uuid)).toFile();
        try {
            ImageIO.write((RenderedImage)image, "png", file);
        }
        catch (IOException | IllegalArgumentException exception) {
            TextureManager.processingErrorMessage(textureModelKey, remoteUrl, exception.getMessage());
            return null;
        }
        return TextureManager.registerTexture(textureModelKey, file);
    }

    public static String getResourceName(TextureModelKey textureModelKey) {
        return TextureManager.getResourceName(textureModelKey.getUUID().toString(), textureModelKey.getSubType());
    }

    public static String getResourceName(String name, String type) {
        return (TEXTURE_PREFIX + type + "_" + name.replaceAll("[^a-z0-9_.-]", "")).toLowerCase();
    }

    public static String getFileName(UUID uuid) {
        return TextureManager.getFileName(uuid.toString());
    }

    public static String getFileName(String name) {
        return name.replaceAll("[^a-z0-9_.-]", "") + ".png";
    }

    public static ResourceLocation getCachedTexture(TextureModelKey textureModelKey, Path targetDirectory) {
        String fileName = String.format("%s.png", textureModelKey.getUUID());
        File file = targetDirectory.resolve(fileName).toFile();
        if (file.exists()) {
            log.debug("{} Found texture file in cache, will re-used file {} for {}", (Object)LOG_PREFIX, (Object)file, (Object)textureModelKey);
            return TextureManager.registerTexture(textureModelKey, file);
        }
        return null;
    }

    public static ResourceLocation searchCachedTexture(TextureModelKey textureModelKey, Path targetDirectory) {
        ResourceLocation resourceLocation = TextureManager.getCachedTexture(textureModelKey, targetDirectory);
        if (resourceLocation != null) {
            return resourceLocation;
        }
        UUID textureUUID = textureModelKey.getUUID();
        for (File file : targetDirectory.toFile().listFiles()) {
            String filename;
            UUID uuid;
            if (file == null || !textureUUID.equals(uuid = TextureManager.getUUIDFromFilename(filename = file.getName()))) continue;
            log.debug("{} Found texture file in cache directory, will re-used file {} for {}", (Object)LOG_PREFIX, (Object)file, (Object)textureModelKey);
            return TextureManager.registerTexture(textureModelKey, file);
        }
        return null;
    }

    public static NativeImage getNativeImage(File file) {
        return TextureManager.getNativeImage(file, false);
    }

    public static NativeImage getNativePlayerImage(File file) {
        return TextureManager.getNativeImage(file, true);
    }

    public static NativeImage getNativeImage(File file, boolean legacySupport) {
        NativeImage nativeImage;
        try {
            FileInputStream inputStream = new FileInputStream(file);
            nativeImage = NativeImage.m_85058_((InputStream)inputStream);
            ((InputStream)inputStream).close();
        }
        catch (Exception exception) {
            log.error("{} Unable to get native image for file {} because of:", (Object)LOG_PREFIX, (Object)file, (Object)exception);
            return null;
        }
        if (legacySupport && nativeImage.m_84982_() == 64 && nativeImage.m_85084_() == 32) {
            log.info("{} Processing legacy image {} from 64x32 to 64x64 ...", (Object)LOG_PREFIX, (Object)nativeImage);
            nativeImage = TextureManager.getNativeImageFromLegacyImage(nativeImage);
        }
        return nativeImage;
    }

    public static NativeImage getNativeImageFromLegacyImage(NativeImage legacyNativeImage) {
        NativeImage nativeImage = new NativeImage(64, 64, true);
        nativeImage.m_85054_(legacyNativeImage);
        legacyNativeImage.close();
        nativeImage.m_84997_(0, 32, 64, 32, 0);
        nativeImage.m_85025_(4, 16, 16, 32, 4, 4, true, false);
        nativeImage.m_85025_(8, 16, 16, 32, 4, 4, true, false);
        nativeImage.m_85025_(0, 20, 24, 32, 4, 12, true, false);
        nativeImage.m_85025_(4, 20, 16, 32, 4, 12, true, false);
        nativeImage.m_85025_(8, 20, 8, 32, 4, 12, true, false);
        nativeImage.m_85025_(12, 20, 16, 32, 4, 12, true, false);
        nativeImage.m_85025_(44, 16, -8, 32, 4, 4, true, false);
        nativeImage.m_85025_(48, 16, -8, 32, 4, 4, true, false);
        nativeImage.m_85025_(40, 20, 0, 32, 4, 12, true, false);
        nativeImage.m_85025_(44, 20, -8, 32, 4, 12, true, false);
        nativeImage.m_85025_(48, 20, -16, 32, 4, 12, true, false);
        nativeImage.m_85025_(52, 20, -8, 32, 4, 12, true, false);
        return nativeImage;
    }

    public static TextureModelKey getTextureModelKey(SkinModel skinModel, File textureFile) {
        String filename = textureFile.getName();
        UUID uuid = TextureManager.getUUIDFromFilename(filename);
        return new TextureModelKey(uuid, skinModel);
    }

    public static UUID getUUIDFromFilename(String fileName) {
        try {
            return UUID.fromString(fileName.substring(0, fileName.indexOf(46)));
        }
        catch (IllegalArgumentException e) {
            return UUID.nameUUIDFromBytes(fileName.getBytes());
        }
    }

    private static void processingErrorMessage(TextureModelKey textureModelKey, String remoteUrl, String reason) {
        String errorMessage = String.format("Unable to process texture from %s: %s", remoteUrl, reason);
        log.error("{} {}", (Object)LOG_PREFIX, (Object)errorMessage);
        TextureManager.addErrorMessage(textureModelKey, errorMessage);
    }

    private static void urlLoadErrorMessage(TextureModelKey textureModelKey, String remoteUrl, String reason) {
        String errorMessage = String.format("Unable to load texture from %s: %s", remoteUrl, reason);
        log.error("{} {}", (Object)LOG_PREFIX, (Object)errorMessage);
        TextureManager.addErrorMessage(textureModelKey, errorMessage);
    }

    private static void addErrorMessage(TextureModelKey textureModelKey, String errorMessage) {
        errorMessageMap.put(textureModelKey, errorMessage);
        lastErrorMessage = errorMessage;
    }

    public static boolean hasLastErrorMessage() {
        return lastErrorMessage != null && !lastErrorMessage.isEmpty();
    }

    public static String getLastErrorMessage() {
        return lastErrorMessage;
    }

    public static void clearLastErrorMessage() {
        lastErrorMessage = null;
    }
}

