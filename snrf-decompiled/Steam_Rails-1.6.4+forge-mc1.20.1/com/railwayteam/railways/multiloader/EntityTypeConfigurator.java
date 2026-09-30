/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dev.architectury.injectables.annotations.ExpectPlatform
 *  dev.architectury.injectables.annotations.ExpectPlatform$Transformed
 */
package com.railwayteam.railways.multiloader;

import com.railwayteam.railways.multiloader.forge.EntityTypeConfiguratorImpl;
import dev.architectury.injectables.annotations.ExpectPlatform;

public abstract class EntityTypeConfigurator {
    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static EntityTypeConfigurator of(Object builder) {
        return EntityTypeConfiguratorImpl.of(builder);
    }

    public abstract EntityTypeConfigurator size(float var1, float var2);

    public abstract EntityTypeConfigurator fireImmune();
}

