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

public class DefaultedItemGeoModel<T extends GeoAnimatable>
extends DefaultedGeoModel<T> {
    public DefaultedItemGeoModel(ResourceLocation assetSubpath) {
        super(assetSubpath);
    }

    @Override
    protected String subtype() {
        return "item";
    }

    @Override
    public DefaultedItemGeoModel<T> withAltModel(ResourceLocation altPath) {
        return (DefaultedItemGeoModel)super.withAltModel(altPath);
    }

    @Override
    public DefaultedItemGeoModel<T> withAltAnimations(ResourceLocation altPath) {
        return (DefaultedItemGeoModel)super.withAltAnimations(altPath);
    }

    @Override
    public DefaultedItemGeoModel<T> withAltTexture(ResourceLocation altPath) {
        return (DefaultedItemGeoModel)super.withAltTexture(altPath);
    }
}

