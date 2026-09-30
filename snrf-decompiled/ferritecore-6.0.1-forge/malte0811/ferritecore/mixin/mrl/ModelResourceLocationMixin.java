/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.resources.model.ModelResourceLocation
 *  net.minecraft.resources.ResourceLocation
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Mutable
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package malte0811.ferritecore.mixin.mrl;

import malte0811.ferritecore.impl.Deduplicator;
import malte0811.ferritecore.mixin.mrl.ResourceLocationAccess;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={ModelResourceLocation.class})
public class ModelResourceLocationMixin {
    @Shadow
    @Final
    @Mutable
    private String f_119435_;

    @Inject(method={"<init>(Lnet/minecraft/resources/ResourceLocation;Ljava/lang/String;)V"}, at={@At(value="TAIL")})
    private void constructTail(ResourceLocation location, String variantIn, CallbackInfo ci) {
        ((ResourceLocationAccess)((Object)this)).setPath(location.m_135815_());
        ((ResourceLocationAccess)((Object)this)).setNamespace(location.m_135827_());
        this.f_119435_ = Deduplicator.deduplicateVariant(this.f_119435_);
    }
}

