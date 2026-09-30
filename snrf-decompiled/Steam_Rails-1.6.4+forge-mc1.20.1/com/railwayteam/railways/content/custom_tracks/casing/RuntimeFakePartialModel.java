/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.jozufozu.flywheel.core.PartialModel
 *  net.minecraft.client.resources.model.BakedModel
 *  net.minecraft.resources.ResourceLocation
 */
package com.railwayteam.railways.content.custom_tracks.casing;

import com.jozufozu.flywheel.core.PartialModel;
import com.railwayteam.railways.mixin.client.AccessorPartialModel;
import java.time.Clock;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.resources.ResourceLocation;

public class RuntimeFakePartialModel
extends PartialModel {
    public RuntimeFakePartialModel(ResourceLocation modelLocation) {
        super(modelLocation);
    }

    private static ResourceLocation runtime_ify(ResourceLocation loc, BakedModel model) {
        return new ResourceLocation(loc.m_135827_(), "runtime/" + Clock.systemUTC().millis() + "/" + model.hashCode() + "/" + loc.m_135815_());
    }

    public static RuntimeFakePartialModel make(ResourceLocation loc, BakedModel bakedModel) {
        boolean tooLate = AccessorPartialModel.getTooLate();
        AccessorPartialModel.setTooLate(false);
        RuntimeFakePartialModel partialModel = new RuntimeFakePartialModel(RuntimeFakePartialModel.runtime_ify(loc, bakedModel));
        partialModel.bakedModel = bakedModel;
        AccessorPartialModel.getALL().remove((Object)partialModel);
        AccessorPartialModel.setTooLate(tooLate);
        return partialModel;
    }
}

