/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.decoration.copycat.CopycatModel
 *  com.simibubi.create.foundation.block.render.SpriteShiftEntry
 *  com.simibubi.create.foundation.model.BakedQuadHelper
 *  net.minecraft.client.renderer.RenderType
 *  net.minecraft.client.renderer.block.model.BakedQuad
 *  net.minecraft.client.renderer.texture.TextureAtlasSprite
 *  net.minecraft.client.resources.model.BakedModel
 *  net.minecraft.core.Direction
 *  net.minecraft.core.Direction$Axis
 *  net.minecraft.util.RandomSource
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraftforge.client.model.data.ModelData
 */
package com.railwayteam.railways.content.buffer.headstock.forge;

import com.simibubi.create.content.decoration.copycat.CopycatModel;
import com.simibubi.create.foundation.block.render.SpriteShiftEntry;
import com.simibubi.create.foundation.model.BakedQuadHelper;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.client.model.data.ModelData;

public class CopycatHeadstockBarsModel
extends CopycatModel {
    public CopycatHeadstockBarsModel(BakedModel originalModel) {
        super(originalModel);
    }

    public boolean m_7541_() {
        return false;
    }

    protected List<BakedQuad> getCroppedQuads(BlockState state, Direction side, RandomSource rand, BlockState material, ModelData wrappedData, RenderType renderType) {
        BakedQuad quad;
        int i;
        BakedModel model = CopycatHeadstockBarsModel.getModelOf((BlockState)material);
        List superQuads = this.originalModel.getQuads(state, side, rand, wrappedData, renderType);
        TextureAtlasSprite targetSprite = model.getParticleIcon(wrappedData);
        if (side != null && side.m_122434_() == Direction.Axis.Y) {
            List templateQuads = model.getQuads(material, null, rand, wrappedData, renderType);
            for (i = 0; i < templateQuads.size(); ++i) {
                quad = (BakedQuad)templateQuads.get(i);
                if (quad.m_111306_() != Direction.UP) continue;
                targetSprite = quad.m_173410_();
                break;
            }
        }
        if (targetSprite == null) {
            return superQuads;
        }
        ArrayList<BakedQuad> quads = new ArrayList<BakedQuad>();
        for (i = 0; i < superQuads.size(); ++i) {
            quad = (BakedQuad)superQuads.get(i);
            TextureAtlasSprite original = quad.m_173410_();
            BakedQuad newQuad = BakedQuadHelper.clone((BakedQuad)quad);
            int[] vertexData = newQuad.m_111303_();
            for (int vertex = 0; vertex < 4; ++vertex) {
                BakedQuadHelper.setU((int[])vertexData, (int)vertex, (float)targetSprite.m_118367_((double)SpriteShiftEntry.getUnInterpolatedU((TextureAtlasSprite)original, (float)BakedQuadHelper.getU((int[])vertexData, (int)vertex))));
                BakedQuadHelper.setV((int[])vertexData, (int)vertex, (float)targetSprite.m_118393_((double)SpriteShiftEntry.getUnInterpolatedV((TextureAtlasSprite)original, (float)BakedQuadHelper.getV((int[])vertexData, (int)vertex))));
            }
            quads.add(newQuad);
        }
        return quads;
    }
}

