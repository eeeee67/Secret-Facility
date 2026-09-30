/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.contraptions.actors.psi.PortableFluidInterfaceBlockEntity$InterfaceFluidHandler
 *  com.simibubi.create.content.fluids.FluidNetwork
 *  com.simibubi.create.content.fluids.PipeConnection
 *  com.simibubi.create.foundation.utility.BlockFace
 *  com.simibubi.create.foundation.utility.Pair
 *  net.minecraftforge.common.util.LazyOptional
 *  net.minecraftforge.fluids.capability.IFluidHandler
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package com.railwayteam.railways.forge.mixin;

import com.railwayteam.railways.content.fuel.psi.PortableFuelInterfaceBlockEntity;
import com.simibubi.create.content.contraptions.actors.psi.PortableFluidInterfaceBlockEntity;
import com.simibubi.create.content.fluids.FluidNetwork;
import com.simibubi.create.content.fluids.PipeConnection;
import com.simibubi.create.foundation.utility.BlockFace;
import com.simibubi.create.foundation.utility.Pair;
import java.util.Set;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.fluids.capability.IFluidHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={FluidNetwork.class}, remap=false)
public class FluidNetworkMixin {
    @Shadow
    Set<Pair<BlockFace, PipeConnection>> frontier;
    @Shadow
    LazyOptional<IFluidHandler> source;

    @Inject(method={"keepPortableFluidInterfaceEngaged"}, at={@At(value="HEAD")})
    private void keepPortableFluidInterfaceEngaged(CallbackInfo ci) {
        IFluidHandler handler = (IFluidHandler)this.source.orElse(null);
        if (!(handler instanceof PortableFuelInterfaceBlockEntity.InterfaceFluidHandler) && !(handler instanceof PortableFluidInterfaceBlockEntity.InterfaceFluidHandler)) {
            return;
        }
        if (this.frontier.isEmpty()) {
            return;
        }
        if (handler instanceof PortableFuelInterfaceBlockEntity.InterfaceFluidHandler) {
            PortableFuelInterfaceBlockEntity.InterfaceFluidHandler fluidHandler = (PortableFuelInterfaceBlockEntity.InterfaceFluidHandler)handler;
            fluidHandler.keepAlive();
        }
    }
}

