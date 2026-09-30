/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.trains.bogey.AbstractBogeyBlock
 *  com.simibubi.create.content.trains.entity.CarriageBogey
 *  com.simibubi.create.foundation.utility.Couple
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.world.phys.Vec3
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.Redirect
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package com.railwayteam.railways.mixin;

import com.railwayteam.railways.content.custom_bogeys.special.invisible.InvisibleBogeyBlock;
import com.railwayteam.railways.content.custom_bogeys.special.monobogey.InvisibleMonoBogeyBlock;
import com.simibubi.create.content.trains.bogey.AbstractBogeyBlock;
import com.simibubi.create.content.trains.entity.CarriageBogey;
import com.simibubi.create.foundation.utility.Couple;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={CarriageBogey.class}, remap=false)
public class MixinCarriageBogey {
    @Shadow
    AbstractBogeyBlock<?> type;
    @Shadow
    public Couple<Vec3> couplingAnchors;

    @Redirect(method={"read"}, at=@At(value="INVOKE", target="Lnet/minecraft/nbt/CompoundTag;getString(Ljava/lang/String;)Ljava/lang/String;", remap=true))
    private static String railways$updateMonoBogey(CompoundTag instance, String key) {
        String value = instance.m_128461_(key);
        if (value.equals("railways:mono_bogey_upside_down")) {
            value = "railways:mono_bogey";
            instance.m_128359_(key, value);
            instance.m_128379_("UpsideDown", true);
        }
        return value;
    }

    @Inject(method={"updateCouplingAnchor"}, at={@At(value="INVOKE", target="Lcom/simibubi/create/foundation/utility/Couple;set(ZLjava/lang/Object;)V")}, cancellable=true)
    private void railways$hideInvisibleCoupler(Vec3 entityPos, float entityXRot, float entityYRot, int bogeySpacing, float partialTicks, boolean leading, CallbackInfo ci) {
        if (this.type instanceof InvisibleBogeyBlock || this.type instanceof InvisibleMonoBogeyBlock) {
            this.couplingAnchors.set(leading, null);
            ci.cancel();
        }
    }
}

