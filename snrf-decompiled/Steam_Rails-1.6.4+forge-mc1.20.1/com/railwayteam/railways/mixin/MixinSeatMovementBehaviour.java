/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.contraptions.AbstractContraptionEntity
 *  com.simibubi.create.content.contraptions.actors.seat.SeatMovementBehaviour
 *  com.simibubi.create.content.contraptions.behaviour.MovementContext
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.level.block.state.BlockState
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 *  org.spongepowered.asm.mixin.injection.callback.LocalCapture
 */
package com.railwayteam.railways.mixin;

import com.railwayteam.railways.content.conductor.ConductorEntity;
import com.simibubi.create.content.contraptions.AbstractContraptionEntity;
import com.simibubi.create.content.contraptions.actors.seat.SeatMovementBehaviour;
import com.simibubi.create.content.contraptions.behaviour.MovementContext;
import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

@Mixin(value={SeatMovementBehaviour.class}, remap=false)
public class MixinSeatMovementBehaviour {
    @Inject(method={"visitNewPosition"}, at={@At(value="INVOKE", target="Lnet/minecraft/world/entity/Entity;stopRiding()V", remap=true)}, cancellable=true, locals=LocalCapture.CAPTURE_FAILSOFT)
    private void keepConductors(MovementContext context, BlockPos pos, CallbackInfo ci, AbstractContraptionEntity contraptionEntity, int index, Map<?, ?> seatMapping, BlockState blockState, boolean slab, boolean solid, Entity toDismount) {
        if (toDismount instanceof ConductorEntity) {
            ci.cancel();
        }
    }
}

