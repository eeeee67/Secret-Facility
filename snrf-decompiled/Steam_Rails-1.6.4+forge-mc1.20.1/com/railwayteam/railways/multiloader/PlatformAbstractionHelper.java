/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dev.architectury.injectables.annotations.ExpectPlatform
 *  dev.architectury.injectables.annotations.ExpectPlatform$Transformed
 *  net.minecraft.world.item.Item
 */
package com.railwayteam.railways.multiloader;

import com.railwayteam.railways.multiloader.forge.PlatformAbstractionHelperImpl;
import dev.architectury.injectables.annotations.ExpectPlatform;
import net.minecraft.world.item.Item;

public class PlatformAbstractionHelper {
    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static int getBurnTime(Item item) {
        return PlatformAbstractionHelperImpl.getBurnTime(item);
    }
}

