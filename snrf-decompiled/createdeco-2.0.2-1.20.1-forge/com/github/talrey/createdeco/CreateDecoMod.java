/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.foundation.data.CreateRegistrate
 *  net.minecraft.resources.ResourceLocation
 *  org.slf4j.Logger
 *  org.slf4j.LoggerFactory
 */
package com.github.talrey.createdeco;

import com.github.talrey.createdeco.BlockRegistry;
import com.github.talrey.createdeco.ItemRegistry;
import com.simibubi.create.foundation.data.CreateRegistrate;
import net.minecraft.resources.ResourceLocation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CreateDecoMod {
    public static final String MOD_ID = "createdeco";
    public static final String NAME = "Create Deco";
    public static final Logger LOGGER = LoggerFactory.getLogger((String)"Create Deco");
    public static final CreateRegistrate REGISTRATE = CreateRegistrate.create((String)"createdeco");

    public static void init() {
        ItemRegistry.init();
        BlockRegistry.init();
    }

    public static ResourceLocation id(String path) {
        return new ResourceLocation(MOD_ID, path);
    }
}

