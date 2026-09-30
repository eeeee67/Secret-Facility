/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.equipment.toolbox.ToolboxHandlerClient
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.gen.Accessor
 */
package com.railwayteam.railways.mixin.client;

import com.simibubi.create.content.equipment.toolbox.ToolboxHandlerClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={ToolboxHandlerClient.class}, remap=false)
public interface AccessorToolboxHandlerClient {
    @Accessor(value="COOLDOWN")
    public static int getCOOLDOWN() {
        throw new AssertionError();
    }

    @Accessor(value="COOLDOWN")
    public static void setCOOLDOWN(int i) {
        throw new AssertionError();
    }
}

