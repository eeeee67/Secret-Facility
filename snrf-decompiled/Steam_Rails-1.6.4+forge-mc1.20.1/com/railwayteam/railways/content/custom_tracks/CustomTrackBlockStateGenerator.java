/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.trains.track.TrackBlock
 *  com.simibubi.create.content.trains.track.TrackShape
 *  com.simibubi.create.foundation.data.SpecialBlockStateGen
 *  dev.architectury.injectables.annotations.ExpectPlatform
 *  dev.architectury.injectables.annotations.ExpectPlatform$Transformed
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.block.state.properties.Property
 */
package com.railwayteam.railways.content.custom_tracks;

import com.railwayteam.railways.content.custom_tracks.forge.CustomTrackBlockStateGeneratorImpl;
import com.simibubi.create.content.trains.track.TrackBlock;
import com.simibubi.create.content.trains.track.TrackShape;
import com.simibubi.create.foundation.data.SpecialBlockStateGen;
import dev.architectury.injectables.annotations.ExpectPlatform;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;

public abstract class CustomTrackBlockStateGenerator
extends SpecialBlockStateGen {
    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static CustomTrackBlockStateGenerator create() {
        return CustomTrackBlockStateGeneratorImpl.create();
    }

    protected int getXRotation(BlockState state) {
        return 0;
    }

    protected int getYRotation(BlockState state) {
        return ((TrackShape)state.m_61143_((Property)TrackBlock.SHAPE)).getModelRotation();
    }
}

