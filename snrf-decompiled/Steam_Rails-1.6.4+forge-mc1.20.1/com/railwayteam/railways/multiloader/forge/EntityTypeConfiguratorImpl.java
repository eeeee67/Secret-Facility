/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.EntityType$Builder
 */
package com.railwayteam.railways.multiloader.forge;

import com.railwayteam.railways.multiloader.EntityTypeConfigurator;
import net.minecraft.world.entity.EntityType;

public class EntityTypeConfiguratorImpl
extends EntityTypeConfigurator {
    private final EntityType.Builder<?> builder;

    protected EntityTypeConfiguratorImpl(EntityType.Builder<?> builder) {
        this.builder = builder;
    }

    public static EntityTypeConfigurator of(Object builder) {
        if (builder instanceof EntityType.Builder) {
            EntityType.Builder fabricBuilder = (EntityType.Builder)builder;
            return new EntityTypeConfiguratorImpl(fabricBuilder);
        }
        throw new IllegalArgumentException("builder must be an EntityType.Builder");
    }

    @Override
    public EntityTypeConfigurator size(float width, float height) {
        this.builder.m_20699_(width, height);
        return this;
    }

    @Override
    public EntityTypeConfigurator fireImmune() {
        this.builder.m_20719_();
        return this;
    }
}

