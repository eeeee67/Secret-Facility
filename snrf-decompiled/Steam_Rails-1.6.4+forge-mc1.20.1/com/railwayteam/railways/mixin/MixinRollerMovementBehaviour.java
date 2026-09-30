/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.AllTags$AllBlockTags
 *  com.simibubi.create.content.contraptions.actors.roller.PaveTask
 *  com.simibubi.create.content.contraptions.actors.roller.RollerMovementBehaviour
 *  com.simibubi.create.content.contraptions.behaviour.MovementContext
 *  com.simibubi.create.content.trains.track.ITrackBlock
 *  javax.annotation.Nullable
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.block.state.BlockState
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package com.railwayteam.railways.mixin;

import com.railwayteam.railways.content.roller_extensions.TrackReplacePaver;
import com.simibubi.create.AllTags;
import com.simibubi.create.content.contraptions.actors.roller.PaveTask;
import com.simibubi.create.content.contraptions.actors.roller.RollerMovementBehaviour;
import com.simibubi.create.content.contraptions.behaviour.MovementContext;
import com.simibubi.create.content.trains.track.ITrackBlock;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={RollerMovementBehaviour.class}, remap=false)
public abstract class MixinRollerMovementBehaviour {
    @Shadow
    protected abstract BlockState getStateToPaveWithAsSlab(MovementContext var1);

    @Shadow
    protected abstract BlockState getStateToPaveWith(MovementContext var1);

    @Shadow
    @Nullable
    protected abstract PaveTask createHeightProfileForTracks(MovementContext var1);

    @Deprecated
    @Inject(method={"canBreak"}, at={@At(value="RETURN")}, cancellable=true)
    private void noBreakingTracks(Level world, BlockPos breakingPos, BlockState state, CallbackInfoReturnable<Boolean> cir) {
        if (AllTags.AllBlockTags.TRACKS.matches(state)) {
            cir.setReturnValue((Object)false);
        }
    }

    @Inject(method={"triggerPaver"}, at={@At(value="HEAD")}, cancellable=true)
    private void skipTracksAndPaveTracks(MovementContext context, BlockPos pos, CallbackInfo ci) {
        BlockState stateToPaveWith = this.getStateToPaveWith(context);
        BlockState stateToPaveWithAsSlab = this.getStateToPaveWithAsSlab(context);
        int mode = context.blockEntityData.m_128451_("ScrollValue");
        if (mode == 3) {
            ci.cancel();
            TrackReplacePaver.pave(context, pos, stateToPaveWith, this.createHeightProfileForTracks(context));
        } else if (stateToPaveWith.m_60734_() instanceof ITrackBlock) {
            ci.cancel();
        }
    }
}

