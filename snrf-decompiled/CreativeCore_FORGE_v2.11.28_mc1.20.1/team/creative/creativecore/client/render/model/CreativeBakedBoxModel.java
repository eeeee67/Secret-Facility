/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.multiplayer.ClientLevel
 *  net.minecraft.client.renderer.RenderType
 *  net.minecraft.client.renderer.Sheets
 *  net.minecraft.client.renderer.block.model.BakedQuad
 *  net.minecraft.client.renderer.block.model.ItemOverrides
 *  net.minecraft.client.resources.model.BakedModel
 *  net.minecraft.client.resources.model.ModelResourceLocation
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.util.RandomSource
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.BlockAndTintGetter
 *  net.minecraft.world.level.ItemLike
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraftforge.client.model.data.ModelData
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package team.creative.creativecore.client.render.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.ItemOverrides;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.client.model.data.ModelData;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import team.creative.creativecore.client.render.box.QuadGeneratorContext;
import team.creative.creativecore.client.render.box.RenderBox;
import team.creative.creativecore.client.render.model.CreativeBakedBoxModelTranslucent;
import team.creative.creativecore.client.render.model.CreativeBakedModel;
import team.creative.creativecore.client.render.model.CreativeBakedQuad;
import team.creative.creativecore.client.render.model.CreativeBlockModel;
import team.creative.creativecore.client.render.model.CreativeItemBoxModel;
import team.creative.creativecore.common.util.math.base.Facing;

public class CreativeBakedBoxModel
extends CreativeBakedModel {
    public static Minecraft mc = Minecraft.m_91087_();
    private static final ThreadLocal<QuadGeneratorContext> QUAD_CONTEXT = ThreadLocal.withInitial(QuadGeneratorContext::new);
    private final List<BakedModel> both;
    private final CreativeBakedBoxModelTranslucent pairModel;
    public CreativeBlockModel block;
    public ItemOverrides customOverride = new ItemOverrides(){

        public BakedModel m_173464_(BakedModel original, ItemStack stack, ClientLevel level, LivingEntity entity, int p_173469_) {
            CreativeBakedBoxModel.this.renderedStack = stack;
            return super.m_173464_(original, stack, level, entity, p_173469_);
        }
    };

    public static List<BakedQuad> compileBoxes(List<? extends RenderBox> boxes, Facing side, RenderType layer, RandomSource rand, boolean item, List<BakedQuad> baked) {
        if (side == null) {
            return Collections.EMPTY_LIST;
        }
        for (int i = 0; i < boxes.size(); ++i) {
            RenderBox box = boxes.get(i);
            if (!box.shouldRenderFace(side)) continue;
            BlockState state = Blocks.f_50016_.m_49966_();
            if (box.state != null) {
                state = box.state;
            }
            BakedModel blockModel = mc.m_91289_().m_110910_(state);
            int defaultColor = -1;
            if (item) {
                defaultColor = mc.getItemColors().m_92676_(new ItemStack((ItemLike)state.m_60734_()), defaultColor);
            }
            QuadGeneratorContext context = QUAD_CONTEXT.get();
            baked.addAll(box.getBakedQuad(context, null, null, box.getOffset(), state, blockModel, side, layer, rand, true, defaultColor));
            context.clear();
        }
        for (BakedQuad quad : baked) {
            if (!(quad instanceof CreativeBakedQuad)) continue;
            CreativeBakedQuad c = (CreativeBakedQuad)quad;
            c.updateAlpha();
        }
        return baked;
    }

    public CreativeBakedBoxModel(ModelResourceLocation location, CreativeItemBoxModel item, CreativeBlockModel block) {
        super(location, item);
        this.block = block;
        this.pairModel = new CreativeBakedBoxModelTranslucent(location, item, block);
        this.both = Arrays.asList(this, this.pairModel);
    }

    CreativeBakedBoxModel(ModelResourceLocation location, CreativeItemBoxModel item, CreativeBlockModel block, boolean outside) {
        super(location, item);
        this.block = block;
        if (outside) {
            this.pairModel = new CreativeBakedBoxModelTranslucent(location, item, block);
            this.both = Arrays.asList(this, this.pairModel);
        } else {
            this.pairModel = null;
            this.both = null;
        }
    }

    public List<BakedModel> getRenderPasses(ItemStack itemStack, boolean fabulous) {
        if (((CreativeItemBoxModel)this.item).hasTranslucentLayer(itemStack)) {
            this.pairModel.renderedStack = this.renderedStack;
            return this.both;
        }
        return super.getRenderPasses(itemStack, fabulous);
    }

    @NotNull
    public ModelData getModelData(@NotNull BlockAndTintGetter level, @NotNull BlockPos pos, @NotNull BlockState state, @NotNull ModelData modelData) {
        if (this.block != null) {
            return this.block.getModelData(level, pos, state, modelData);
        }
        return modelData;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    @NotNull
    public List<BakedQuad> getQuads(@Nullable BlockState state, @Nullable Direction direction, @NotNull RandomSource rand, @NotNull ModelData extraData, @Nullable RenderType layer) {
        Facing facing = Facing.get(direction);
        if (state != null) {
            if (this.block != null) {
                return CreativeBakedBoxModel.compileBoxes(this.block.getBoxes(state, extraData, rand), facing, layer, rand, false, new ArrayList<BakedQuad>());
            }
            return Collections.EMPTY_LIST;
        }
        if (this.renderedStack == null || this.renderedStack.m_41619_() || direction != null) {
            return Collections.EMPTY_LIST;
        }
        try {
            List<BakedQuad> cached = ((CreativeItemBoxModel)this.item).getCachedModel(this.translucent(), this.renderedStack, false);
            if (cached != null) {
                List<BakedQuad> list = cached;
                return list;
            }
            List<? extends RenderBox> boxes = ((CreativeItemBoxModel)this.item).getBoxes(this.renderedStack, this.translucent());
            if (boxes != null) {
                cached = new ArrayList<BakedQuad>();
                for (int i = 0; i < Facing.VALUES.length; ++i) {
                    CreativeBakedBoxModel.compileBoxes(boxes, Facing.VALUES[i], layer, rand, true, cached);
                }
                ((CreativeItemBoxModel)this.item).saveCachedModel(this.translucent(), cached, this.renderedStack, false);
                List<BakedQuad> list = cached;
                return list;
            }
            List list = Collections.EMPTY_LIST;
            return list;
        }
        finally {
            this.renderedStack = null;
        }
    }

    public boolean translucent() {
        return false;
    }

    @Override
    @Deprecated
    public List<BakedQuad> m_213637_(BlockState state, Direction direction, RandomSource rand) {
        return this.getQuads(state, direction, rand, ModelData.EMPTY, Sheets.m_110790_());
    }
}

