/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.CreateClient
 *  com.simibubi.create.content.trains.entity.Carriage
 *  com.simibubi.create.content.trains.entity.CarriageBogey
 *  com.simibubi.create.content.trains.entity.CarriageContraptionEntity
 *  com.simibubi.create.content.trains.entity.Train
 *  com.simibubi.create.foundation.utility.Color
 *  net.minecraft.client.Minecraft
 *  net.minecraft.core.particles.DustParticleOptions
 *  net.minecraft.core.particles.ParticleOptions
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.Vec3
 *  org.joml.Vector3f
 */
package com.railwayteam.railways.content.train_debug;

import com.simibubi.create.CreateClient;
import com.simibubi.create.content.trains.entity.Carriage;
import com.simibubi.create.content.trains.entity.CarriageBogey;
import com.simibubi.create.content.trains.entity.CarriageContraptionEntity;
import com.simibubi.create.content.trains.entity.Train;
import com.simibubi.create.foundation.utility.Color;
import net.minecraft.client.Minecraft;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;

public class TravellingPointVisualizer {
    public static void debugTrain(Train train) {
        Minecraft mc = Minecraft.m_91087_();
        Entity cameraEntity = mc.f_91075_;
        if (cameraEntity == null) {
            return;
        }
        for (Carriage carriage : train.carriages) {
            Color color = Color.rainbowColor((int)carriage.hashCode());
            AABB box = carriage.getDimensional((Level)cameraEntity.f_19853_).entity.get() == null ? null : ((CarriageContraptionEntity)carriage.getDimensional((Level)cameraEntity.f_19853_).entity.get()).m_20191_();
            for (CarriageBogey bogey : carriage.bogeys) {
                if (bogey == null || bogey.leading() == null || bogey.trailing() == null || bogey.leading().edge == null || bogey.trailing().edge == null) continue;
                Vec3 leadPos = bogey.leading().getPosition(train.graph);
                Vec3 trailPos = bogey.trailing().getPosition(train.graph);
                mc.f_91073_.m_7106_((ParticleOptions)new DustParticleOptions(new Vector3f(0.0f, 1.0f, 0.0f), 2.0f), leadPos.f_82479_, leadPos.f_82480_ + 2.0, leadPos.f_82481_, 0.0, 0.0, 0.0);
                mc.f_91073_.m_7106_((ParticleOptions)new DustParticleOptions(new Vector3f(1.0f, 0.0f, 0.0f), 2.0f), trailPos.f_82479_, trailPos.f_82480_ + 2.0, trailPos.f_82481_, 0.0, 0.0, 0.0);
                CreateClient.OUTLINER.showLine((Object)(carriage.id * 2 + (bogey == carriage.leadingBogey() ? 0 : 1)), bogey.leading().getPosition(train.graph), bogey.trailing().getPosition(train.graph)).colored(color).lineWidth(0.125f);
            }
        }
    }
}

