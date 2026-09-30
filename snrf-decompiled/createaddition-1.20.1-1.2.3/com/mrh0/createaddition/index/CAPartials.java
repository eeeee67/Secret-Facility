/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.jozufozu.flywheel.core.PartialModel
 *  net.minecraft.resources.ResourceLocation
 */
package com.mrh0.createaddition.index;

import com.jozufozu.flywheel.core.PartialModel;
import net.minecraft.resources.ResourceLocation;

public class CAPartials {
    public static final PartialModel LIQUID_HAT = CAPartials.entity("liquid_hat");
    public static final PartialModel SMALL_LIGHT = CAPartials.block("connector/small_light");
    public static final PartialModel ACCUMULATOR_GUAGE = CAPartials.block("modular_accumulator/guage");
    public static final PartialModel ACCUMULATOR_DIAL = CAPartials.block("modular_accumulator/dial");
    public static final PartialModel PORTABLE_ENERGY_INTERFACE_MIDDLE = CAPartials.block("portable_energy_interface/block_middle");
    public static final PartialModel PORTABLE_ENERGY_INTERFACE_MIDDLE_POWERED = CAPartials.block("portable_energy_interface/block_middle_powered");
    public static final PartialModel PORTABLE_ENERGY_INTERFACE_TOP = CAPartials.block("portable_energy_interface/block_top");

    private static PartialModel block(String path) {
        return new PartialModel(new ResourceLocation("createaddition", "block/" + path));
    }

    private static PartialModel entity(String path) {
        return new PartialModel(new ResourceLocation("createaddition", "entity/" + path));
    }

    public static void init() {
    }
}

