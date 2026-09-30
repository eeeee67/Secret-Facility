/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  com.simibubi.create.AllBlocks
 *  com.simibubi.create.content.decoration.copycat.CopycatBlock
 *  com.simibubi.create.content.decoration.copycat.CopycatModel
 *  com.simibubi.create.content.decoration.copycat.CopycatSpecialCases
 *  com.simibubi.create.content.decoration.copycat.FilteredBlockAndTintGetter
 *  com.simibubi.create.foundation.model.BakedModelHelper
 *  com.simibubi.create.foundation.model.BakedQuadHelper
 *  com.simibubi.create.foundation.utility.Iterate
 *  net.minecraft.MethodsReturnNonnullByDefault
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.renderer.RenderType
 *  net.minecraft.client.renderer.block.model.BakedQuad
 *  net.minecraft.client.renderer.block.model.ItemOverrides
 *  net.minecraft.client.renderer.block.model.ItemTransforms
 *  net.minecraft.client.renderer.texture.TextureAtlasSprite
 *  net.minecraft.client.resources.model.BakedModel
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.BlockPos$MutableBlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.core.HolderGetter
 *  net.minecraft.core.Vec3i
 *  net.minecraft.core.registries.BuiltInRegistries
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.nbt.NbtUtils
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.util.RandomSource
 *  net.minecraft.world.item.DyeColor
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.BlockAndTintGetter
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.entity.BlockEntity
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.block.state.properties.Property
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.Vec3
 *  net.minecraftforge.client.model.data.ModelData
 *  net.minecraftforge.client.model.data.ModelData$Builder
 *  net.minecraftforge.client.model.data.ModelProperty
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.railwayteam.railways.content.buffer.headstock.forge;

import com.google.common.collect.ImmutableList;
import com.railwayteam.railways.content.buffer.BufferModelUtils;
import com.railwayteam.railways.content.buffer.IDyedBuffer;
import com.railwayteam.railways.content.buffer.headstock.CopycatHeadstockBlock;
import com.railwayteam.railways.content.buffer.headstock.forge.CopycatHeadstockBarsModel;
import com.railwayteam.railways.registry.CRBlocks;
import com.simibubi.create.AllBlocks;
import com.simibubi.create.content.decoration.copycat.CopycatBlock;
import com.simibubi.create.content.decoration.copycat.CopycatModel;
import com.simibubi.create.content.decoration.copycat.CopycatSpecialCases;
import com.simibubi.create.content.decoration.copycat.FilteredBlockAndTintGetter;
import com.simibubi.create.foundation.model.BakedModelHelper;
import com.simibubi.create.foundation.model.BakedQuadHelper;
import com.simibubi.create.foundation.utility.Iterate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Predicate;
import java.util.function.UnaryOperator;
import net.minecraft.MethodsReturnNonnullByDefault;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.ItemOverrides;
import net.minecraft.client.renderer.block.model.ItemTransforms;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.Vec3i;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.client.model.data.ModelData;
import net.minecraftforge.client.model.data.ModelProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@MethodsReturnNonnullByDefault
public class CopycatHeadstockModel
implements BakedModel {
    protected static final AABB CUBE_AABB = new AABB(BlockPos.f_121853_);
    private final BakedModel wrapped;
    private static final ModelProperty<@Nullable BlockState> MATERIAL = CopycatModel.MATERIAL_PROPERTY;
    private static final ModelProperty<@Nullable DyeColor> COLOR = new ModelProperty();
    private static final ModelProperty<OcclusionData> OCCLUSION_PROPERTY = new ModelProperty();
    private static final ModelProperty<ModelData> WRAPPED_DATA_PROPERTY = new ModelProperty();

    public CopycatHeadstockModel(BakedModel wrapped) {
        this.wrapped = wrapped;
    }

    @NotNull
    public ModelData getModelData(@NotNull BlockAndTintGetter level, @NotNull BlockPos pos, @NotNull BlockState state, @NotNull ModelData modelData) {
        CopycatBlock copycatBlock;
        BlockState material;
        ModelData.Builder builder;
        block5: {
            block4: {
                DyeColor color = null;
                BlockEntity blockEntity = level.m_7702_(pos);
                if (blockEntity instanceof IDyedBuffer) {
                    IDyedBuffer be = (IDyedBuffer)blockEntity;
                    color = be.getColor();
                }
                builder = modelData.derive().with(COLOR, color);
                material = CopycatHeadstockModel.getMaterial(modelData);
                Block block = state.m_60734_();
                if (!(block instanceof CopycatBlock)) break block4;
                copycatBlock = (CopycatBlock)block;
                if (material != null) break block5;
            }
            return builder.build();
        }
        OcclusionData occlusionData = new OcclusionData();
        this.gatherOcclusionData(level, pos, state, material, occlusionData, copycatBlock);
        builder.with(OCCLUSION_PROPERTY, (Object)occlusionData);
        ModelData wrappedData = CopycatModel.getModelOf((BlockState)material).getModelData((BlockAndTintGetter)new FilteredBlockAndTintGetter(level, targetPos -> copycatBlock.canConnectTexturesToward(level, pos, targetPos, state)), pos, material, ModelData.EMPTY);
        return builder.with(WRAPPED_DATA_PROPERTY, (Object)wrappedData).build();
    }

    private void gatherOcclusionData(BlockAndTintGetter world, BlockPos pos, BlockState state, BlockState material, OcclusionData occlusionData, CopycatBlock copycatBlock) {
        BlockPos.MutableBlockPos mutablePos = new BlockPos.MutableBlockPos();
        for (Direction face : Iterate.directions) {
            BlockPos.MutableBlockPos neighbourPos = mutablePos.m_122159_((Vec3i)pos, face);
            BlockState neighbourState = world.m_8055_((BlockPos)neighbourPos);
            if (state.supportsExternalFaceHiding() && neighbourState.hidesNeighborFace((BlockGetter)world, (BlockPos)neighbourPos, state, face.m_122424_())) {
                occlusionData.occlude(face);
                continue;
            }
            if (!copycatBlock.canFaceBeOccluded(state, face) || Block.m_152444_((BlockState)material, (BlockGetter)world, (BlockPos)pos, (Direction)face, (BlockPos)neighbourPos)) continue;
            occlusionData.occlude(face);
        }
    }

    @NotNull
    public List<BakedQuad> getQuads(@Nullable BlockState state, @Nullable Direction side, @NotNull RandomSource rand, @NotNull ModelData data, @Nullable RenderType renderType) {
        DyeColor color = (DyeColor)data.get(COLOR);
        ArrayList<BakedQuad> quads = color != null ? new ArrayList<BakedQuad>(CopycatHeadstockModel.filterQuads(CopycatHeadstockModel::filterCopycatParts, BakedModelHelper.swapSprites((List)this.wrapped.m_213637_(state, side, rand), BufferModelUtils.getSwapper(color)))) : new ArrayList<BakedQuad>(CopycatHeadstockModel.filterQuads(CopycatHeadstockModel::filterCopycatParts, this.wrapped.m_213637_(state, side, rand)));
        quads.addAll(this.getCopycatExtensionQuads(state, side, rand, data, renderType));
        return ImmutableList.copyOf(quads);
    }

    @NotNull
    public static BlockState getMaterial(@Nullable ModelData data) {
        BlockState material = data == null ? null : (BlockState)data.get(MATERIAL);
        return material == null ? AllBlocks.COPYCAT_BASE.getDefaultState() : material;
    }

    private List<BakedQuad> getCopycatExtensionQuads(@Nullable BlockState state, @Nullable Direction side, @NotNull RandomSource rand, @NotNull ModelData data, @Nullable RenderType renderType) {
        Direction[] directionArray;
        CopycatBlock ccb;
        Block block;
        if (side != null && (block = state.m_60734_()) instanceof CopycatBlock && (ccb = (CopycatBlock)block).shouldFaceAlwaysRender(state, side)) {
            return Collections.emptyList();
        }
        BlockState material = CopycatHeadstockModel.getMaterial(data);
        OcclusionData occlusionData = (OcclusionData)data.get(OCCLUSION_PROPERTY);
        if (occlusionData != null && occlusionData.isOccluded(side)) {
            return List.of();
        }
        ModelData wrappedData = (ModelData)data.get(WRAPPED_DATA_PROPERTY);
        if (wrappedData == null) {
            wrappedData = ModelData.EMPTY;
        }
        if (renderType != null && !Minecraft.m_91087_().m_91289_().m_110910_(material).getRenderTypes(material, rand, wrappedData).contains(renderType)) {
            return List.of();
        }
        List<BakedQuad> croppedQuads = this.getCroppedQuads(state, side, rand, material, wrappedData, renderType);
        if (side == null && (directionArray = state.m_60734_()) instanceof CopycatBlock) {
            CopycatBlock ccb2 = (CopycatBlock)directionArray;
            for (Direction nonOcclusionSide : Iterate.directions) {
                if (!ccb2.shouldFaceAlwaysRender(state, nonOcclusionSide)) continue;
                croppedQuads.addAll(this.getCroppedQuads(state, nonOcclusionSide, rand, material, wrappedData, renderType));
            }
        }
        return croppedQuads;
    }

    protected List<BakedQuad> getCroppedQuads(@Nullable BlockState state, @Nullable Direction side, RandomSource rand, BlockState material, ModelData wrappedData, @Nullable RenderType renderType) {
        BlockState specialState;
        BakedModel specialModel;
        boolean upsideDown;
        Direction facing = state == null ? Direction.NORTH : state.m_61145_((Property)CopycatHeadstockBlock.FACING).orElse(Direction.NORTH);
        boolean bl = upsideDown = state != null && (Boolean)state.m_61143_((Property)CopycatHeadstockBlock.UPSIDE_DOWN) != false;
        if (CopycatSpecialCases.isBarsMaterial((BlockState)material) && (specialModel = CopycatModel.getModelOf((BlockState)(specialState = (BlockState)((BlockState)CRBlocks.COPYCAT_HEADSTOCK_BARS.getDefaultState().m_61124_((Property)CopycatHeadstockBlock.FACING, (Comparable)facing)).m_61124_((Property)CopycatHeadstockBlock.UPSIDE_DOWN, (Comparable)Boolean.valueOf(upsideDown))))) instanceof CopycatHeadstockBarsModel) {
            CopycatHeadstockBarsModel cm = (CopycatHeadstockBarsModel)specialModel;
            return cm.getCroppedQuads(state, side, rand, material, wrappedData, renderType);
        }
        BakedModel model = CopycatModel.getModelOf((BlockState)material);
        List templateQuads = model.getQuads(material, side, rand, wrappedData, renderType);
        int size = templateQuads.size();
        ArrayList<BakedQuad> quads = new ArrayList<BakedQuad>();
        Vec3 normal = Vec3.m_82528_((Vec3i)facing.m_122436_());
        Vec3 normalScaled14 = normal.m_82490_(0.875);
        for (boolean top : Iterate.trueAndFalse) {
            for (boolean front : Iterate.trueAndFalse) {
                Vec3 offset = normal.m_82490_(front ? 0.0 : -0.8125);
                float contract = 16 - (front ? 1 : 2);
                AABB bb = CUBE_AABB.m_82310_(normal.f_82479_ * (double)contract / 16.0, 0.625, normal.f_82481_ * (double)contract / 16.0);
                if (!front) {
                    bb = bb.m_82383_(normalScaled14);
                }
                if (top) {
                    bb = bb.m_82386_(0.0, 0.625, 0.0);
                } else {
                    offset = offset.m_82520_(0.0, 0.25, 0.0);
                }
                if (upsideDown) {
                    offset = offset.m_82520_(0.0, -0.25, 0.0);
                }
                for (int i = 0; i < size; ++i) {
                    BakedQuad quad = (BakedQuad)templateQuads.get(i);
                    Direction direction = quad.m_111306_();
                    if (front && direction == facing || !front && direction == facing.m_122424_() || top && direction == Direction.DOWN || !top && direction == Direction.UP) continue;
                    quads.add(BakedQuadHelper.cloneWithCustomGeometry((BakedQuad)quad, (int[])BakedModelHelper.cropAndMove((int[])quad.m_111303_(), (TextureAtlasSprite)quad.m_173410_(), (AABB)bb, (Vec3)offset)));
                }
            }
        }
        return quads;
    }

    public List<BakedQuad> m_213637_(@Nullable BlockState state, @Nullable Direction direction, @NotNull RandomSource random) {
        return Collections.emptyList();
    }

    private static boolean filterCopycatParts(BakedQuad quad) {
        return !quad.m_173410_().m_245424_().m_246162_().equals((Object)new ResourceLocation("create", "block/copycat_base"));
    }

    @NotNull
    private static List<BakedQuad> filterQuads(@NotNull Predicate<BakedQuad> filter, @NotNull List<BakedQuad> quads) {
        return quads.stream().filter(filter).toList();
    }

    public List<BakedModel> getRenderPasses(@NotNull ItemStack stack, boolean fabulous) {
        CompoundTag tag;
        BlockState material = AllBlocks.COPYCAT_BASE.getDefaultState();
        UnaryOperator<TextureAtlasSprite> colorSwapper = null;
        if (stack.m_41782_() && (tag = stack.m_41783_()).m_128425_("BlockEntityTag", 10)) {
            CompoundTag blockEntityTag = tag.m_128469_("BlockEntityTag");
            if (blockEntityTag.m_128425_("Material", 10)) {
                material = NbtUtils.m_247651_((HolderGetter)BuiltInRegistries.f_256975_.m_255303_(), (CompoundTag)blockEntityTag.m_128469_("Material"));
            }
            if (blockEntityTag.m_128425_("Color", 3)) {
                colorSwapper = BufferModelUtils.getSwapper(DyeColor.m_41053_((int)blockEntityTag.m_128451_("Color")));
            }
        }
        final BlockState finalMaterial = material;
        final UnaryOperator<TextureAtlasSprite> finalColorSwapper = colorSwapper;
        return List.of(new CopycatHeadstockModel(this.wrapped){

            @Override
            public List<BakedQuad> m_213637_(@Nullable BlockState state, @Nullable Direction direction, @NotNull RandomSource random) {
                List quads = finalColorSwapper != null ? BakedModelHelper.swapSprites((List)CopycatHeadstockModel.this.wrapped.m_213637_(state, direction, random), (UnaryOperator)finalColorSwapper) : CopycatHeadstockModel.this.wrapped.m_213637_(state, direction, random);
                ArrayList<BakedQuad> mutableQuads = new ArrayList<BakedQuad>(CopycatHeadstockModel.filterQuads(CopycatHeadstockModel::filterCopycatParts, quads));
                mutableQuads.addAll(this.getCroppedQuads(null, direction, random, finalMaterial, ModelData.EMPTY, null));
                return ImmutableList.copyOf(mutableQuads);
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

    private static class OcclusionData {
        private final boolean[] occluded = new boolean[6];

        public void occlude(Direction face) {
            this.occluded[face.m_122411_()] = true;
        }

        public boolean isOccluded(Direction face) {
            return face == null ? false : this.occluded[face.m_122411_()];
        }
    }
}

