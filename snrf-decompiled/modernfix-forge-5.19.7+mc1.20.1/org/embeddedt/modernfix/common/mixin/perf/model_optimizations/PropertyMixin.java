/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.level.block.state.properties.Property
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Mutable
 *  org.spongepowered.asm.mixin.Overwrite
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Redirect
 */
package org.embeddedt.modernfix.common.mixin.perf.model_optimizations;

import net.minecraft.world.level.block.state.properties.Property;
import org.embeddedt.modernfix.dedup.IdentifierCaches;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(value={Property.class})
public class PropertyMixin {
    @Shadow
    @Mutable
    @Final
    private String f_61687_;
    @Shadow
    private Integer f_61688_;
    @Shadow
    @Final
    private Class f_61686_;

    @Redirect(method={"<init>"}, at=@At(value="FIELD", target="Lnet/minecraft/world/level/block/state/properties/Property;name:Ljava/lang/String;"))
    private void internName(Property instance, String name) {
        this.f_61687_ = IdentifierCaches.PROPERTY.deduplicate(name);
    }

    @Overwrite(remap=false)
    public boolean equals(Object p_equals_1_) {
        if (this == p_equals_1_) {
            return true;
        }
        if (!(p_equals_1_ instanceof Property)) {
            return false;
        }
        Property property = (Property)p_equals_1_;
        return this.f_61686_ == property.m_61709_() && this.f_61687_ == property.m_61708_();
    }
}

