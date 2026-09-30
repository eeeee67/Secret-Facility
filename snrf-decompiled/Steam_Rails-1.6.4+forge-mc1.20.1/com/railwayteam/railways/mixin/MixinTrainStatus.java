/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.injector.wrapoperation.Operation
 *  com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation
 *  com.simibubi.create.content.trains.entity.Carriage
 *  com.simibubi.create.content.trains.entity.CarriageBogey
 *  com.simibubi.create.content.trains.entity.Train
 *  com.simibubi.create.content.trains.entity.TrainStatus
 *  com.simibubi.create.foundation.utility.Components
 *  net.minecraft.network.chat.HoverEvent
 *  net.minecraft.network.chat.HoverEvent$Action
 *  net.minecraft.network.chat.MutableComponent
 *  net.minecraft.network.chat.Style
 *  net.minecraft.resources.ResourceKey
 *  net.minecraft.world.phys.Vec3
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 */
package com.railwayteam.railways.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.simibubi.create.content.trains.entity.Carriage;
import com.simibubi.create.content.trains.entity.CarriageBogey;
import com.simibubi.create.content.trains.entity.Train;
import com.simibubi.create.content.trains.entity.TrainStatus;
import com.simibubi.create.foundation.utility.Components;
import java.util.List;
import net.minecraft.network.chat.HoverEvent;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value={TrainStatus.class})
public class MixinTrainStatus {
    @Shadow
    Train train;

    @WrapOperation(method={"displayInformation"}, at={@At(value="INVOKE", target="Ljava/util/List;add(Ljava/lang/Object;)Z")}, remap=false)
    private boolean addPositionInfo(List<?> instance, Object e, Operation<Boolean> original) {
        if (e instanceof MutableComponent) {
            MutableComponent mutable = (MutableComponent)e;
            CarriageBogey bogey = ((Carriage)this.train.carriages.get(0)).leadingBogey();
            Vec3 pos = bogey.getAnchorPosition();
            if (pos != null) {
                pos = pos.m_82490_(10.0);
                pos = new Vec3((double)Math.round(pos.m_7096_()), (double)Math.round(pos.m_7098_()), (double)Math.round(pos.m_7094_())).m_82490_(0.1);
            }
            ResourceKey dimension = bogey.getDimension();
            Style style = mutable.m_7383_().m_131144_(new HoverEvent(HoverEvent.Action.f_130831_, (Object)Components.literal((String)((pos == null ? "???" : pos) + " [" + (Comparable)((Object)(dimension == null ? "???" : dimension.m_135782_())) + "]"))));
            mutable.m_6270_(style);
        }
        return (Boolean)original.call(new Object[]{instance, e});
    }
}

