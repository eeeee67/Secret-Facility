/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.util.Pair
 *  it.unimi.dsi.fastutil.objects.Object2IntMap
 *  net.minecraft.network.syncher.EntityDataAccessor
 *  net.minecraft.network.syncher.SynchedEntityData
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.world.entity.Entity
 */
package org.embeddedt.modernfix.entity;

import com.mojang.datafixers.util.Pair;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import org.embeddedt.modernfix.ModernFix;
import org.embeddedt.modernfix.packet.EntityIDSyncPacket;
import org.embeddedt.modernfix.platform.ModernFixPlatformHooks;

public class EntityDataIDSyncHandler {
    private static Map<Class<? extends Entity>, List<Pair<String, Integer>>> fieldsToSyncMap;

    public static void onDatapackSyncEvent(ServerPlayer targetPlayer) {
        if (targetPlayer != null) {
            if (fieldsToSyncMap == null) {
                fieldsToSyncMap = new HashMap<Class<? extends Entity>, List<Pair<String, Integer>>>();
                Object2IntMap entityPoolMap = SynchedEntityData.f_135343_;
                ArrayList<Field> fieldsToSync = new ArrayList<Field>();
                for (Class eClass : entityPoolMap.keySet()) {
                    fieldsToSync.clear();
                    try {
                        Field[] classFields = eClass.getDeclaredFields();
                        for (Field field : classFields) {
                            if (!Modifier.isStatic(field.getModifiers())) continue;
                            field.setAccessible(true);
                            Object o = field.get(null);
                            if (o == null || !EntityDataAccessor.class.isAssignableFrom(o.getClass())) continue;
                            fieldsToSync.add(field);
                        }
                        for (Field field : fieldsToSync) {
                            int id = ((EntityDataAccessor)field.get(null)).f_135010_;
                            fieldsToSyncMap.computeIfAbsent(eClass, k -> new ArrayList()).add(Pair.of((Object)field.getName(), (Object)id));
                        }
                    }
                    catch (Throwable e) {
                        ModernFix.LOGGER.error("Skipping entity ID sync for {}: {}", (Object)eClass.getName(), (Object)e);
                    }
                }
            }
            EntityIDSyncPacket packet = new EntityIDSyncPacket(fieldsToSyncMap);
            ModernFix.LOGGER.debug("Sending ID correction packet to client with " + fieldsToSyncMap.size() + " classes");
            ModernFixPlatformHooks.INSTANCE.sendPacket(targetPlayer, packet);
        }
    }
}

