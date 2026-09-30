/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.jozufozu.flywheel.core.PartialModel
 *  com.mojang.blaze3d.vertex.PoseStack
 *  com.mojang.blaze3d.vertex.VertexConsumer
 *  com.simibubi.create.foundation.render.CachedBufferer
 *  com.simibubi.create.foundation.utility.Color
 *  net.minecraft.client.player.LocalPlayer
 *  net.minecraft.client.renderer.LightTexture
 *  net.minecraft.client.renderer.MultiBufferSource
 *  net.minecraft.client.renderer.blockentity.BlockEntityRenderer
 *  net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider$Context
 *  net.minecraft.core.BlockPos
 *  net.minecraft.util.Mth
 *  net.minecraft.world.level.LightLayer
 *  net.minecraft.world.level.block.entity.BlockEntity
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.phys.Vec3
 *  org.joml.Matrix4f
 */
package com.mrh0.createaddition.rendering;

import com.jozufozu.flywheel.core.PartialModel;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mrh0.createaddition.config.Config;
import com.mrh0.createaddition.energy.IWireNode;
import com.mrh0.createaddition.energy.WireType;
import com.mrh0.createaddition.event.ClientEventHandler;
import com.mrh0.createaddition.index.CAPartials;
import com.mrh0.createaddition.rendering.CARenderType;
import com.mrh0.createaddition.util.ClientMinecraftWrapper;
import com.mrh0.createaddition.util.Util;
import com.simibubi.create.foundation.render.CachedBufferer;
import com.simibubi.create.foundation.utility.Color;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;

public class WireNodeRenderer<T extends BlockEntity>
implements BlockEntityRenderer<T> {
    private static final float HANG = 0.5f;
    private float time = 0.0f;
    static Color[] colors = new Color[]{Color.RED, Color.GREEN, new Color(0.0f, 0.0f, 1.0f, 1.0f)};
    static float LIGHT_Y_OFFSET = -0.03f;

    public WireNodeRenderer(BlockEntityRendererProvider.Context context) {
    }

    public void m_6922_(T tileEntityIn, float partialTicks, PoseStack matrixStackIn, MultiBufferSource bufferIn, int combinedLightIn, int combinedOverlayIn) {
        IWireNode te = (IWireNode)tileEntityIn;
        this.time += partialTicks;
        for (int i = 0; i < te.getNodeCount(); ++i) {
            if (!te.hasConnection(i)) continue;
            Vec3 d1 = te.getNodeOffset(i);
            float ox1 = (float)d1.m_7096_();
            float oy1 = (float)d1.m_7098_();
            float oz1 = (float)d1.m_7094_();
            IWireNode wn = te.getWireNode(i);
            if (wn == null) {
                return;
            }
            Vec3 d2 = wn.getNodeOffset(te.getOtherNodeIndex(i));
            float ox2 = (float)d2.m_7096_();
            float oy2 = (float)d2.m_7098_();
            float oz2 = (float)d2.m_7094_();
            BlockPos other = te.getNodePos(i);
            float tx = other.m_123341_() - te.getPos().m_123341_();
            float ty = other.m_123342_() - te.getPos().m_123342_();
            float tz = other.m_123343_() - te.getPos().m_123343_();
            matrixStackIn.m_85836_();
            float dis = WireNodeRenderer.distanceFromZero(tx, ty, tz);
            matrixStackIn.m_252880_(tx + 0.5f + ox2, ty + 0.5f + oy2, tz + 0.5f + oz2);
            WireNodeRenderer.wireRender(tileEntityIn, other, matrixStackIn, bufferIn, -tx - ox2 + ox1, -ty - oy2 + oy1, -tz - oz2 + oz1, te.getNodeType(i), dis);
            matrixStackIn.m_85849_();
        }
        if (ClientEventHandler.clientRenderHeldWire) {
            LocalPlayer player = ClientMinecraftWrapper.getPlayer();
            Util.Triple<BlockPos, Integer, WireType> wireNode = Util.getWireNodeOfSpools(player.m_150109_().m_36056_());
            if (wireNode == null) {
                return;
            }
            BlockPos nodePos = (BlockPos)wireNode.a;
            int nodeIndex = (Integer)wireNode.b;
            WireType wireType = (WireType)((Object)wireNode.c);
            if (!nodePos.equals((Object)te.getPos())) {
                return;
            }
            Vec3 d1 = te.getNodeOffset(nodeIndex);
            float ox1 = (float)d1.m_7096_();
            float oy1 = (float)d1.m_7098_();
            float oz1 = (float)d1.m_7094_();
            Vec3 playerPos = player.m_20318_(partialTicks);
            float tx = (float)playerPos.f_82479_ - (float)te.getPos().m_123341_();
            float ty = (float)playerPos.f_82480_ - (float)te.getPos().m_123342_();
            float tz = (float)playerPos.f_82481_ - (float)te.getPos().m_123343_();
            matrixStackIn.m_85836_();
            float dis = WireNodeRenderer.distanceFromZero(tx, ty, tz);
            matrixStackIn.m_252880_(tx + 0.5f, ty + 0.5f, tz + 0.5f);
            WireNodeRenderer.wireRender(tileEntityIn, player.m_20183_(), matrixStackIn, bufferIn, -tx + ox1, -ty + oy1, -tz + oz1, wireType, dis);
            matrixStackIn.m_85849_();
        }
    }

    private static float divf(int a, int b) {
        return (float)a / (float)b;
    }

    private static float hang(float f, float dis) {
        return (float)Math.sin(-f * (float)Math.PI) * (0.5f * dis / (float)((Integer)Config.SMALL_CONNECTOR_MAX_LENGTH.get()).intValue());
    }

    public static float distanceFromZero(float x, float y, float z) {
        return (float)Math.sqrt(Math.pow(x, 2.0) + Math.pow(y, 2.0) + Math.pow(z, 2.0));
    }

    public static void wireRender(BlockEntity tileEntityIn, BlockPos other, PoseStack stack, MultiBufferSource buffer, float x, float y, float z, WireType type, float dis) {
        VertexConsumer ivertexbuilder = buffer.m_6299_(CARenderType.WIRE);
        Matrix4f matrix4f = stack.m_85850_().m_252922_();
        float f = (float)(Mth.m_14193_((double)(x * x + z * z)) * (double)0.025f / 2.0);
        float o1 = z * f;
        float o2 = x * f;
        BlockPos blockpos1 = tileEntityIn.m_58899_();
        BlockPos blockpos2 = other;
        int i = tileEntityIn.m_58904_().m_45517_(LightLayer.BLOCK, blockpos1);
        int j = tileEntityIn.m_58904_().m_45517_(LightLayer.BLOCK, blockpos2);
        int k = tileEntityIn.m_58904_().m_45517_(LightLayer.SKY, blockpos1);
        int l = tileEntityIn.m_58904_().m_45517_(LightLayer.SKY, blockpos2);
        WireNodeRenderer.wirePart(ivertexbuilder, matrix4f, x, y, z, j, i, l, k, 0.025f, 0.025f, o1, o2, type, dis, tileEntityIn.m_58900_(), stack, 0, 1.0f);
        WireNodeRenderer.wirePart(ivertexbuilder, matrix4f, x, y, z, j, i, l, k, 0.025f, 0.0f, o1, o2, type, dis, tileEntityIn.m_58900_(), stack, 1, 1.0f);
    }

    public static void wirePart(VertexConsumer vertBuilder, Matrix4f matrix, float x, float y, float z, int l1, int l2, int l3, int l4, float a, float b, float o1, float o2, WireType type, float dis, BlockState state, PoseStack stack, int lightOffset, float hangFactor) {
        for (int j = 0; j < 24; ++j) {
            float f = (float)j / 23.0f;
            int k = (int)Mth.m_14179_((float)f, (float)l1, (float)l2);
            int l = (int)Mth.m_14179_((float)f, (float)l3, (float)l4);
            int light = LightTexture.m_109885_((int)k, (int)l);
            WireNodeRenderer.wireVert(vertBuilder, matrix, light, x, y, z, a, b, 24, j, false, o1, o2, type, dis, state, stack, lightOffset, hangFactor);
            WireNodeRenderer.wireVert(vertBuilder, matrix, light, x, y, z, a, b, 24, j + 1, true, o1, o2, type, dis, state, stack, lightOffset + 1, hangFactor);
        }
        if (type.isFestive()) {
            stack.m_85836_();
            boolean main = x + y + z > 0.0f;
            for (int j = 0; j < 24; ++j) {
                WireNodeRenderer.lights(vertBuilder, x, y, z, a, b, 24, j + 1, o1, o2, type, dis, state, stack, lightOffset, main);
            }
            stack.m_85849_();
        }
    }

    public static void lights(VertexConsumer vertBuilder, float x, float y, float z, float a, float b, int count, int index, float o1, float o2, WireType type, float dis, BlockState state, PoseStack stack, int lightOffset, boolean main) {
        float part = (float)index / (float)count;
        float fx = x * part;
        float fy = (y > 0.0f ? y * part * part : y - y * (1.0f - part) * (1.0f - part)) + WireNodeRenderer.hang(WireNodeRenderer.divf(index, count), dis) + LIGHT_Y_OFFSET;
        float fz = z * part;
        if (index % 3 == 0 && index != 1 && index != count && lightOffset == 0) {
            CachedBufferer.partial((PartialModel)CAPartials.SMALL_LIGHT, (BlockState)state).color(colors[main ? 2 - index / 3 % 3 : index / 3 % 3]).light(255).translate((double)fx, (double)fy, (double)fz).renderInto(stack, vertBuilder);
        }
    }

    public static void supports(VertexConsumer vertBuilder, float x, float y, float z, float a, float b, int count, int index, float o1, float o2, WireType type, float dis, BlockState state, PoseStack stack, int lightOffset, boolean main) {
        float part = (float)index / (float)count;
        float fx = x * part;
        float fyh = (y > 0.0f ? y * part * part : y - y * (1.0f - part) * (1.0f - part)) + 2.0f * WireNodeRenderer.hang(WireNodeRenderer.divf(index, count), dis);
        float fy = y > 0.0f ? y * part * part : y - y * (1.0f - part) * (1.0f - part);
        float fz = z * part;
        if (index % 3 == 0 && index != 1 && index != count && lightOffset == 0) {
            float l = 27.2f - fyh * 16.0f;
            CachedBufferer.partial((PartialModel)CAPartials.SMALL_LIGHT, (BlockState)state).light(255).translate((double)fx, (double)(fy + WireNodeRenderer.hang(WireNodeRenderer.divf(index, count), dis)), (double)fz).scale(0.5f, l, 0.5f).renderInto(stack, vertBuilder);
        }
    }

    public static void wireVert(VertexConsumer vertBuilder, Matrix4f matrix, int light, float x, float y, float z, float a, float b, int count, int index, boolean sw, float o1, float o2, WireType type, float dis, BlockState state, PoseStack stack, int lightOffset, float hangFactor) {
        int cr = type.getRed();
        int cg = type.getGreen();
        int cb = type.getBlue();
        if (index % 2 == 0) {
            cr = (int)((float)cr * 0.7f);
            cg = (int)((float)cg * 0.7f);
            cb = (int)((float)cb * 0.7f);
        }
        float part = (float)index / (float)count;
        float fx = x * part;
        float fy = (y > 0.0f ? y * part * part : y - y * (1.0f - part) * (1.0f - part)) + hangFactor * WireNodeRenderer.hang(WireNodeRenderer.divf(index, count), dis);
        float fz = z * part;
        if (Math.abs(x) + Math.abs(z) < Math.abs(y)) {
            boolean p = b > 0.0f;
            float c = 0.015f;
            if (!sw) {
                vertBuilder.m_252986_(matrix, fx - c, fy, fz + (p ? -c : c)).m_6122_(cr, cg, cb, 255).m_85969_(light).m_5752_();
            }
            vertBuilder.m_252986_(matrix, fx + c, fy, fz + (p ? c : -c)).m_6122_(cr, cg, cb, 255).m_85969_(light).m_5752_();
            if (sw) {
                vertBuilder.m_252986_(matrix, fx - c, fy, fz + (p ? -c : c)).m_6122_(cr, cg, cb, 255).m_85969_(light).m_5752_();
            }
        } else {
            if (!sw) {
                vertBuilder.m_252986_(matrix, fx + o1, fy + a - b, fz - o2).m_6122_(cr, cg, cb, 255).m_85969_(light).m_5752_();
            }
            vertBuilder.m_252986_(matrix, fx - o1, fy + b, fz + o2).m_6122_(cr, cg, cb, 255).m_85969_(light).m_5752_();
            if (sw) {
                vertBuilder.m_252986_(matrix, fx + o1, fy + a - b, fz - o2).m_6122_(cr, cg, cb, 255).m_85969_(light).m_5752_();
            }
        }
    }
}

