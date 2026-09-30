/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.PoseStack
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.multiplayer.ClientLevel
 *  net.minecraft.client.renderer.RenderType
 *  net.minecraft.client.renderer.block.model.BakedQuad
 *  net.minecraft.client.renderer.block.model.ItemOverrides
 *  net.minecraft.client.renderer.block.model.ItemTransforms
 *  net.minecraft.client.renderer.texture.TextureAtlasSprite
 *  net.minecraft.client.resources.model.BakedModel
 *  net.minecraft.client.resources.model.ModelResourceLocation
 *  net.minecraft.core.Direction
 *  net.minecraft.util.RandomSource
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.item.ItemDisplayContext
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraftforge.client.model.data.ModelData
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package team.creative.creativecore.client.render.model;

import com.mojang.blaze3d.vertex.PoseStack;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.ItemOverrides;
import net.minecraft.client.renderer.block.model.ItemTransforms;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.client.model.data.ModelData;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import team.creative.creativecore.client.render.model.CreativeItemModel;

public class CreativeBakedModel
implements BakedModel {
    public final ModelResourceLocation location;
    public final CreativeItemModel item;
    protected ItemStack renderedStack = null;
    private BakedModel modelCache;
    public ItemOverrides customOverride = new ItemOverrides(){

        public BakedModel m_173464_(BakedModel original, ItemStack stack, ClientLevel level, LivingEntity entity, int p_173469_) {
            CreativeBakedModel.this.renderedStack = stack;
            return super.m_173464_(original, stack, level, entity, p_173469_);
        }
    };

    public CreativeBakedModel(ModelResourceLocation location, CreativeItemModel item) {
        this.location = location;
        this.item = item;
    }

    public BakedModel get() {
        if (this.modelCache == null) {
            this.modelCache = Minecraft.m_91087_().m_91304_().m_119422_(this.location);
        }
        return this.modelCache;
    }

    @NotNull
    public List<BakedQuad> getQuads(@Nullable BlockState state, @Nullable Direction side, @NotNull RandomSource rand, @NotNull ModelData data, @Nullable RenderType renderType) {
        return this.get().getQuads(state, side, rand, data, renderType);
    }

    public boolean m_7541_() {
        return this.get().m_7541_();
    }

    public boolean m_7539_() {
        return this.get().m_7539_();
    }

    public boolean m_7547_() {
        return this.get().m_7547_();
    }

    public boolean m_7521_() {
        return false;
    }

    public TextureAtlasSprite m_6160_() {
        return this.get().m_6160_();
    }

    public ItemOverrides m_7343_() {
        return this.customOverride;
    }

    public ItemTransforms m_7442_() {
        return this.get().m_7442_();
    }

    public BakedModel applyTransform(ItemDisplayContext transformType, PoseStack poseStack, boolean applyLeftHandTransform) {
        if (this.renderedStack != null) {
            this.item.applyCustomOpenGLHackery(poseStack, this.renderedStack, transformType);
        }
        return super.applyTransform(transformType, poseStack, applyLeftHandTransform);
    }

    public List<BakedQuad> m_213637_(BlockState state, Direction direction, RandomSource source) {
        return this.get().m_213637_(state, direction, source);
    }
}

