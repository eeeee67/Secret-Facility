/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.level.biome.Climate$Parameter
 *  net.minecraft.world.level.biome.Climate$ParameterPoint
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Redirect
 */
package org.embeddedt.modernfix.common.mixin.perf.deduplicate_climate_parameters;

import net.minecraft.world.level.biome.Climate;
import org.embeddedt.modernfix.dedup.ClimateCache;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(value={Climate.Parameter.class, Climate.ParameterPoint.class})
public class ParameterMixin {
    @Redirect(method={"*"}, at=@At(value="NEW", target="net/minecraft/world/level/biome/Climate$Parameter"), require=0)
    private static Climate.Parameter internParameterStatic(long min, long max) {
        return (Climate.Parameter)ClimateCache.MFIX_INTERNER.intern((Object)new Climate.Parameter(min, max));
    }
}

