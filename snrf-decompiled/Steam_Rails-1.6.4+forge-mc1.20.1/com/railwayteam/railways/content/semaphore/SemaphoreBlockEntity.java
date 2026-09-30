/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.trains.signal.SignalBlock
 *  com.simibubi.create.content.trains.signal.SignalBlock$SignalType
 *  com.simibubi.create.content.trains.signal.SignalBlockEntity
 *  com.simibubi.create.content.trains.signal.SignalBlockEntity$SignalState
 *  com.simibubi.create.foundation.blockEntity.SmartBlockEntity
 *  com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour
 *  com.simibubi.create.foundation.blockEntity.behaviour.CenteredSideValueBoxTransform
 *  com.simibubi.create.foundation.blockEntity.behaviour.scrollValue.INamedIconOptions
 *  com.simibubi.create.foundation.gui.AllIcons
 *  com.simibubi.create.foundation.utility.Lang
 *  com.simibubi.create.foundation.utility.VecHelper
 *  com.simibubi.create.foundation.utility.animation.LerpedFloat
 *  com.simibubi.create.foundation.utility.animation.LerpedFloat$Chaser
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.world.level.block.entity.BlockEntity
 *  net.minecraft.world.level.block.entity.BlockEntityType
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.block.state.properties.Property
 *  net.minecraft.world.phys.Vec3
 *  org.jetbrains.annotations.Nullable
 */
package com.railwayteam.railways.content.semaphore;

import com.railwayteam.railways.config.CRConfigs;
import com.railwayteam.railways.content.distant_signals.IOverridableSignal;
import com.railwayteam.railways.content.semaphore.SemaphoreBlock;
import com.railwayteam.railways.multiloader.PlayerSelection;
import com.railwayteam.railways.multiloader.S2CPacket;
import com.railwayteam.railways.registry.CRIcons;
import com.railwayteam.railways.registry.CRPackets;
import com.railwayteam.railways.registry.CRTags;
import com.railwayteam.railways.util.packet.OverridableSignalPacket;
import com.simibubi.create.content.trains.signal.SignalBlock;
import com.simibubi.create.content.trains.signal.SignalBlockEntity;
import com.simibubi.create.foundation.blockEntity.SmartBlockEntity;
import com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour;
import com.simibubi.create.foundation.blockEntity.behaviour.CenteredSideValueBoxTransform;
import com.simibubi.create.foundation.blockEntity.behaviour.scrollValue.INamedIconOptions;
import com.simibubi.create.foundation.gui.AllIcons;
import com.simibubi.create.foundation.utility.Lang;
import com.simibubi.create.foundation.utility.VecHelper;
import com.simibubi.create.foundation.utility.animation.LerpedFloat;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Optional;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

public class SemaphoreBlockEntity
extends SmartBlockEntity
implements IOverridableSignal {
    private WeakReference<SignalBlockEntity> cachedSignalTE = new WeakReference<Object>(null);
    public SignalBlockEntity.SignalState signalState;
    public final LerpedFloat armPosition = LerpedFloat.linear().startWithValue(0.0);
    public boolean isValid = false;
    public boolean isDistantSignal = false;
    protected boolean cachedWasUpsideDown = false;
    private int overrideLastingTicks = -1;

    public SemaphoreBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
        this.setLazyTickRate(10);
    }

    public boolean wasCachedSearchingUpsideDown() {
        return this.cachedWasUpsideDown;
    }

    protected void read(CompoundTag tag, boolean clientPacket) {
        super.read(tag, clientPacket);
        this.cachedWasUpsideDown = tag.m_128471_("CachedWasUpsideDown");
    }

    protected void write(CompoundTag tag, boolean clientPacket) {
        super.write(tag, clientPacket);
        tag.m_128379_("CachedWasUpsideDown", this.cachedWasUpsideDown);
    }

    public void addBehaviours(List<BlockEntityBehaviour> behaviours) {
    }

    public void tick() {
        boolean target;
        super.tick();
        if (!this.f_58857_.f_46443_) {
            return;
        }
        if (this.overrideLastingTicks > 0) {
            boolean target2;
            --this.overrideLastingTicks;
            SignalBlockEntity signalBE = (SignalBlockEntity)this.cachedSignalTE.get();
            if (signalBE != null && !signalBE.m_58901_()) {
                this.signalState = signalBE.getState();
            }
            this.isValid = this.signalState != SignalBlockEntity.SignalState.INVALID;
            boolean isActive = false;
            if (this.isValid) {
                isActive = this.signalState == SignalBlockEntity.SignalState.YELLOW && !this.isDistantSignal || this.signalState == SignalBlockEntity.SignalState.GREEN;
            }
            float currentTarget = this.armPosition.getChaseTarget();
            boolean bl = target2 = isActive;
            if ((float)target2 != currentTarget) {
                this.armPosition.setValue((double)currentTarget);
                this.armPosition.chase((double)target2, (double)0.05f, LerpedFloat.Chaser.LINEAR);
            }
            this.armPosition.tickChaser();
            return;
        }
        if (this.overrideLastingTicks == 0) {
            --this.overrideLastingTicks;
            this.cachedSignalTE.clear();
            this.signalState = null;
            this.updateSignalConnection();
        }
        SignalBlockEntity signalBlockEntity = (SignalBlockEntity)this.cachedSignalTE.get();
        boolean isActive = false;
        if (signalBlockEntity != null && !signalBlockEntity.m_58901_() && this.isValid) {
            this.signalState = signalBlockEntity.getState();
            if (this.signalState == SignalBlockEntity.SignalState.INVALID) {
                this.isValid = false;
            } else {
                isActive = this.signalState == SignalBlockEntity.SignalState.YELLOW && !this.isDistantSignal || this.signalState == SignalBlockEntity.SignalState.GREEN;
            }
        }
        float currentTarget = this.armPosition.getChaseTarget();
        boolean bl = target = isActive;
        if ((float)target != currentTarget) {
            this.armPosition.setValue((double)currentTarget);
            this.armPosition.chase((double)target, (double)0.05f, LerpedFloat.Chaser.LINEAR);
        }
        this.armPosition.tickChaser();
    }

    public void lazyTick() {
        super.lazyTick();
        if (this.overrideLastingTicks > 0) {
            return;
        }
        this.signalState = null;
        this.updateSignalConnection();
    }

    boolean updateSignalConnection() {
        if (this.updateSignalConnection(this.cachedWasUpsideDown)) {
            return true;
        }
        if (this.updateSignalConnection(!this.cachedWasUpsideDown)) {
            this.cachedWasUpsideDown = !this.cachedWasUpsideDown;
            return true;
        }
        return false;
    }

    boolean updateSignalConnection(boolean upsideDown) {
        this.isValid = false;
        this.isDistantSignal = false;
        BlockPos currentPos = upsideDown ? this.f_58858_.m_7494_() : this.f_58858_.m_7495_();
        int semaphoresBelow = 0;
        boolean constantOrder = (Boolean)this.m_58900_().m_61143_((Property)SemaphoreBlock.UPSIDE_DOWN) == false || (Boolean)CRConfigs.server().semaphores.flipYellowOrder.get() == false;
        block0: for (int i = 0; i < 16; ++i) {
            BlockState blockState = this.f_58857_.m_8055_(currentPos);
            BlockEntity blockEntity = this.f_58857_.m_7702_(currentPos);
            if (blockEntity instanceof SignalBlockEntity) {
                SignalBlockEntity signal = (SignalBlockEntity)blockEntity;
                this.signalState = signal.getState();
                this.cachedSignalTE = new WeakReference<SignalBlockEntity>(signal);
                this.isValid = true;
                SignalBlock.SignalType stateType = (SignalBlock.SignalType)blockState.m_61143_((Property)SignalBlock.TYPE);
                if (semaphoresBelow == 0 == (upsideDown && constantOrder)) break;
                currentPos = upsideDown ? (constantOrder ? currentPos : this.f_58858_).m_7495_() : this.f_58858_.m_7494_();
                for (int j = i + 1; j < 16; ++j) {
                    SemaphoreBlockEntity semaphore;
                    blockState = this.f_58857_.m_8055_(currentPos);
                    blockEntity = this.f_58857_.m_7702_(currentPos);
                    if (blockEntity instanceof SemaphoreBlockEntity && (semaphore = (SemaphoreBlockEntity)blockEntity).wasCachedSearchingUpsideDown() == this.wasCachedSearchingUpsideDown()) {
                        this.isDistantSignal = true;
                        break block0;
                    }
                    if (!CRTags.AllBlockTags.SEMAPHORE_POLES.matches(blockState)) break block0;
                    currentPos = upsideDown ? currentPos.m_7495_() : currentPos.m_7494_();
                }
                break;
            }
            if (!(blockEntity instanceof SemaphoreBlockEntity) ? !CRTags.AllBlockTags.SEMAPHORE_POLES.matches(blockState) : ++semaphoresBelow > 1) break;
            currentPos = upsideDown ? currentPos.m_7494_() : currentPos.m_7495_();
        }
        return this.isValid;
    }

    @Override
    public void railways$refresh(@Nullable SignalBlockEntity signalBE, SignalBlockEntity.SignalState state, int ticks, boolean distantSignal) {
        if (this.f_58857_ == null) {
            return;
        }
        this.cachedSignalTE = new WeakReference<SignalBlockEntity>(signalBE);
        this.signalState = state;
        this.overrideLastingTicks = ticks;
        this.isDistantSignal = distantSignal;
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

    public static enum SearchMode implements INamedIconOptions
    {
        SEARCH_DOWN(CRIcons.I_SEARCH_DOWN),
        SEARCH_UP(CRIcons.I_SEARCH_UP);

        private final String translationKey;
        private final AllIcons icon;

        private SearchMode(AllIcons icon) {
            this.icon = icon;
            this.translationKey = "railways.semaphore.search_mode." + Lang.asId((String)this.name());
        }

        public AllIcons getIcon() {
            return this.icon;
        }

        public String getTranslationKey() {
            return this.translationKey;
        }

        public boolean isUpsideDown() {
            return this == SEARCH_UP;
        }

        public static SearchMode fromUpsideDown(boolean upsideDown) {
            return upsideDown ? SEARCH_UP : SEARCH_DOWN;
        }
    }

    private static class SemaphoreValueBoxTransform
    extends CenteredSideValueBoxTransform {
        public SemaphoreValueBoxTransform() {
            super((state, d) -> {
                if (d.m_122434_().m_122478_()) {
                    return false;
                }
                boolean flipped = (Boolean)state.m_61143_((Property)SemaphoreBlock.FLIPPED);
                Direction facing = (Direction)state.m_61143_((Property)SemaphoreBlock.f_54117_);
                return d == facing || facing.m_122428_() == (flipped ? d.m_122424_() : d);
            });
        }

        protected Vec3 getSouthLocation() {
            return VecHelper.voxelSpace((double)8.0, (double)8.0, (double)11.0);
        }
    }
}

