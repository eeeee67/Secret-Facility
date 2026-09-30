/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.foundation.data.SpecialBlockStateGen
 *  dev.architectury.injectables.annotations.ExpectPlatform
 *  dev.architectury.injectables.annotations.ExpectPlatform$Transformed
 *  net.minecraft.world.item.DyeColor
 *  net.minecraft.world.level.block.state.BlockState
 *  org.jetbrains.annotations.Nullable
 */
package com.railwayteam.railways.content.palettes.boiler;

import com.railwayteam.railways.content.palettes.boiler.forge.BoilerGeneratorImpl;
import com.railwayteam.railways.registry.CRPalettes;
import com.simibubi.create.foundation.data.SpecialBlockStateGen;
import dev.architectury.injectables.annotations.ExpectPlatform;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public abstract class BoilerGenerator
extends SpecialBlockStateGen {
    @Nullable
    protected final DyeColor color;
    @Nullable
    protected final CRPalettes.Wrapping wrapping;

    protected BoilerGenerator(@Nullable DyeColor color, @Nullable CRPalettes.Wrapping wrapping) {
        this.color = color;
        this.wrapping = wrapping;
    }

    /*
     * WARNING - void declaration
     */
    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static BoilerGenerator create(@Nullable DyeColor color, @Nullable CRPalettes.Wrapping wrapping) {
        void var1_1;
        return BoilerGeneratorImpl.create(color, (CRPalettes.Wrapping)var1_1);
    }

    protected int getXRotation(BlockState state) {
        return 0;
    }

    protected int getYRotation(BlockState state) {
        return 0;
    }
}

