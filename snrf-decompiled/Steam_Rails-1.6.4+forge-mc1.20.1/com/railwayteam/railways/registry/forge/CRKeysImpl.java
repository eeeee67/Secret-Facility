/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.KeyMapping
 *  net.minecraftforge.client.event.RegisterKeyMappingsEvent
 */
package com.railwayteam.railways.registry.forge;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.KeyMapping;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;

public class CRKeysImpl {
    private static final List<KeyMapping> KEYBINDS = new ArrayList<KeyMapping>();

    public static void registerKeyBinding(KeyMapping keyMapping) {
        KEYBINDS.add(keyMapping);
    }

    public static void onRegisterKeyMappings(RegisterKeyMappingsEvent event) {
        for (KeyMapping keyMapping : KEYBINDS) {
            event.register(keyMapping);
        }
    }

    public static int getBoundCode(KeyMapping keyMapping) {
        return keyMapping.getKey().m_84873_();
    }
}

