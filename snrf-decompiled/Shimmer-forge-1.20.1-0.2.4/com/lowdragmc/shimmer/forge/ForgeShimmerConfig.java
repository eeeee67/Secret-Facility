/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraftforge.common.ForgeConfigSpec$BooleanValue
 *  net.minecraftforge.common.ForgeConfigSpec$Builder
 *  net.minecraftforge.common.ForgeConfigSpec$IntValue
 *  net.minecraftforge.fml.ModLoadingContext
 *  net.minecraftforge.fml.config.IConfigSpec
 *  net.minecraftforge.fml.config.ModConfig$Type
 */
package com.lowdragmc.shimmer.forge;

import com.lowdragmc.shimmer.ShimmerConstants;
import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.config.IConfigSpec;
import net.minecraftforge.fml.config.ModConfig;

public class ForgeShimmerConfig {
    private static ForgeConfigSpec.IntValue UBO_OFFSET;
    private static ForgeConfigSpec.BooleanValue BLOCK_BLOOM;
    private static ForgeConfigSpec.BooleanValue LIGHT_MAP;
    private static ForgeConfigSpec.BooleanValue COLORED_LIGHT_ENABLE;
    private static ForgeConfigSpec.BooleanValue BLOOM_ENABLE;
    private static ForgeConfigSpec.BooleanValue ADDITIVE_BLEND;
    private static ForgeConfigSpec.IntValue BLOOM_COLOR_ATTACHMENT_NUMBER;
    private static ForgeConfigSpec.BooleanValue INSERT_SHADER_INFO;
    private static ForgeConfigSpec.BooleanValue ENABLE_BUILDIN_SETTING;

    public static ForgeConfigSpec.IntValue getUboOffset() {
        if (UBO_OFFSET == null) {
            ForgeShimmerConfig.logAccessUnInit("UBO_OFFSET");
            ForgeShimmerConfig.registerConfig();
        }
        return UBO_OFFSET;
    }

    public static ForgeConfigSpec.BooleanValue getBlockBloom() {
        if (BLOCK_BLOOM == null) {
            ForgeShimmerConfig.logAccessUnInit("BLOCK_BLOOM");
            ForgeShimmerConfig.registerConfig();
        }
        return BLOCK_BLOOM;
    }

    public static ForgeConfigSpec.BooleanValue getLightMap() {
        if (LIGHT_MAP == null) {
            ForgeShimmerConfig.logAccessUnInit("LIGHT_MAP");
            ForgeShimmerConfig.registerConfig();
        }
        return LIGHT_MAP;
    }

    public static ForgeConfigSpec.BooleanValue getColoredLightEnable() {
        if (COLORED_LIGHT_ENABLE == null) {
            ForgeShimmerConfig.logAccessUnInit("COLORED_LIGHT_ENABLE");
            ForgeShimmerConfig.registerConfig();
        }
        return COLORED_LIGHT_ENABLE;
    }

    public static ForgeConfigSpec.BooleanValue getBloomEnable() {
        if (BLOOM_ENABLE == null) {
            ForgeShimmerConfig.logAccessUnInit("BLOOM_ENABLE");
            ForgeShimmerConfig.registerConfig();
        }
        return BLOOM_ENABLE;
    }

    public static ForgeConfigSpec.BooleanValue getAdditiveBlend() {
        if (ADDITIVE_BLEND == null) {
            ForgeShimmerConfig.logAccessUnInit("ADDITIVE_BLEND");
            ForgeShimmerConfig.registerConfig();
        }
        return ADDITIVE_BLEND;
    }

    public static ForgeConfigSpec.IntValue getBloomColorAttachmentNumber() {
        if (BLOOM_COLOR_ATTACHMENT_NUMBER == null) {
            ForgeShimmerConfig.logAccessUnInit("BLOOM_COLOR_ATTACHMENT_NUMBER");
            ForgeShimmerConfig.registerConfig();
        }
        return BLOOM_COLOR_ATTACHMENT_NUMBER;
    }

    public static ForgeConfigSpec.BooleanValue getInsertShaderInfo() {
        if (INSERT_SHADER_INFO == null) {
            ForgeShimmerConfig.logAccessUnInit("INSERT_SHADER_INFO");
            ForgeShimmerConfig.registerConfig();
        }
        return INSERT_SHADER_INFO;
    }

    public static ForgeConfigSpec.BooleanValue getEnableBuildinSetting() {
        if (ENABLE_BUILDIN_SETTING == null) {
            ForgeShimmerConfig.logAccessUnInit("ENABLE_BUILDIN_SETTING");
            ForgeShimmerConfig.registerConfig();
        }
        return ENABLE_BUILDIN_SETTING;
    }

    private static void logAccessUnInit(String configValueName) {
        ShimmerConstants.LOGGER.error("trying to access uninitialized shimmer config value:{},see stacktrace at debug log file", (Object)configValueName);
        ShimmerConstants.LOGGER.debug("{} thread stacktrace", (Object)Thread.currentThread().getName());
        for (StackTraceElement element : Thread.currentThread().getStackTrace()) {
            ShimmerConstants.LOGGER.debug((Object)element);
        }
    }

    public static void registerConfig() {
        ForgeConfigSpec.Builder clientBuilder = new ForgeConfigSpec.Builder();
        ForgeShimmerConfig.registerClientConfig(clientBuilder);
        ModLoadingContext.get().registerConfig(ModConfig.Type.CLIENT, (IConfigSpec)clientBuilder.build());
    }

    private static void registerClientConfig(ForgeConfigSpec.Builder builder) {
        UBO_OFFSET = builder.comment(new String[]{"setting UBO offset", "-1 for auto setting", "maximum is limited by your gpu,the OpenGL constant:GL_MAX_UNIFORM_BUFFER_BINDINGS-1,at least 36-1"}).defineInRange("UBO offset", -1, -1, 128);
        BLOCK_BLOOM = builder.comment(new String[]{"setting block bloom", "true for effect on", "Block bloom only, does not apply to post-processing"}).define("Block Bloom Effect", true);
        LIGHT_MAP = builder.comment(new String[]{"using light analyzeShaderProperties for more realistic lighting", "true for light analyzeShaderProperties ON", "If using the light analyzeShaderProperties, the light is more realistic and avoid lights through the wall. The light is smoother when closed. It is a tradeoff."}).define("Using Light Map", true);
        COLORED_LIGHT_ENABLE = builder.define("enable colored light", true);
        BLOOM_ENABLE = builder.define("enable bloom effect", true);
        ADDITIVE_BLEND = builder.comment(new String[]{"using additive blend for colored lights ", "true - vivid, false - realistic"}).define("additive effect", false);
        BLOOM_COLOR_ATTACHMENT_NUMBER = builder.comment("the color attachment number used for store bloom information\nrange from 1 (0 for vanilla use) to GL_MAX_COLOR_ATTACHMENTS-1, at least 8-1\n").defineInRange("bloom color attachment number", 1, 1, 16);
        INSERT_SHADER_INFO = builder.comment("whether inset shader name into shader source file or not\n").define("inset shader", false);
        ENABLE_BUILDIN_SETTING = builder.comment("whether enable buildin shimmer.json\n").define("enable buildin setting", true);
    }
}

