/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.resources.ResourceLocation
 */
package de.markusbordihn.easynpc;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;
import net.minecraft.resources.ResourceLocation;

public final class Constants {
    public static final String LOG_NAME = "Easy NPC";
    public static final String LOG_ICON = "\ud83d\udde3";
    public static final String LOG_REGISTER_PREFIX = "\ud83d\udde3 Register Easy NPC";
    public static final String MOD_COMMAND = "easy_npc";
    public static final String MOD_ID = "easy_npc";
    public static final String MOD_NAME = "Easy NPC";
    public static final String MOD_URL = "https://www.curseforge.com/minecraft/mc-mods/easy-npc";
    public static final String MINECRAFT_PREFIX = "minecraft";
    public static final String TEXT_PREFIX = "text.easy_npc.";
    public static final String ITEM_PREFIX = "item.easy_npc.";
    public static final String ENTITY_PREFIX = "entity.easy_npc.";
    public static final String TEXT_CONFIG_PREFIX = "text.easy_npc.config.";
    public static final String TEXT_ITEM_PREFIX = "text.easy_npc.item.";
    public static final String CONTAINER_PREFIX = "text.easy_npc.container.";
    public static final String NPC_NBT_SUFFIX = ".npc.nbt";
    public static final int FONT_COLOR_BLACK = 0;
    public static final int FONT_COLOR_DARK_GREEN = 43520;
    public static final int FONT_COLOR_DEFAULT = 0x404040;
    public static final int FONT_COLOR_GRAY = 0xAAAAAA;
    public static final int FONT_COLOR_GREEN = 0x55FF55;
    public static final int FONT_COLOR_RED = 0xFF5555;
    public static final int FONT_COLOR_WHITE = 0xFFFFFF;
    public static final int FONT_COLOR_YELLOW = 0xFFFF55;
    public static final int FONT_COLOR_LIGHT_GRAY = 0xA0A0A0;
    public static final UUID BLANK_UUID = new UUID(0L, 0L);
    public static final ResourceLocation BLANK_ENTITY_TEXTURE = new ResourceLocation("easy_npc", "textures/entity/blank.png");
    public static final ResourceLocation TEXTURE_DEMO_BACKGROUND = new ResourceLocation("minecraft", "textures/gui/demo_background.png");
    public static final ResourceLocation TEXTURE_DIALOG = new ResourceLocation("easy_npc", "textures/gui/dialog.png");
    public static final ResourceLocation TEXTURE_CONFIGURATION = new ResourceLocation("easy_npc", "textures/gui/configuration.png");
    public static final ResourceLocation TEXTURE_SPAWNER = new ResourceLocation("easy_npc", "textures/gui/spawner.png");
    public static final ResourceLocation TEXTURE_INVENTORY = new ResourceLocation("minecraft", "textures/gui/container/inventory.png");
    public static final float MATH_27DEG_TO_RAD = 0.47123894f;
    public static final float MATH_27DEG_TO_RAD_INVERTED = -0.47123894f;
    public static final float HALF_OF_PI = 1.5707964f;
    public static final float PI_180DEG = (float)Math.PI / 180;
    public static final int NPC_DATA_VERSION = 1;
    public static final UUID EMPTY_UUID = new UUID(0L, 0L);
    public static final String MOD_ARMOURERS_WORKSHOP_ID = "armourers_workshop";
    public static final String MOD_ARMOURERS_WORKSHOP_NAME = "Armourer's Workshop";
    public static Path GAME_DIR = Paths.get("", new String[0]).toAbsolutePath();
    public static Path CONFIG_DIR = GAME_DIR.resolve("config");
    public static Path WORLD_DIR = GAME_DIR.resolve("world");

    private Constants() {
    }
}

