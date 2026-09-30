/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.trains.track.TrackBlock
 *  com.simibubi.create.content.trains.track.TrackMaterial
 *  com.simibubi.create.content.trains.track.TrackShape
 *  com.simibubi.create.foundation.utility.Pair
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.renderer.block.model.BakedQuad
 *  net.minecraft.client.resources.model.BakedModel
 *  net.minecraft.core.Direction
 *  net.minecraft.util.RandomSource
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.block.state.properties.Property
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.railwayteam.railways.mixin_interfaces;

import com.simibubi.create.content.trains.track.TrackBlock;
import com.simibubi.create.content.trains.track.TrackMaterial;
import com.simibubi.create.content.trains.track.TrackShape;
import com.simibubi.create.foundation.utility.Pair;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface IGenericCrossingTrackBE {
    @Nullable
    public Pair<TrackMaterial, TrackShape> railways$getFirstCrossingPiece();

    @Nullable
    public Pair<TrackMaterial, TrackShape> railways$getSecondCrossingPiece();

    @OnlyIn(value=Dist.CLIENT)
    @NotNull
    public static BakedModel getModel(@NotNull Pair<TrackMaterial, TrackShape> data) {
        return IGenericCrossingTrackBE.getModel((TrackMaterial)data.getFirst(), (TrackShape)data.getSecond());
    }

    @OnlyIn(value=Dist.CLIENT)
    @NotNull
    public static BakedModel getModel(@NotNull TrackMaterial material, @NotNull TrackShape shape) {
        TrackBlock track = material.getBlock();
        return Minecraft.m_91087_().m_91304_().m_119430_().m_110893_((BlockState)track.m_49966_().m_61124_((Property)TrackBlock.SHAPE, (Comparable)shape));
    }

    @OnlyIn(value=Dist.CLIENT)
    @NotNull
    public static List<BakedQuad> getQuads(@NotNull Pair<TrackMaterial, TrackShape> data, @Nullable Direction side, @NotNull RandomSource rand) {
        return IGenericCrossingTrackBE.getQuads((TrackMaterial)data.getFirst(), (TrackShape)data.getSecond(), side, rand);
    }

    @OnlyIn(value=Dist.CLIENT)
    @NotNull
    public static List<BakedQuad> getQuads(@NotNull TrackMaterial material, @NotNull TrackShape shape, @Nullable Direction side, @NotNull RandomSource rand) {
        BakedModel model = IGenericCrossingTrackBE.getModel(material, shape);
        return model.m_213637_((BlockState)material.getBlock().m_49966_().m_61124_((Property)TrackBlock.SHAPE, (Comparable)shape), side, rand);
    }
}

