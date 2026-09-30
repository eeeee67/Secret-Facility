/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.jozufozu.flywheel.core.PartialModel
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.gen.Accessor
 */
package com.railwayteam.railways.mixin.client;

import com.jozufozu.flywheel.core.PartialModel;
import java.util.List;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={PartialModel.class})
public interface AccessorPartialModel {
    @Accessor(remap=false)
    public static List<PartialModel> getALL() {
        throw new AssertionError();
    }

    @Accessor(remap=false)
    public static void setTooLate(boolean tooLate) {
        throw new AssertionError();
    }

    @Accessor(remap=false)
    public static boolean getTooLate() {
        throw new AssertionError();
    }
}

