/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.AllTags$AllBlockTags
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.entity.monster.Creeper
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.EntityBasedExplosionDamageCalculator
 *  net.minecraft.world.level.Explosion
 *  net.minecraft.world.level.ExplosionDamageCalculator
 *  net.minecraft.world.level.block.state.BlockState
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package com.railwayteam.railways.mixin;

import com.railwayteam.railways.config.CRConfigs;
import com.railwayteam.railways.util.MixinVariables;
import com.simibubi.create.AllTags;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.EntityBasedExplosionDamageCalculator;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.ExplosionDamageCalculator;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={ExplosionDamageCalculator.class, EntityBasedExplosionDamageCalculator.class})
public class MixinExplosionDamageCalculator {
    @Inject(method={"shouldBlockExplode"}, at={@At(value="HEAD")}, cancellable=true)
    private void creepersDontBreakTracks(Explosion explosion, BlockGetter reader, BlockPos pos, BlockState state, float power, CallbackInfoReturnable<Boolean> cir) {
        if ((explosion.m_253049_() instanceof Creeper || MixinVariables.largeGhastFireballExplosion) && AllTags.AllBlockTags.TRACKS.matches(state) && !((Boolean)CRConfigs.server().explosiveTrackDamage.get()).booleanValue()) {
            cir.setReturnValue((Object)false);
        }
    }
}

