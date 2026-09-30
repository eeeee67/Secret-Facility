/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.foundation.model.BakedModelHelper
 *  net.minecraft.MethodsReturnNonnullByDefault
 *  net.minecraft.client.renderer.RenderType
 *  net.minecraft.client.renderer.block.model.BakedQuad
 *  net.minecraft.client.renderer.block.model.ItemOverrides
 *  net.minecraft.client.renderer.block.model.ItemTransforms
 *  net.minecraft.client.renderer.texture.TextureAtlasSprite
 *  net.minecraft.client.resources.model.BakedModel
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.core.HolderGetter
 *  net.minecraft.core.registries.BuiltInRegistries
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.nbt.NbtUtils
 *  net.minecraft.util.RandomSource
 *  net.minecraft.world.item.DyeColor
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.BlockAndTintGetter
 *  net.minecraft.world.level.block.entity.BlockEntity
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraftforge.client.model.data.ModelData
 *  net.minecraftforge.client.model.data.ModelProperty
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.railwayteam.railways.content.buffer.forge;

import com.railwayteam.railways.content.buffer.BufferModelUtils;
import com.railwayteam.railways.content.buffer.IDyedBuffer;
import com.railwayteam.railways.content.buffer.IMaterialAdaptingBuffer;
import com.simibubi.create.foundation.model.BakedModelHelper;
import java.util.Collections;
import java.util.List;
import java.util.function.UnaryOperator;
import net.minecraft.MethodsReturnNonnullByDefault;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.ItemOverrides;
import net.minecraft.client.renderer.block.model.ItemTransforms;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.client.model.data.ModelData;
import net.minecraftforge.client.model.data.ModelProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@MethodsReturnNonnullByDefault
public class BufferModel
implements BakedModel {
    private final BakedModel wrapped;
    private static final ModelProperty<@Nullable BlockState> MATERIAL = new ModelProperty();
    private static final ModelProperty<@Nullable DyeColor> COLOR = new ModelProperty();

    public BufferModel(BakedModel wrapped) {
        this.wrapped = wrapped;
    }

    @NotNull
    public ModelData getModelData(@NotNull BlockAndTintGetter level, @NotNull BlockPos pos, @NotNull BlockState state, @NotNull ModelData modelData) {
        Object be;
        BlockState material = null;
        DyeColor color = null;
        BlockEntity blockEntity = level.m_7702_(pos);
        if (blockEntity instanceof IDyedBuffer) {
            be = (IDyedBuffer)blockEntity;
            color = be.getColor();
        }
        if ((blockEntity = level.m_7702_(pos)) instanceof IMaterialAdaptingBuffer) {
            be = (IMaterialAdaptingBuffer)blockEntity;
            material = be.getMaterial();
        }
        return modelData.derive().with(MATERIAL, material).with(COLOR, (Object)color).build();
    }

    @NotNull
    public List<BakedQuad> getQuads(@Nullable BlockState state, @Nullable Direction side, @NotNull RandomSource rand, @NotNull ModelData data, @Nullable RenderType renderType) {
        BlockState material = (BlockState)data.get(MATERIAL);
        DyeColor color = (DyeColor)data.get(COLOR);
        if (material != null || color != null) {
            return BakedModelHelper.swapSprites((List)this.wrapped.m_213637_(state, side, rand), BufferModelUtils.combineSwappers(BufferModelUtils.getSwapper(material), BufferModelUtils.getSwapper(color)));
        }
        return this.wrapped.m_213637_(state, side, rand);
    }

    public List<BakedQuad> m_213637_(@Nullable BlockState state, @Nullable Direction direction, @NotNull RandomSource random) {
        return Collections.emptyList();
    }

    public List<BakedModel> getRenderPasses(@NotNull ItemStack stack, boolean fabulous) {
        CompoundTag tag;
        UnaryOperator<TextureAtlasSprite> materialSwapper = null;
        UnaryOperator<TextureAtlasSprite> colorSwapper = null;
        if (stack.m_41782_() && (tag = stack.m_41783_()).m_128425_("BlockEntityTag", 10)) {
            CompoundTag blockEntityTag = tag.m_128469_("BlockEntityTag");
            if (blockEntityTag.m_128425_("Material", 10)) {
                materialSwapper = BufferModelUtils.getSwapper(NbtUtils.m_247651_((HolderGetter)BuiltInRegistries.f_256975_.m_255303_(), (CompoundTag)blockEntityTag.m_128469_("Material")));
            }
            if (blockEntityTag.m_128425_("Color", 3)) {
                colorSwapper = BufferModelUtils.getSwapper(DyeColor.m_41053_((int)blockEntityTag.m_128451_("Color")));
            }
        }
        final UnaryOperator<TextureAtlasSprite> finalMaterialSwapper = materialSwapper;
        final UnaryOperator<TextureAtlasSprite> finalColorSwapper = colorSwapper;
        return List.of(new BufferModel(this.wrapped){

            @Override
            public List<BakedQuad> m_213637_(@Nullable BlockState state, @Nullable Direction direction, @NotNull RandomSource random) {
                if (finalMaterialSwapper != null || finalColorSwapper != null) {
                    return BakedModelHelper.swapSprites((List)BufferModel.this.wrapped.m_213637_(state, direction, random), BufferModelUtils.combineSwappers(finalMaterialSwapper, finalColorSwapper));
                }
                return BufferModel.this.wrapped.m_213637_(state, direction, random);
            }
        });
    }

    public boolean m_7541_() {
        return this.wrapped.m_7541_();
    }

    public boolean m_7539_() {
        return this.wrapped.m_7539_();
    }

    public boolean m_7547_() {
        return this.wrapped.m_7547_();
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
        return this.wrapped.m_7343_();
    }

    public ItemTransforms m_7442_() {
        return this.wrapped.m_7442_();
    }
}

