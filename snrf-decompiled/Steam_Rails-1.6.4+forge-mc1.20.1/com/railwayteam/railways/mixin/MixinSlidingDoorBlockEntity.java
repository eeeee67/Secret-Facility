/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.decoration.slidingDoor.SlidingDoorBlockEntity
 *  com.simibubi.create.foundation.blockEntity.SmartBlockEntity
 *  com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour
 *  com.simibubi.create.foundation.blockEntity.behaviour.ValueBoxTransform
 *  com.simibubi.create.foundation.blockEntity.behaviour.scrollValue.ScrollOptionBehaviour
 *  com.simibubi.create.foundation.utility.Components
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.network.chat.Component
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Unique
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package com.railwayteam.railways.mixin;

import com.railwayteam.railways.content.extended_sliding_doors.SlidingDoorMode;
import com.simibubi.create.content.decoration.slidingDoor.SlidingDoorBlockEntity;
import com.simibubi.create.foundation.blockEntity.SmartBlockEntity;
import com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour;
import com.simibubi.create.foundation.blockEntity.behaviour.ValueBoxTransform;
import com.simibubi.create.foundation.blockEntity.behaviour.scrollValue.ScrollOptionBehaviour;
import com.simibubi.create.foundation.utility.Components;
import java.util.List;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={SlidingDoorBlockEntity.class}, remap=false)
public class MixinSlidingDoorBlockEntity
implements SlidingDoorMode.IHasDoorMode {
    @Unique
    private ScrollOptionBehaviour<SlidingDoorMode> railways$doorModeScroll;

    @Inject(method={"addBehaviours"}, at={@At(value="RETURN")})
    private void addScrollBehaviour(List<BlockEntityBehaviour> behaviours, CallbackInfo ci) {
        SlidingDoorBlockEntity this_ = (SlidingDoorBlockEntity)this;
        this.railways$doorModeScroll = new ScrollOptionBehaviour<SlidingDoorMode>(SlidingDoorMode.class, (Component)Components.translatable((String)"create.sliding_door.mode"), (SmartBlockEntity)this_, (ValueBoxTransform)new SlidingDoorMode.SlidingDoorValueBoxTransform()){

            public void read(CompoundTag nbt, boolean clientPacket) {
                super.read(nbt, clientPacket);
                this.setValue(this.value);
            }
        };
        this.railways$doorModeScroll.requiresWrench();
        behaviours.add((BlockEntityBehaviour)this.railways$doorModeScroll);
    }

    @Override
    public SlidingDoorMode railways$getSlidingDoorMode() {
        return this.railways$doorModeScroll == null ? SlidingDoorMode.NORMAL : (SlidingDoorMode)this.railways$doorModeScroll.get();
    }
}

