/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.sugar.Local
 *  com.simibubi.create.Create
 *  com.simibubi.create.content.trains.entity.Carriage
 *  com.simibubi.create.content.trains.entity.Navigation
 *  com.simibubi.create.content.trains.entity.Train
 *  com.simibubi.create.content.trains.entity.TravellingPoint$IEdgePointListener
 *  com.simibubi.create.content.trains.graph.DimensionPalette
 *  com.simibubi.create.content.trains.graph.TrackGraph
 *  com.simibubi.create.content.trains.graph.TrackNode
 *  com.simibubi.create.content.trains.signal.SignalBoundary
 *  com.simibubi.create.content.trains.signal.SignalEdgeGroup
 *  com.simibubi.create.content.trains.signal.TrackEdgePoint
 *  com.simibubi.create.content.trains.station.GlobalStation
 *  com.simibubi.create.foundation.advancement.AllAdvancements
 *  com.simibubi.create.foundation.fluid.CombinedTankWrapper
 *  com.simibubi.create.foundation.utility.Couple
 *  com.simibubi.create.foundation.utility.NBTHelper
 *  com.simibubi.create.foundation.utility.Pair
 *  com.simibubi.create.infrastructure.config.AllConfigs
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.nbt.ListTag
 *  net.minecraft.nbt.Tag
 *  net.minecraft.util.Mth
 *  net.minecraft.world.Containers
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.phys.Vec3
 *  org.apache.commons.lang3.mutable.MutableObject
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.Unique
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.At$Shift
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 *  org.spongepowered.asm.mixin.injection.callback.LocalCapture
 */
package com.railwayteam.railways.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import com.railwayteam.railways.config.CRConfigs;
import com.railwayteam.railways.content.buffer.TrackBuffer;
import com.railwayteam.railways.content.coupling.TrainUtils;
import com.railwayteam.railways.content.coupling.coupler.TrackCoupler;
import com.railwayteam.railways.content.fuel.LiquidFuelTrainHandler;
import com.railwayteam.railways.mixin.AccessorNavigation;
import com.railwayteam.railways.mixin_interfaces.IBufferBlockedTrain;
import com.railwayteam.railways.mixin_interfaces.ICrashAdvancement;
import com.railwayteam.railways.mixin_interfaces.IFuelInventory;
import com.railwayteam.railways.mixin_interfaces.IHandcarTrain;
import com.railwayteam.railways.mixin_interfaces.IIndexedSchedule;
import com.railwayteam.railways.mixin_interfaces.IOccupiedCouplers;
import com.railwayteam.railways.mixin_interfaces.IStrictSignalTrain;
import com.railwayteam.railways.mixin_interfaces.IWaypointableNavigation;
import com.railwayteam.railways.registry.CRBlocks;
import com.railwayteam.railways.registry.CREdgePointTypes;
import com.simibubi.create.Create;
import com.simibubi.create.content.trains.entity.Carriage;
import com.simibubi.create.content.trains.entity.Navigation;
import com.simibubi.create.content.trains.entity.Train;
import com.simibubi.create.content.trains.entity.TravellingPoint;
import com.simibubi.create.content.trains.graph.DimensionPalette;
import com.simibubi.create.content.trains.graph.TrackGraph;
import com.simibubi.create.content.trains.graph.TrackNode;
import com.simibubi.create.content.trains.signal.SignalBoundary;
import com.simibubi.create.content.trains.signal.SignalEdgeGroup;
import com.simibubi.create.content.trains.signal.TrackEdgePoint;
import com.simibubi.create.content.trains.station.GlobalStation;
import com.simibubi.create.foundation.advancement.AllAdvancements;
import com.simibubi.create.foundation.fluid.CombinedTankWrapper;
import com.simibubi.create.foundation.utility.Couple;
import com.simibubi.create.foundation.utility.NBTHelper;
import com.simibubi.create.foundation.utility.Pair;
import com.simibubi.create.infrastructure.config.AllConfigs;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.util.Mth;
import net.minecraft.world.Containers;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.apache.commons.lang3.mutable.MutableObject;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

@Mixin(value={Train.class}, remap=false)
public abstract class MixinTrain
implements IOccupiedCouplers,
IIndexedSchedule,
IHandcarTrain,
IStrictSignalTrain,
IBufferBlockedTrain,
ICrashAdvancement {
    @Shadow
    public TrackGraph graph;
    @Shadow
    public Navigation navigation;
    @Shadow
    public List<Carriage> carriages;
    @Shadow
    public boolean invalid;
    @Shadow
    public double speed;
    @Shadow
    public int fuelTicks;
    @Shadow
    public Player backwardsDriver;
    @Unique
    public Set<UUID> railways$occupiedCouplers;
    @Unique
    protected int railways$index = 0;
    @Unique
    protected boolean railways$isHandcar = false;
    @Unique
    protected boolean railways$isStrictSignalTrain = false;
    @Unique
    protected int railways$controlBlockedTicks = -1;
    @Unique
    protected int railways$controlBlockedSign = 0;

    @Shadow
    public abstract void arriveAt(GlobalStation var1);

    @Override
    public boolean railways$isControlBlocked() {
        return this.railways$controlBlockedTicks > 0;
    }

    @Override
    public void railways$setControlBlocked(boolean controlBlocked, boolean forceBackwards) {
        this.railways$controlBlockedTicks = controlBlocked ? 3 : -1;
        this.railways$controlBlockedSign = forceBackwards ? -1 : Mth.m_14205_((double)this.speed);
    }

    @Override
    public int railways$getBlockedSign() {
        return this.railways$controlBlockedSign;
    }

    @Override
    public void railways$setStrictSignals(boolean strictSignals) {
        this.railways$isStrictSignalTrain = strictSignals;
    }

    @Override
    public boolean railways$isHandcar() {
        return this.railways$isHandcar;
    }

    @Override
    public void railways$setHandcar(boolean handcar) {
        this.railways$isHandcar = handcar;
    }

    @Override
    public int railways$getIndex() {
        return this.railways$index;
    }

    @Override
    public void railways$setIndex(int index) {
        this.railways$index = index;
    }

    @Override
    public Set<UUID> railways$getOccupiedCouplers() {
        return this.railways$occupiedCouplers;
    }

    @Inject(method={"<init>"}, at={@At(value="RETURN")})
    private void initCouplers(UUID id, UUID owner, TrackGraph graph, List<Carriage> carriages, List<Integer> carriageSpacing, boolean doubleEnded, CallbackInfo ci) {
        this.railways$occupiedCouplers = new HashSet<UUID>();
    }

    @Inject(method={"earlyTick"}, at={@At(value="HEAD")})
    private void killEmptyTrains(Level level, CallbackInfo ci) {
        if (this.carriages.isEmpty()) {
            this.invalid = true;
        }
        if (this.railways$controlBlockedTicks > 0) {
            --this.railways$controlBlockedTicks;
        }
    }

    @Inject(method={"earlyTick"}, at={@At(value="INVOKE", target="Lcom/simibubi/create/content/trains/entity/Train;addToSignalGroups(Ljava/util/Collection;)V", ordinal=2)})
    private void tickOccupiedCouplers(Level level, CallbackInfo ci) {
        for (UUID uuid : this.railways$occupiedCouplers) {
            TrackCoupler coupler = (TrackCoupler)this.graph.getPoint(CREdgePointTypes.COUPLER, uuid);
            if (coupler == null) continue;
            coupler.keepAlive((Train)this);
        }
    }

    @Inject(method={"frontSignalListener"}, at={@At(value="RETURN")}, cancellable=true)
    private void frontCouplerListener(CallbackInfoReturnable<TravellingPoint.IEdgePointListener> cir) {
        TravellingPoint.IEdgePointListener originalListener = (TravellingPoint.IEdgePointListener)cir.getReturnValue();
        cir.setReturnValue((distance, couple) -> {
            SignalBoundary signal;
            UUID groupId;
            SignalEdgeGroup signalEdgeGroup;
            Object patt6945$temp;
            Object patt6354$temp;
            Object patt5926$temp = couple.getFirst();
            if (patt5926$temp instanceof TrackCoupler) {
                TrackCoupler trackCoupler = (TrackCoupler)((Object)((Object)patt5926$temp));
                this.railways$occupiedCouplers.add(trackCoupler.getId());
                return false;
            }
            if (couple.getFirst() instanceof TrackBuffer) {
                this.speed = 0.0;
                return true;
            }
            if (((IWaypointableNavigation)this.navigation).railways$isWaypointMode() && (patt6354$temp = couple.getFirst()) instanceof GlobalStation) {
                GlobalStation station = (GlobalStation)patt6354$temp;
                if (!station.canApproachFrom((TrackNode)((Couple)couple.getSecond()).getSecond()) || this.navigation.destination != station) {
                    return false;
                }
                this.navigation.distanceToDestination = 0.0;
                ((AccessorNavigation)this.navigation).getCurrentPath().clear();
                this.arriveAt(this.navigation.destination);
                this.navigation.destination = null;
                return true;
            }
            if (this.railways$isStrictSignalTrain && (patt6945$temp = couple.getFirst()) instanceof SignalBoundary && (signalEdgeGroup = (SignalEdgeGroup)Create.RAILWAYS.signalEdgeGroups.get(groupId = (signal = (SignalBoundary)patt6945$temp).getGroup((TrackNode)((Couple)couple.getSecond()).getSecond()))) != null && signalEdgeGroup.isOccupiedUnless((Train)this)) {
                return true;
            }
            return originalListener.test(distance, couple);
        });
    }

    @Inject(method={"lambda$backSignalListener$12", "lambda$backSignalListener$10"}, at={@At(value="HEAD")}, cancellable=true)
    private void backCouplerListener(Double distance, Pair<TrackEdgePoint, Couple<TrackNode>> couple, CallbackInfoReturnable<Boolean> cir) {
        Object object = couple.getFirst();
        if (object instanceof TrackCoupler) {
            TrackCoupler coupler = (TrackCoupler)((Object)object);
            this.railways$occupiedCouplers.remove(coupler.getId());
            cir.setReturnValue((Object)false);
        }
    }

    @Inject(method={"collectInitiallyOccupiedSignalBlocks"}, at={@At(value="INVOKE", target="Ljava/util/Set;clear()V", ordinal=0)})
    private void clearOccupiedCouplers(CallbackInfo ci) {
        this.railways$occupiedCouplers.clear();
    }

    @Inject(method={"lambda$collectInitiallyOccupiedSignalBlocks$20", "lambda$collectInitiallyOccupiedSignalBlocks$18"}, at={@At(value="HEAD")}, cancellable=true)
    private void reAddOccupiedCouplers(MutableObject<UUID> prevGroup, Double distance, Pair<TrackEdgePoint, Couple<TrackNode>> couple, CallbackInfoReturnable<Boolean> cir) {
        Object object = couple.getFirst();
        if (object instanceof TrackCoupler) {
            TrackCoupler coupler = (TrackCoupler)((Object)object);
            this.railways$occupiedCouplers.add(coupler.getId());
            cir.setReturnValue((Object)false);
        }
    }

    @Inject(method={"write"}, at={@At(value="RETURN")})
    private void writeOccupiedCouplers(DimensionPalette dimensions, CallbackInfoReturnable<CompoundTag> cir) {
        CompoundTag tag = (CompoundTag)cir.getReturnValue();
        tag.m_128365_("OccupiedCouplers", (Tag)NBTHelper.writeCompoundList(this.railways$occupiedCouplers, uid -> {
            CompoundTag compoundTag = new CompoundTag();
            compoundTag.m_128362_("Id", uid);
            return compoundTag;
        }));
        tag.m_128405_("ScheduleHolderIndex", this.railways$index);
        tag.m_128379_("IsHandcar", this.railways$isHandcar);
    }

    @Inject(method={"read"}, at={@At(value="RETURN")}, locals=LocalCapture.CAPTURE_FAILHARD)
    private static void readOccupiedCouplers(CompoundTag tag, Map<UUID, TrackGraph> trackNetworks, DimensionPalette dimensions, CallbackInfoReturnable<Train> cir, UUID id, UUID owner, UUID graphId, TrackGraph graph, List<Carriage> carriages, List<Double> carriageSpacing, boolean doubleEnded, Train train) {
        NBTHelper.iterateCompoundList((ListTag)tag.m_128437_("OccupiedCouplers", 10), c -> ((IOccupiedCouplers)train).railways$getOccupiedCouplers().add(c.m_128342_("Id")));
        ((IIndexedSchedule)train).railways$setIndex(tag.m_128451_("ScheduleHolderIndex"));
        ((IHandcarTrain)train).railways$setHandcar(tag.m_128471_("IsHandcar"));
    }

    @Inject(method={"collideWithOtherTrains"}, at={@At(value="INVOKE", target="Lcom/simibubi/create/content/trains/entity/Train;crash()V", ordinal=0)}, cancellable=true)
    private void railways$handcarCollision(Level level, Carriage carriage, CallbackInfo ci, @Local(name={"train"}) Train train, @Local Pair<Train, Vec3> collision) {
        Vec3 v = (Vec3)collision.getSecond();
        if (this.railways$isHandcar()) {
            if (!this.invalid) {
                TrainUtils.discardTrain((Train)this);
                Containers.m_18992_((Level)level, (double)v.f_82479_, (double)v.f_82480_, (double)v.f_82481_, (ItemStack)CRBlocks.HANDCAR.asStack());
            }
            this.railways$awardCrashAdvancements();
            ci.cancel();
        }
        if (((IHandcarTrain)train).railways$isHandcar()) {
            if (!train.invalid) {
                TrainUtils.discardTrain(train);
                Containers.m_18992_((Level)level, (double)v.f_82479_, (double)v.f_82480_, (double)v.f_82481_, (ItemStack)CRBlocks.HANDCAR.asStack());
            }
            ((ICrashAdvancement)train).railways$awardCrashAdvancements();
            ci.cancel();
        }
    }

    @Inject(method={"burnFuel"}, at={@At(value="INVOKE", target="Ljava/util/List;size()I", shift=At.Shift.AFTER)})
    private void railways$fluidFuelsSystem(CallbackInfo ci) {
        boolean iterateFromBack = this.speed < 0.0;
        int carriageCount = this.carriages.size();
        for (int index = 0; index < carriageCount; ++index) {
            int i = iterateFromBack ? carriageCount - 1 - index : index;
            Carriage carriage = this.carriages.get(i);
            CombinedTankWrapper fuelFluids = ((IFuelInventory)carriage.storage).railways$getFuelFluids();
            if (fuelFluids == null) continue;
            this.fuelTicks += LiquidFuelTrainHandler.handleFuelDraining(fuelFluids);
        }
    }

    @Inject(method={"maxSpeed"}, at={@At(value="RETURN")}, cancellable=true)
    public void maxSpeed(CallbackInfoReturnable<Float> cir) {
        if (this.railways$isHandcar) {
            cir.setReturnValue((Object)Float.valueOf(((Float)cir.getReturnValue()).floatValue() * 0.5f));
        } else if (((Boolean)CRConfigs.server().realism.realisticTrains.get()).booleanValue() && this.fuelTicks <= 0) {
            cir.setReturnValue((Object)Float.valueOf(AllConfigs.server().trains.trainTopSpeed.getF() / 400.0f));
        }
    }

    @Inject(method={"maxTurnSpeed"}, at={@At(value="RETURN")}, cancellable=true)
    public void maxTurnSpeed(CallbackInfoReturnable<Float> cir) {
        if (this.railways$isHandcar) {
            cir.setReturnValue((Object)Float.valueOf(((Float)cir.getReturnValue()).floatValue() * 0.75f));
        } else if (((Boolean)CRConfigs.server().realism.realisticTrains.get()).booleanValue() && this.fuelTicks <= 0) {
            cir.setReturnValue((Object)Float.valueOf(AllConfigs.server().trains.trainTurningTopSpeed.getF() / 400.0f));
        }
    }

    @Inject(method={"acceleration"}, at={@At(value="HEAD")}, cancellable=true)
    public void acceleration(CallbackInfoReturnable<Float> cir) {
        if (!this.railways$isHandcar && ((Boolean)CRConfigs.server().realism.realisticTrains.get()).booleanValue() && this.fuelTicks <= 0) {
            cir.setReturnValue((Object)Float.valueOf(AllConfigs.server().trains.trainAcceleration.getF() / 8000.0f));
        }
    }

    @Override
    public void railways$awardCrashAdvancements() {
        for (Carriage carriage : this.carriages) {
            carriage.forEachPresentEntity(e -> e.m_146897_().forEach(entity -> {
                if (!(entity instanceof Player)) {
                    return;
                }
                Player p = (Player)entity;
                Optional controllingPlayer = e.getControllingPlayer();
                if (controllingPlayer.isPresent() && ((UUID)controllingPlayer.get()).equals(p.m_20148_())) {
                    return;
                }
                AllAdvancements.TRAIN_CRASH.awardTo(p);
            }));
        }
        if (this.backwardsDriver != null) {
            AllAdvancements.TRAIN_CRASH_BACKWARDS.awardTo(this.backwardsDriver);
        }
    }
}

