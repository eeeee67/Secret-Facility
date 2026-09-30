/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.resources.ResourceLocation
 */
package software.bernie.geckolib.model;

import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.model.DefaultedGeoModel;

public class DefaultedBlockGeoModel<T extends GeoAnimatable>
extends DefaultedGeoModel<T> {
    public DefaultedBlockGeoModel(ResourceLocation assetSubpath) {
        super(assetSubpath);
    }

    @Override
    protected String subtype() {
        return "block";
    }

    @Override
    public DefaultedBlockGeoModel<T> withAltModel(ResourceLocation altPath) {
        return (DefaultedBlockGeoModel)super.withAltModel(altPath);
    }

    @Override
    public DefaultedBlockGeoModel<T> withAltAnimations(ResourceLocation altPath) {
        return (DefaultedBlockGeoModel)super.withAltAnimations(altPath);
    }

    @Override
    public DefaultedBlockGeoModel<T> withAltTexture(ResourceLocation altPath) {
        return (DefaultedBlockGeoModel)super.withAltTexture(altPath);
    }
}

