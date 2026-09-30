/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  com.simibubi.create.content.trains.track.TrackMaterial
 *  com.simibubi.create.content.trains.track.TrackShape
 *  com.simibubi.create.foundation.utility.Pair
 *  net.minecraft.MethodsReturnNonnullByDefault
 *  net.minecraft.client.renderer.RenderType
 *  net.minecraft.client.renderer.block.model.BakedQuad
 *  net.minecraft.client.renderer.block.model.ItemOverrides
 *  net.minecraft.client.renderer.texture.TextureAtlasSprite
 *  net.minecraft.client.resources.model.BakedModel
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.util.RandomSource
 *  net.minecraft.world.level.BlockAndTintGetter
 *  net.minecraft.world.level.block.entity.BlockEntity
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraftforge.client.model.data.ModelData
 *  net.minecraftforge.client.model.data.ModelProperty
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.railwayteam.railways.content.custom_tracks.generic_crossing.forge;

import com.google.common.collect.ImmutableList;
import com.railwayteam.railways.mixin_interfaces.IGenericCrossingTrackBE;
import com.simibubi.create.content.trains.track.TrackMaterial;
import com.simibubi.create.content.trains.track.TrackShape;
import com.simibubi.create.foundation.utility.Pair;
import java.util.Collections;
import java.util.List;
import net.minecraft.MethodsReturnNonnullByDefault;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.ItemOverrides;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.client.model.data.ModelData;
import net.minecraftforge.client.model.data.ModelProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@MethodsReturnNonnullByDefault
public class GenericCrossingModel
implements BakedModel {
    private final BakedModel wrapped;
    private static final ModelProperty<@Nullable Pair<TrackMaterial, TrackShape>> FIRST_PIECE = new ModelProperty();
    private static final ModelProperty<@Nullable Pair<TrackMaterial, TrackShape>> SECOND_PIECE = new ModelProperty();

    public GenericCrossingModel(BakedModel wrapped) {
        this.wrapped = wrapped;
    }

    @NotNull
    public ModelData getModelData(@NotNull BlockAndTintGetter level, @NotNull BlockPos pos, @NotNull BlockState state, @NotNull ModelData modelData) {
        BlockEntity blockEntity = level.m_7702_(pos);
        if (blockEntity instanceof IGenericCrossingTrackBE) {
            IGenericCrossingTrackBE genericCrossing = (IGenericCrossingTrackBE)blockEntity;
            return modelData.derive().with(FIRST_PIECE, genericCrossing.railways$getFirstCrossingPiece()).with(SECOND_PIECE, genericCrossing.railways$getSecondCrossingPiece()).build();
        }
        return modelData;
    }

    @NotNull
    public List<BakedQuad> getQuads(@Nullable BlockState state, @Nullable Direction side, @NotNull RandomSource rand, @NotNull ModelData data, @Nullable RenderType renderType) {
        Pair second;
        Pair first = (Pair)data.get(FIRST_PIECE);
        if (first != null && (second = (Pair)data.get(SECOND_PIECE)) != null) {
            return ImmutableList.builder().addAll(IGenericCrossingTrackBE.getQuads((Pair<TrackMaterial, TrackShape>)first, side, rand)).addAll(IGenericCrossingTrackBE.getQuads((Pair<TrackMaterial, TrackShape>)second, side, rand)).build();
        }
        return Collections.emptyList();
    }

    public List<BakedQuad> m_213637_(@Nullable BlockState state, @Nullable Direction direction, @NotNull RandomSource random) {
        return Collections.emptyList();
    }

    public boolean m_7541_() {
        return false;
    }

    public boolean m_7539_() {
        return false;
    }

    public boolean m_7547_() {
        return true;
    }

    public boolean m_7521_() {
        return false;
    }

    public TextureAtlasSprite m_6160_() {
        return this.wrapped.m_6160_();
    }

    public TextureAtlasSprite getParticleIcon(@NotNull ModelData data) {
        return this.wrapped.getParticleIcon(data);
    }

    public ItemOverrides m_7343_() {
        return ItemOverrides.f_111734_;
    }
}

