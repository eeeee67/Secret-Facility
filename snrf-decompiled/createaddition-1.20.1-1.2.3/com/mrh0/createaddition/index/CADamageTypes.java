/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.foundation.damageTypes.DamageTypeBuilder
 *  net.minecraft.core.Holder
 *  net.minecraft.core.Registry
 *  net.minecraft.core.registries.Registries
 *  net.minecraft.data.worldgen.BootstapContext
 *  net.minecraft.resources.ResourceKey
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.damagesource.DamageScaling
 *  net.minecraft.world.damagesource.DamageSource
 *  net.minecraft.world.damagesource.DamageType
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.LevelReader
 */
package com.mrh0.createaddition.index;

import com.simibubi.create.foundation.damageTypes.DamageTypeBuilder;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.damagesource.DamageScaling;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;

public class CADamageTypes {
    public static final ResourceKey<DamageType> BARBED_WIRE_KEY = CADamageTypes.key("barbed_wire");
    public static final ResourceKey<DamageType> TESLA_COIL_KEY = CADamageTypes.key("tesla_coil");

    private static ResourceKey<DamageType> key(String name) {
        return ResourceKey.m_135785_((ResourceKey)Registries.f_268580_, (ResourceLocation)new ResourceLocation("createaddition", name));
    }

    public static void bootstrap(BootstapContext<DamageType> ctx) {
        new DamageTypeBuilder(BARBED_WIRE_KEY).exhaustion(0.0f).scaling(DamageScaling.ALWAYS).build();
        new DamageTypeBuilder(TESLA_COIL_KEY).exhaustion(0.0f).scaling(DamageScaling.ALWAYS).build();
    }

    private static DamageSource source(ResourceKey<DamageType> key, LevelReader level) {
        Registry registry = level.m_9598_().m_175515_(Registries.f_268580_);
        return new DamageSource((Holder)registry.m_246971_(key));
    }

    private static DamageSource source(ResourceKey<DamageType> key, LevelReader level, Entity entity) {
        Registry registry = level.m_9598_().m_175515_(Registries.f_268580_);
        return new DamageSource((Holder)registry.m_246971_(key), entity);
    }

    private static DamageSource source(ResourceKey<DamageType> key, LevelReader level, Entity causingEntity, Entity directEntity) {
        Registry registry = level.m_9598_().m_175515_(Registries.f_268580_);
        return new DamageSource((Holder)registry.m_246971_(key), causingEntity, directEntity);
    }

    public static DamageSource barbedWire(Level level) {
        return CADamageTypes.source(BARBED_WIRE_KEY, (LevelReader)level);
    }

    public static DamageSource teslaCoil(Level level) {
        return CADamageTypes.source(TESLA_COIL_KEY, (LevelReader)level);
    }

    public static void register() {
    }
}

