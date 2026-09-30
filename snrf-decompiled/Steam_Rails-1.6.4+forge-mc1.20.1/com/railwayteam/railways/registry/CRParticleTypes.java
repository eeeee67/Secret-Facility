/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.foundation.particle.ICustomParticleData
 *  com.simibubi.create.foundation.utility.Lang
 *  dev.architectury.injectables.annotations.ExpectPlatform
 *  dev.architectury.injectables.annotations.ExpectPlatform$Transformed
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.particle.ParticleEngine
 *  net.minecraft.core.particles.ParticleOptions
 *  net.minecraft.core.particles.ParticleType
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 */
package com.railwayteam.railways.registry;

import com.railwayteam.railways.content.smokestack.particles.chimneypush.ChimneyPushParticleData;
import com.railwayteam.railways.content.smokestack.particles.legacy.SmokeParticleData;
import com.railwayteam.railways.content.smokestack.particles.puffs.PuffSmokeParticleData;
import com.railwayteam.railways.registry.forge.CRParticleTypesParticleEntryImpl;
import com.simibubi.create.foundation.particle.ICustomParticleData;
import com.simibubi.create.foundation.utility.Lang;
import dev.architectury.injectables.annotations.ExpectPlatform;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.ParticleEngine;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

public enum CRParticleTypes {
    SMOKE(SmokeParticleData::new),
    SMOKE_PUFF_SMALL(PuffSmokeParticleData.Small::new),
    SMOKE_PUFF_MEDIUM(PuffSmokeParticleData.Medium::new),
    CHIMNEYPUSH_SMALL(ChimneyPushParticleData.Small::new),
    CHIMNEYPUSH_MEDIUM(ChimneyPushParticleData.Medium::new);

    private final ParticleEntry<?> entry;

    private <D extends ParticleOptions> CRParticleTypes(Supplier<? extends ICustomParticleData<D>> typeFactory) {
        String name = Lang.asId((String)this.name());
        this.entry = new ParticleEntry(name, typeFactory);
    }

    public ParticleType<?> get() {
        return this.entry.object;
    }

    public String parameter() {
        return this.entry.name;
    }

    public static void init() {
    }

    @OnlyIn(value=Dist.CLIENT)
    public static void registerFactories() {
        for (CRParticleTypes particle : CRParticleTypes.values()) {
            particle.entry.registerFactory(Minecraft.m_91087_().f_91061_);
        }
    }

    private static class ParticleEntry<D extends ParticleOptions> {
        private final String name;
        private final Supplier<? extends ICustomParticleData<D>> typeFactory;
        private final ParticleType<D> object;

        public ParticleEntry(String name, Supplier<? extends ICustomParticleData<D>> typeFactory) {
            this.name = name;
            this.typeFactory = typeFactory;
            this.object = this.typeFactory.get().createType();
            ParticleEntry.register(name, () -> this.object);
        }

        /*
         * WARNING - void declaration
         */
        @ExpectPlatform
        @ExpectPlatform.Transformed
        private static void register(String id, Supplier<ParticleType<?>> supplier) {
            void var1_1;
            CRParticleTypesParticleEntryImpl.register(id, var1_1);
        }

        @OnlyIn(value=Dist.CLIENT)
        public void registerFactory(ParticleEngine engine) {
            ParticleEntry.registerFactory(this.object, engine, this.typeFactory.get());
        }

        /*
         * WARNING - void declaration
         */
        @OnlyIn(value=Dist.CLIENT)
        @ExpectPlatform
        @ExpectPlatform.Transformed
        private static <T extends ParticleOptions> void registerFactory(ParticleType<T> object, ParticleEngine engine, ICustomParticleData<T> customParticleData) {
            void var2_2;
            void var1_1;
            CRParticleTypesParticleEntryImpl.registerFactory(object, (ParticleEngine)var1_1, var2_2);
        }
    }
}

