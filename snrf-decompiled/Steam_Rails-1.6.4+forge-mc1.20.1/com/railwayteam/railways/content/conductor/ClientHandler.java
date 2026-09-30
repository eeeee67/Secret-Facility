/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.world.entity.Entity
 *  org.jetbrains.annotations.Nullable
 */
package com.railwayteam.railways.content.conductor;

import com.railwayteam.railways.content.conductor.ConductorEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import org.jetbrains.annotations.Nullable;

public class ClientHandler {
    public static boolean isPlayerMountedOnCamera() {
        return Minecraft.m_91087_().f_91075_ instanceof ConductorEntity;
    }

    @Nullable
    public static ConductorEntity getPlayerMountedOnCamera() {
        ConductorEntity ce;
        Entity entity = Minecraft.m_91087_().f_91075_;
        return entity instanceof ConductorEntity ? (ce = (ConductorEntity)entity) : null;
    }

    public static boolean isPossessed(ConductorEntity conductor) {
        return ClientHandler.getPlayerMountedOnCamera() == conductor;
    }
}

