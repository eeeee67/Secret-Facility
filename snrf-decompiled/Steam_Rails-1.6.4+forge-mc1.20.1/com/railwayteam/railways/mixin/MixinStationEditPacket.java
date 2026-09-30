/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.Create
 *  com.simibubi.create.content.trains.graph.TrackGraphLocation
 *  com.simibubi.create.content.trains.signal.TrackEdgePoint
 *  com.simibubi.create.content.trains.station.GlobalStation
 *  com.simibubi.create.content.trains.station.StationBlockEntity
 *  com.simibubi.create.content.trains.station.StationEditPacket
 *  net.minecraft.network.FriendlyByteBuf
 *  net.minecraft.server.level.ServerPlayer
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package com.railwayteam.railways.mixin;

import com.railwayteam.railways.mixin_interfaces.ILimited;
import com.simibubi.create.Create;
import com.simibubi.create.content.trains.graph.TrackGraphLocation;
import com.simibubi.create.content.trains.signal.TrackEdgePoint;
import com.simibubi.create.content.trains.station.GlobalStation;
import com.simibubi.create.content.trains.station.StationBlockEntity;
import com.simibubi.create.content.trains.station.StationEditPacket;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={StationEditPacket.class}, remap=false)
public abstract class MixinStationEditPacket
implements ILimited {
    private Boolean limitEnabled;

    @Override
    public void setLimitEnabled(boolean limitEnabled) {
        this.limitEnabled = limitEnabled;
    }

    @Override
    public boolean isLimitEnabled() {
        return this.limitEnabled;
    }

    @Inject(method={"writeSettings"}, at={@At(value="INVOKE", target="Lnet/minecraft/network/FriendlyByteBuf;writeBoolean(Z)Lio/netty/buffer/ByteBuf;", ordinal=4, remap=true)}, cancellable=true)
    private void writeLimitEnabled(FriendlyByteBuf buffer, CallbackInfo ci) {
        buffer.writeBoolean(this.limitEnabled != null);
        if (this.limitEnabled != null) {
            buffer.writeBoolean(this.limitEnabled.booleanValue());
            ci.cancel();
            return;
        }
    }

    @Inject(method={"readSettings"}, at={@At(value="INVOKE", target="Lnet/minecraft/network/FriendlyByteBuf;readBoolean()Z", ordinal=4, remap=true)}, cancellable=true)
    private void readLimitEnabled(FriendlyByteBuf buffer, CallbackInfo ci) {
        if (buffer.readBoolean()) {
            this.limitEnabled = buffer.readBoolean();
            ci.cancel();
            return;
        }
    }

    @Inject(method={"applySettings(Lnet/minecraft/server/level/ServerPlayer;Lcom/simibubi/create/content/trains/station/StationBlockEntity;)V"}, at={@At(value="INVOKE", target="Lnet/minecraft/world/level/block/state/BlockState;getBlock()Lnet/minecraft/world/level/block/Block;")}, remap=true)
    private void applyLimit(ServerPlayer player, StationBlockEntity te, CallbackInfo ci) {
        if (this.limitEnabled != null) {
            GlobalStation station = te.getStation();
            TrackGraphLocation graphLocation = te.edgePoint.determineGraphLocation();
            if (station != null && graphLocation != null) {
                ((ILimited)station).setLimitEnabled(this.limitEnabled);
                Create.RAILWAYS.sync.pointAdded(graphLocation.graph, (TrackEdgePoint)station);
                Create.RAILWAYS.markTracksDirty();
            }
        }
    }
}

