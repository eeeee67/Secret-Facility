/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  net.minecraft.client.particle.ParticleDescription
 *  net.minecraft.util.GsonHelper
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package com.lowdragmc.shimmer.core.mixins;

import com.google.gson.JsonObject;
import com.lowdragmc.shimmer.core.IParticleDescription;
import net.minecraft.client.particle.ParticleDescription;
import net.minecraft.util.GsonHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={ParticleDescription.class})
public class ParticleDescriptionMixin
implements IParticleDescription {
    private String effect;

    @Inject(method={"fromJson"}, at={@At(value="RETURN")})
    private static void injectLoad(JsonObject $$0, CallbackInfoReturnable<ParticleDescription> cir) {
        ParticleDescription description = (ParticleDescription)cir.getReturnValue();
        JsonObject shimmer = GsonHelper.m_13841_((JsonObject)$$0, (String)"shimmer", null);
        if (shimmer != null && description instanceof IParticleDescription) {
            IParticleDescription iParticleDescription = (IParticleDescription)description;
            iParticleDescription.setPostEffect(GsonHelper.m_13851_((JsonObject)shimmer, (String)"effect", null));
        }
    }

    @Override
    public String getEffect() {
        return this.effect;
    }

    @Override
    public void setPostEffect(String effect) {
        this.effect = effect;
    }
}

