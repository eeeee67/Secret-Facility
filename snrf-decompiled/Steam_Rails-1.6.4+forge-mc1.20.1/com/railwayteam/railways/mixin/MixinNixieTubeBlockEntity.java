/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.redstone.nixieTube.NixieTubeBlockEntity
 *  com.simibubi.create.content.trains.signal.SignalBlockEntity
 *  com.simibubi.create.content.trains.signal.SignalBlockEntity$SignalState
 *  com.simibubi.create.foundation.blockEntity.SmartBlockEntity
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.level.block.entity.BlockEntity
 *  net.minecraft.world.level.block.entity.BlockEntityType
 *  net.minecraft.world.level.block.state.BlockState
 *  org.jetbrains.annotations.Nullable
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package com.railwayteam.railways.mixin;

import com.railwayteam.railways.content.distant_signals.IOverridableSignal;
import com.railwayteam.railways.multiloader.PlayerSelection;
import com.railwayteam.railways.multiloader.S2CPacket;
import com.railwayteam.railways.registry.CRPackets;
import com.railwayteam.railways.util.packet.OverridableSignalPacket;
import com.simibubi.create.content.redstone.nixieTube.NixieTubeBlockEntity;
import com.simibubi.create.content.trains.signal.SignalBlockEntity;
import com.simibubi.create.foundation.blockEntity.SmartBlockEntity;
import java.lang.ref.WeakReference;
import java.util.Optional;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={NixieTubeBlockEntity.class}, remap=false)
public abstract class MixinNixieTubeBlockEntity
extends SmartBlockEntity
implements IOverridableSignal {
    @Shadow
    private WeakReference<SignalBlockEntity> cachedSignalTE;
    @Shadow
    public SignalBlockEntity.SignalState signalState;
    private int overrideLastingTicks = -1;

    private MixinNixieTubeBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
        throw new UnsupportedOperationException("Cannot instantiate mixin class");
    }

    @Inject(method={"tick"}, at={@At(value="HEAD")}, cancellable=true)
    private void railways$handleOverride(CallbackInfo ci) {
        if (this.overrideLastingTicks > 0) {
            --this.overrideLastingTicks;
            ci.cancel();
            SignalBlockEntity signalBE = (SignalBlockEntity)this.cachedSignalTE.get();
            if (signalBE != null && !signalBE.m_58901_()) {
                this.signalState = signalBE.getState();
            }
        } else if (this.overrideLastingTicks == 0) {
            --this.overrideLastingTicks;
            this.cachedSignalTE.clear();
            this.signalState = null;
        }
    }

    @Override
    public void railways$refresh(@Nullable SignalBlockEntity signalBE, SignalBlockEntity.SignalState state, int ticks, boolean distantSignal) {
        if (this.f_58857_ == null) {
            return;
        }
        this.cachedSignalTE = new WeakReference<SignalBlockEntity>(signalBE);
        this.signalState = state;
        this.overrideLastingTicks = ticks;
        if (!this.f_58857_.f_46443_) {
            CRPackets.PACKETS.sendTo(PlayerSelection.tracking((BlockEntity)this), (S2CPacket)new OverridableSignalPacket(this.m_58899_(), signalBE == null ? null : signalBE.m_58899_(), state, ticks, distantSignal));
        }
    }

    @Override
    public Optional<SignalBlockEntity.SignalState> railways$getOverriddenState() {
        if (this.overrideLastingTicks > 0 && this.signalState != null) {
            return Optional.of(this.signalState);
        }
        return Optional.empty();
    }
}

