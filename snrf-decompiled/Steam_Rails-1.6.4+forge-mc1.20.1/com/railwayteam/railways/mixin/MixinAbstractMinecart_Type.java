/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.vehicle.AbstractMinecart$Type
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Mutable
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.gen.Invoker
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package com.railwayteam.railways.mixin;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.world.entity.vehicle.AbstractMinecart;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.gen.Invoker;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={AbstractMinecart.Type.class}, priority=1674)
public class MixinAbstractMinecart_Type {
    @Final
    @Mutable
    @Shadow(aliases={"field_7673", "f_vsosozul"})
    private static AbstractMinecart.Type[] $VALUES;

    @Invoker(value="<init>")
    private static AbstractMinecart.Type railways$createType(String name, int ordinal) {
        throw new AssertionError();
    }

    @Inject(method={"<clinit>"}, at={@At(value="TAIL")})
    private static void railways$addTypes(CallbackInfo ci) {
        ArrayList<AbstractMinecart.Type> types = new ArrayList<AbstractMinecart.Type>(List.of($VALUES));
        types.add(MixinAbstractMinecart_Type.railways$createType("RAILWAY_JUKEBOX", $VALUES.length));
        types.add(MixinAbstractMinecart_Type.railways$createType("RAILWAY_WORKBENCH", $VALUES.length + 1));
        $VALUES = (AbstractMinecart.Type[])types.toArray(AbstractMinecart.Type[]::new);
    }
}

