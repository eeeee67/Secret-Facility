/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Lifecycle
 *  net.minecraft.core.Holder$Reference
 *  net.minecraft.core.Holder$Reference$Type
 *  net.minecraft.core.MappedRegistry
 *  net.minecraft.core.Registry
 *  net.minecraft.resources.ResourceKey
 *  net.minecraft.resources.ResourceLocation
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package org.embeddedt.modernfix.forge.mixin.perf.fast_forge_dummies;

import com.mojang.serialization.Lifecycle;
import java.util.Map;
import net.minecraft.core.Holder;
import net.minecraft.core.MappedRegistry;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(targets={"net/minecraftforge/registries/NamespacedWrapper"})
public abstract class NamespacedHolderHelperMixin<T>
extends MappedRegistry<T> {
    @Shadow(remap=false)
    private Map<ResourceLocation, Holder.Reference<T>> holdersByName;

    public NamespacedHolderHelperMixin(ResourceKey<? extends Registry<T>> arg, Lifecycle lifecycle) {
        super(arg, lifecycle);
    }

    @Inject(method={"freeze"}, at={@At(value="FIELD", opcode=180, target="Lnet/minecraftforge/registries/NamespacedWrapper;holdersByName:Ljava/util/Map;", remap=false)}, cancellable=true)
    private void fastDummyCheck(CallbackInfoReturnable<Registry<T>> cir) {
        for (Holder.Reference<T> reference : this.holdersByName.values()) {
            if (reference.m_203633_()) continue;
            return;
        }
        if (this.f_244282_ != null) {
            for (Holder.Reference reference : this.f_244282_.values()) {
                if (reference.getType() != Holder.Reference.Type.INTRUSIVE || reference.m_203633_()) continue;
                return;
            }
        }
        cir.setReturnValue((Object)this);
    }
}

