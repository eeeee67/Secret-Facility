/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.particle.Particle
 *  net.minecraft.core.particles.ParticleOptions
 */
package com.lowdragmc.shimmer.core;

import com.lowdragmc.shimmer.client.postprocessing.PostProcessing;
import net.minecraft.client.particle.Particle;
import net.minecraft.core.particles.ParticleOptions;

public interface IParticleEngine {
    public Particle createPostParticle(PostProcessing var1, ParticleOptions var2, double var3, double var5, double var7, double var9, double var11, double var13);
}

