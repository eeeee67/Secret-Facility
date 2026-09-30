/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.equipment.toolbox.ToolboxMenu
 *  com.simibubi.create.content.equipment.toolbox.ToolboxScreen
 *  com.simibubi.create.foundation.gui.menu.AbstractSimiContainerScreen
 *  net.minecraft.network.chat.Component
 *  net.minecraft.world.entity.player.Inventory
 *  net.minecraft.world.inventory.AbstractContainerMenu
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package com.railwayteam.railways.mixin.client;

import com.railwayteam.railways.content.conductor.toolbox.MountedToolbox;
import com.railwayteam.railways.content.conductor.toolbox.MountedToolboxDisposeAllPacket;
import com.railwayteam.railways.registry.CRPackets;
import com.simibubi.create.content.equipment.toolbox.ToolboxMenu;
import com.simibubi.create.content.equipment.toolbox.ToolboxScreen;
import com.simibubi.create.foundation.gui.menu.AbstractSimiContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={ToolboxScreen.class}, remap=false)
public abstract class MixinToolboxScreen
extends AbstractSimiContainerScreen<ToolboxMenu> {
    public MixinToolboxScreen(ToolboxMenu container, Inventory inv, Component title) {
        super((AbstractContainerMenu)container, inv, title);
    }

    @Inject(method={"lambda$init$1"}, at={@At(value="HEAD")}, cancellable=true)
    private void railways$disposeConductorToolbox(CallbackInfo ci) {
        Object object = ((ToolboxMenu)this.f_97732_).contentHolder;
        if (object instanceof MountedToolbox) {
            MountedToolbox mounted = (MountedToolbox)((Object)object);
            CRPackets.PACKETS.send(new MountedToolboxDisposeAllPacket(mounted.getParent()));
            ci.cancel();
        }
    }
}

