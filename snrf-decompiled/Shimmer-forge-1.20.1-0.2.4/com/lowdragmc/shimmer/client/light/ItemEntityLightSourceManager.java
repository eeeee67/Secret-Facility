/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.MinMaxPriorityQueue
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.player.LocalPlayer
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.item.ItemEntity
 *  org.jetbrains.annotations.NotNull
 */
package com.lowdragmc.shimmer.client.light;

import com.google.common.collect.MinMaxPriorityQueue;
import com.lowdragmc.shimmer.client.light.ColorPointLight;
import com.lowdragmc.shimmer.client.light.LightManager;
import java.util.ArrayList;
import java.util.Comparator;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import org.jetbrains.annotations.NotNull;

public class ItemEntityLightSourceManager {
    private static final int MAX_ITEM_ENTITY_LIGHT_COUNT = 64;
    private static final int MAX_ACCOUNTED_ITEM_ENTITY_LIGHT_DISTANCE = 32;
    public static final ArrayList<@NotNull ColorPointLight> renderLights = new ArrayList();
    private static final MinMaxPriorityQueue<ItemEntityLight> collectLights = MinMaxPriorityQueue.orderedBy(Comparator.comparingDouble(ItemEntityLight::distance)).expectedSize(64).create();

    public static void tickItemEntity(ItemEntity item) {
        if (!item.m_9236_().m_5776_()) {
            return;
        }
        if (!item.m_6084_()) {
            return;
        }
        LocalPlayer player = Minecraft.m_91087_().f_91074_;
        if (player == null) {
            return;
        }
        float distance = item.m_20270_((Entity)player);
        if (distance > 32.0f) {
            return;
        }
        ColorPointLight light = LightManager.INSTANCE.getItemLight(item.m_32055_(), item.m_20182_());
        if (light == null) {
            return;
        }
        collectLights.add((Object)new ItemEntityLight(distance, light));
    }

    public static void onAllItemEntityTickEnd() {
        renderLights.clear();
        collectLights.forEach(l -> renderLights.add(l.light));
        collectLights.clear();
    }

    public static ArrayList<ColorPointLight> getRenderLights() {
        return renderLights;
    }

    public record ItemEntityLight(float distance, ColorPointLight light) {
    }
}

