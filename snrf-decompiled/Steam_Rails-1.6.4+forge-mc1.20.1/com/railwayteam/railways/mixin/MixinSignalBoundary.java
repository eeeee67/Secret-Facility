/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.trains.graph.DimensionPalette
 *  com.simibubi.create.content.trains.graph.EdgePointType
 *  com.simibubi.create.content.trains.signal.SignalBoundary
 *  com.simibubi.create.foundation.utility.Couple
 *  com.simibubi.create.foundation.utility.Iterate
 *  net.minecraft.core.BlockPos
 *  net.minecraft.network.FriendlyByteBuf
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package com.railwayteam.railways.mixin;

import com.railwayteam.railways.registry.CREdgePointTypes;
import com.simibubi.create.content.trains.graph.DimensionPalette;
import com.simibubi.create.content.trains.graph.EdgePointType;
import com.simibubi.create.content.trains.signal.SignalBoundary;
import com.simibubi.create.foundation.utility.Couple;
import com.simibubi.create.foundation.utility.Iterate;
import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={SignalBoundary.class}, priority=1023)
public class MixinSignalBoundary {
    @Shadow
    public Couple<Map<BlockPos, Boolean>> blockEntities;

    @Inject(method={"canCoexistWith"}, at={@At(value="RETURN")}, cancellable=true, remap=false)
    private void railways$switchOrCouplerCanCoexist(EdgePointType<?> otherType, boolean front, CallbackInfoReturnable<Boolean> cir) {
        if (otherType == CREdgePointTypes.COUPLER || otherType == CREdgePointTypes.SWITCH) {
            cir.setReturnValue((Object)true);
        }
    }

    @Inject(method={"write(Lnet/minecraft/network/FriendlyByteBuf;Lcom/simibubi/create/content/trains/graph/DimensionPalette;)V"}, at={@At(value="RETURN")})
    private void writePositions(FriendlyByteBuf buffer, DimensionPalette dimensions, CallbackInfo ci) {
        for (boolean front : Iterate.trueAndFalse) {
            Map map = (Map)this.blockEntities.get(front);
            buffer.m_130130_(map.size());
            for (Map.Entry entry : map.entrySet()) {
                buffer.m_130064_((BlockPos)entry.getKey());
                buffer.writeBoolean(((Boolean)entry.getValue()).booleanValue());
            }
        }
    }

    @Inject(method={"read(Lnet/minecraft/network/FriendlyByteBuf;Lcom/simibubi/create/content/trains/graph/DimensionPalette;)V"}, at={@At(value="RETURN")})
    private void readPositions(FriendlyByteBuf buffer, DimensionPalette dimensions, CallbackInfo ci) {
        for (boolean front : Iterate.trueAndFalse) {
            Map map = (Map)this.blockEntities.get(front);
            map.clear();
            int size = buffer.m_130242_();
            for (int i = 0; i < size; ++i) {
                map.put(buffer.m_130135_(), buffer.readBoolean());
            }
        }
    }
}

