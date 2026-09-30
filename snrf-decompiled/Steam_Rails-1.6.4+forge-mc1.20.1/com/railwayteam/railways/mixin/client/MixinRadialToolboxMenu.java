/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.equipment.toolbox.RadialToolboxMenu
 *  com.simibubi.create.content.equipment.toolbox.RadialToolboxMenu$State
 *  com.simibubi.create.content.equipment.toolbox.ToolboxBlockEntity
 *  com.simibubi.create.foundation.gui.AbstractSimiScreen
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package com.railwayteam.railways.mixin.client;

import com.railwayteam.railways.content.conductor.toolbox.MountedToolbox;
import com.railwayteam.railways.content.conductor.toolbox.MountedToolboxDisposeAllPacket;
import com.railwayteam.railways.content.conductor.toolbox.MountedToolboxEquipPacket;
import com.railwayteam.railways.registry.CRPackets;
import com.simibubi.create.content.equipment.toolbox.RadialToolboxMenu;
import com.simibubi.create.content.equipment.toolbox.ToolboxBlockEntity;
import com.simibubi.create.foundation.gui.AbstractSimiScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={RadialToolboxMenu.class}, remap=false)
public abstract class MixinRadialToolboxMenu
extends AbstractSimiScreen {
    @Shadow
    private ToolboxBlockEntity selectedBox;
    @Shadow
    private boolean scrollMode;
    @Shadow
    private int scrollSlot;
    @Shadow
    private int hoveredSlot;
    @Shadow
    private RadialToolboxMenu.State state;

    @Inject(method={"lambda$removed$0"}, at={@At(value="HEAD")}, cancellable=true)
    private static void railways$sendConductorToolboxDisposeAllPacketsToAll(ToolboxBlockEntity te, CallbackInfo ci) {
        if (te instanceof MountedToolbox) {
            MountedToolbox mounted = (MountedToolbox)te;
            CRPackets.PACKETS.send(new MountedToolboxDisposeAllPacket(mounted.getParent()));
            ci.cancel();
        }
    }

    @Inject(method={"removed"}, remap=true, at={@At(value="INVOKE", target="Lcom/simibubi/create/content/equipment/toolbox/ToolboxDisposeAllPacket;<init>(Lnet/minecraft/core/BlockPos;)V", remap=true)}, cancellable=true)
    private void railways$sendConductorToolboxDisposeAllPacket(CallbackInfo ci) {
        ToolboxBlockEntity toolboxBlockEntity = this.selectedBox;
        if (toolboxBlockEntity instanceof MountedToolbox) {
            MountedToolbox mounted = (MountedToolbox)toolboxBlockEntity;
            CRPackets.PACKETS.send(new MountedToolboxDisposeAllPacket(mounted.getParent()));
            ci.cancel();
        }
    }

    @Inject(method={"removed"}, remap=true, at={@At(value="INVOKE", target="Lcom/simibubi/create/content/equipment/toolbox/ToolboxEquipPacket;<init>(Lnet/minecraft/core/BlockPos;II)V", ordinal=1, remap=true), @At(value="INVOKE", target="Lcom/simibubi/create/content/equipment/toolbox/ToolboxEquipPacket;<init>(Lnet/minecraft/core/BlockPos;II)V", ordinal=2, remap=true)}, cancellable=true)
    private void railways$sendConductorToolboxEquipPacketOnRemove(CallbackInfo ci) {
        ToolboxBlockEntity toolboxBlockEntity = this.selectedBox;
        if (!(toolboxBlockEntity instanceof MountedToolbox)) {
            return;
        }
        MountedToolbox mounted = (MountedToolbox)toolboxBlockEntity;
        int selected = this.scrollMode ? this.scrollSlot : this.hoveredSlot;
        int hotbarSlot = this.f_96541_.f_91074_.m_150109_().f_35977_;
        CRPackets.PACKETS.send(new MountedToolboxEquipPacket(mounted.getParent(), selected, hotbarSlot));
        ci.cancel();
    }

    @Inject(method={"mouseClicked"}, remap=true, at={@At(value="INVOKE", target="Lcom/simibubi/create/content/equipment/toolbox/ToolboxEquipPacket;<init>(Lnet/minecraft/core/BlockPos;II)V", remap=true)}, cancellable=true)
    private void railways$sendConductorToolboxEquipPacketOnClick(CallbackInfoReturnable<Boolean> cir) {
        ToolboxBlockEntity toolboxBlockEntity = this.selectedBox;
        if (!(toolboxBlockEntity instanceof MountedToolbox)) {
            return;
        }
        MountedToolbox mounted = (MountedToolbox)toolboxBlockEntity;
        int selected = this.scrollMode ? this.scrollSlot : this.hoveredSlot;
        int hotbarSlot = this.f_96541_.f_91074_.m_150109_().f_35977_;
        CRPackets.PACKETS.send(new MountedToolboxEquipPacket(mounted.getParent(), selected, hotbarSlot));
        this.state = RadialToolboxMenu.State.SELECT_BOX;
        cir.setReturnValue((Object)true);
    }
}

