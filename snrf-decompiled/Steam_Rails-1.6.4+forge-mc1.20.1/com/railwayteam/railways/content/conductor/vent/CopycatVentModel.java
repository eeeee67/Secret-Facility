/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.decoration.copycat.CopycatModel
 *  dev.architectury.injectables.annotations.ExpectPlatform
 *  dev.architectury.injectables.annotations.ExpectPlatform$Transformed
 *  net.minecraft.client.resources.model.BakedModel
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.phys.AABB
 */
package com.railwayteam.railways.content.conductor.vent;

import com.railwayteam.railways.content.conductor.vent.forge.CopycatVentModelImpl;
import com.simibubi.create.content.decoration.copycat.CopycatModel;
import dev.architectury.injectables.annotations.ExpectPlatform;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.AABB;

public abstract class CopycatVentModel
extends CopycatModel {
    protected static final AABB CUBE_AABB = new AABB(BlockPos.f_121853_);

    public CopycatVentModel(BakedModel originalModel) {
        super(originalModel);
    }

    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static CopycatVentModel create(BakedModel bakedModel) {
        return CopycatVentModelImpl.create(bakedModel);
    }
}

