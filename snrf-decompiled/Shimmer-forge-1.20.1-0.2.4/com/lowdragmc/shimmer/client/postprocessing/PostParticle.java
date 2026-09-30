/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.VertexConsumer
 *  net.minecraft.client.Camera
 *  net.minecraft.client.particle.Particle
 *  net.minecraft.client.particle.ParticleRenderType
 *  net.minecraft.core.particles.ParticleGroup
 *  net.minecraft.world.phys.AABB
 *  org.jetbrains.annotations.NotNull
 */
package com.lowdragmc.shimmer.client.postprocessing;

import com.lowdragmc.shimmer.client.postprocessing.PostProcessing;
import com.mojang.blaze3d.vertex.VertexConsumer;
import java.util.Optional;
import net.minecraft.client.Camera;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.core.particles.ParticleGroup;
import net.minecraft.world.phys.AABB;
import org.jetbrains.annotations.NotNull;

public class PostParticle
extends Particle {
    public final Particle parent;
    public final PostProcessing postProcessing;

    public PostParticle(Particle parent, PostProcessing postProcessing) {
        super(null, 0.0, 0.0, 0.0);
        this.parent = parent;
        this.postProcessing = postProcessing;
    }

    @NotNull
    public Particle m_107268_(float pMultiplier) {
        return this.parent.m_107268_(pMultiplier);
    }

    public void m_172260_(double pXd, double pYd, double pZd) {
        this.parent.m_172260_(pXd, pYd, pZd);
    }

    @NotNull
    public Particle m_6569_(float pScale) {
        return this.parent.m_6569_(pScale);
    }

    public void m_107253_(float pParticleRed, float pParticleGreen, float pParticleBlue) {
        this.parent.m_107253_(pParticleRed, pParticleGreen, pParticleBlue);
    }

    public void m_107257_(int pParticleLifeTime) {
        this.parent.m_107257_(pParticleLifeTime);
    }

    public int m_107273_() {
        return this.parent.m_107273_();
    }

    public void m_5989_() {
        this.parent.m_5989_();
    }

    @NotNull
    public String toString() {
        return "post_" + this.postProcessing.name + "_" + this.parent.toString();
    }

    public void m_107274_() {
        this.parent.m_107274_();
    }

    public void m_107264_(double pX, double pY, double pZ) {
        if (this.parent != null) {
            this.parent.m_107264_(pX, pY, pZ);
        }
    }

    public void m_6257_(double pX, double pY, double pZ) {
        this.parent.m_6257_(pX, pY, pZ);
    }

    public boolean m_107276_() {
        return this.parent.m_107276_();
    }

    @NotNull
    public AABB m_107277_() {
        return this.parent == null ? super.m_107277_() : this.parent.m_107277_();
    }

    public void m_107259_(@NotNull AABB pBb) {
        if (this.parent != null) {
            this.parent.m_107259_(pBb);
        }
    }

    @NotNull
    public Optional<ParticleGroup> m_142654_() {
        return this.parent.m_142654_();
    }

    public void m_5744_(@NotNull VertexConsumer pBuffer, @NotNull Camera pRenderInfo, float pPartialTicks) {
        this.parent.m_5744_(pBuffer, pRenderInfo, pPartialTicks);
    }

    @NotNull
    public ParticleRenderType m_7556_() {
        return this.postProcessing.getParticleType(this.parent.m_7556_());
    }
}

