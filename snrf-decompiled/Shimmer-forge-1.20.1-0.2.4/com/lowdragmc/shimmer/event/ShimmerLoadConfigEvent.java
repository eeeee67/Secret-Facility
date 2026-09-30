/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.resources.ResourceLocation
 */
package com.lowdragmc.shimmer.event;

import com.lowdragmc.shimmer.Configuration;
import com.lowdragmc.shimmer.event.ShimmerEvent;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.resources.ResourceLocation;

public class ShimmerLoadConfigEvent
implements ShimmerEvent {
    final Map<String, String> additionConfigurations = new HashMap<String, String>();

    public void addConfiguration(String modId, String configuration) {
        this.additionConfigurations.put(modId, configuration);
    }

    public void addConfiguration(ResourceLocation configurationPath) {
        Configuration.readConfiguration(configurationPath).ifPresent(configString -> this.additionConfigurations.put(configurationPath.m_135827_(), (String)configString));
    }

    public Map<String, String> getConfiguration() {
        return Map.copyOf(this.additionConfigurations);
    }
}

