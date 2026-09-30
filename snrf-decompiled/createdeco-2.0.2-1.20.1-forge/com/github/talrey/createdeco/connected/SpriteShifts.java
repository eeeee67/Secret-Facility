/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.foundation.block.connected.AllCTTypes
 *  com.simibubi.create.foundation.block.connected.CTSpriteShiftEntry
 *  com.simibubi.create.foundation.block.connected.CTSpriteShifter
 *  com.simibubi.create.foundation.block.connected.CTType
 *  com.simibubi.create.foundation.utility.Couple
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.item.DyeColor
 */
package com.github.talrey.createdeco.connected;

import com.github.talrey.createdeco.CreateDecoMod;
import com.github.talrey.createdeco.ItemRegistry;
import com.simibubi.create.foundation.block.connected.AllCTTypes;
import com.simibubi.create.foundation.block.connected.CTSpriteShiftEntry;
import com.simibubi.create.foundation.block.connected.CTSpriteShifter;
import com.simibubi.create.foundation.block.connected.CTType;
import com.simibubi.create.foundation.utility.Couple;
import java.util.HashMap;
import java.util.Locale;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.DyeColor;

public class SpriteShifts {
    public static final HashMap<String, CTSpriteShiftEntry> METAL_WINDOWS = new HashMap();
    public static final HashMap<String, CTSpriteShiftEntry> SHEET_METAL_SIDES = new HashMap();
    public static final HashMap<String, CTSpriteShiftEntry> CATWALK_TOPS = new HashMap();
    public static final HashMap<DyeColor, Couple<CTSpriteShiftEntry>> VAULT_TOP = new HashMap();
    public static final HashMap<DyeColor, Couple<CTSpriteShiftEntry>> VAULT_FRONT = new HashMap();
    public static final HashMap<DyeColor, Couple<CTSpriteShiftEntry>> VAULT_SIDE = new HashMap();
    public static final HashMap<DyeColor, Couple<CTSpriteShiftEntry>> VAULT_BOTTOM = new HashMap();

    private static Couple<CTSpriteShiftEntry> vault(DyeColor color, String face) {
        String prefixed = "block/palettes/shipping_containers/" + color + "/vault_" + face;
        return Couple.createWithContext(medium -> CTSpriteShifter.getCT((CTType)AllCTTypes.RECTANGLE, (ResourceLocation)CreateDecoMod.id(prefixed + "_small"), (ResourceLocation)CreateDecoMod.id(medium != false ? prefixed + "_medium" : prefixed + "_large")));
    }

    private static void populateMaps() {
        for (DyeColor color : DyeColor.values()) {
            VAULT_TOP.put(color, SpriteShifts.vault(color, "top"));
            VAULT_BOTTOM.put(color, SpriteShifts.vault(color, "bottom"));
            VAULT_FRONT.put(color, SpriteShifts.vault(color, "front"));
            VAULT_SIDE.put(color, SpriteShifts.vault(color, "side"));
        }
        for (String metal : ItemRegistry.METAL_TYPES.keySet()) {
            String path = "block/palettes/sheet_metal/" + metal.toLowerCase(Locale.ROOT).replaceAll(" ", "_") + "_sheet_metal";
            ResourceLocation blockTexture = new ResourceLocation("createdeco", path);
            ResourceLocation connectedTexture = new ResourceLocation("createdeco", path + "_connected");
            SHEET_METAL_SIDES.put(metal, CTSpriteShifter.getCT((CTType)AllCTTypes.VERTICAL, (ResourceLocation)blockTexture, (ResourceLocation)connectedTexture));
            path = "block/palettes/catwalks/" + metal.toLowerCase(Locale.ROOT).replaceAll(" ", "_") + "_catwalk";
            blockTexture = new ResourceLocation("createdeco", path);
            connectedTexture = new ResourceLocation("createdeco", path + "_connected");
            CATWALK_TOPS.put(metal, CTSpriteShifter.getCT((CTType)AllCTTypes.OMNIDIRECTIONAL, (ResourceLocation)blockTexture, (ResourceLocation)connectedTexture));
            path = "block/palettes/windows/" + metal.toLowerCase(Locale.ROOT).replaceAll(" ", "_") + "_window";
            blockTexture = new ResourceLocation("createdeco", path);
            connectedTexture = new ResourceLocation("createdeco", path + "_connected");
            METAL_WINDOWS.put(metal, CTSpriteShifter.getCT((CTType)AllCTTypes.VERTICAL, (ResourceLocation)blockTexture, (ResourceLocation)connectedTexture));
        }
    }

    static {
        SpriteShifts.populateMaps();
    }
}

