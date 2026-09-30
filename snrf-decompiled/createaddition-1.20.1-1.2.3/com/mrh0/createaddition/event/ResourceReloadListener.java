/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.server.packs.resources.ResourceManager
 *  net.minecraft.server.packs.resources.ResourceManagerReloadListener
 */
package com.mrh0.createaddition.event;

import com.mrh0.createaddition.sound.CASoundScapes;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.ResourceManagerReloadListener;

public class ResourceReloadListener
implements ResourceManagerReloadListener {
    public void m_6213_(ResourceManager resourceManager) {
        CASoundScapes.invalidateAll();
    }
}

