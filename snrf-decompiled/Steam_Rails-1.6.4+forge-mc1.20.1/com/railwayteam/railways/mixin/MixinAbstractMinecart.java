/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.vehicle.AbstractMinecart
 *  net.minecraft.world.entity.vehicle.AbstractMinecart$Type
 *  net.minecraft.world.level.Level
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package com.railwayteam.railways.mixin;

import com.railwayteam.railways.content.minecarts.MinecartJukebox;
import com.railwayteam.railways.content.minecarts.MinecartWorkbench;
import net.minecraft.world.entity.vehicle.AbstractMinecart;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={AbstractMinecart.class})
public class MixinAbstractMinecart {
    @Inject(method={"createMinecart"}, at={@At(value="HEAD")}, cancellable=true)
    private static void railways$createCustomMinecarts(Level level, double x, double y, double z, AbstractMinecart.Type type, CallbackInfoReturnable<AbstractMinecart> cir) {
        if (type == MinecartJukebox.TYPE) {
            cir.setReturnValue((Object)new MinecartJukebox(level, x, y, z));
        }
        if (type == MinecartWorkbench.TYPE) {
            cir.setReturnValue((Object)new MinecartWorkbench(level, x, y, z));
        }
    }
}

