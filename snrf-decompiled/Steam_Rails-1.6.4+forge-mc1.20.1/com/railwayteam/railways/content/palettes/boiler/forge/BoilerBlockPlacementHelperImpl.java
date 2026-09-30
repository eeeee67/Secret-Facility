/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.ai.attributes.Attribute
 *  net.minecraftforge.common.ForgeMod
 */
package com.railwayteam.railways.content.palettes.boiler.forge;

import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraftforge.common.ForgeMod;

public class BoilerBlockPlacementHelperImpl {
    public static Attribute getAttribute() {
        return (Attribute)ForgeMod.BLOCK_REACH.get();
    }
}

