/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.trains.track.TrackMaterial
 *  net.minecraft.resources.ResourceLocation
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.Redirect
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package com.railwayteam.railways.mixin;

import com.railwayteam.railways.Railways;
import com.railwayteam.railways.registry.CRTrackMaterials;
import com.simibubi.create.content.trains.track.TrackMaterial;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={TrackMaterial.class}, remap=false)
public class MixinTrackMaterial {
    @Inject(method={"deserialize"}, at={@At(value="HEAD")}, cancellable=true)
    private static void railways$updateCherryCompatTracks(String serializedName, CallbackInfoReturnable<TrackMaterial> cir) {
        switch (serializedName) {
            case "biomesoplenty:cherry": 
            case "byg:cherry": 
            case "blue_skies:cherry": {
                cir.setReturnValue((Object)CRTrackMaterials.CHERRY);
                break;
            }
            case "biomesoplenty:cherry_wide": 
            case "byg:cherry_wide": 
            case "blue_skies:cherry_wide": {
                cir.setReturnValue((Object)CRTrackMaterials.getWide(CRTrackMaterials.CHERRY));
                break;
            }
            case "biomesoplenty:cherry_narrow": 
            case "byg:cherry_narrow": 
            case "blue_skies:cherry_narrow": {
                cir.setReturnValue((Object)CRTrackMaterials.getNarrow(CRTrackMaterials.CHERRY));
            }
        }
    }

    @Redirect(method={"deserialize"}, at=@At(value="INVOKE", target="Lnet/minecraft/resources/ResourceLocation;tryParse(Ljava/lang/String;)Lnet/minecraft/resources/ResourceLocation;", remap=true))
    private static ResourceLocation railways$deserializeLegacyTracks(String location) {
        ResourceLocation alternate;
        ResourceLocation parsed = ResourceLocation.m_135820_((String)location);
        if (parsed.m_135827_().equals("minecraft") && TrackMaterial.ALL.containsKey(alternate = Railways.asResource(parsed.m_135815_()))) {
            return alternate;
        }
        return parsed;
    }
}

