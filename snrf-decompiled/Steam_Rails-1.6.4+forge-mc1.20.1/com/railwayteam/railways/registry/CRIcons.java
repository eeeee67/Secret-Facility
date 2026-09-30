/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.systems.RenderSystem
 *  com.mojang.blaze3d.vertex.PoseStack
 *  com.mojang.blaze3d.vertex.VertexConsumer
 *  com.simibubi.create.foundation.gui.AllIcons
 *  com.simibubi.create.foundation.gui.element.DelegatedStencilElement
 *  com.simibubi.create.foundation.utility.Color
 *  net.minecraft.client.gui.GuiGraphics
 *  net.minecraft.client.renderer.MultiBufferSource
 *  net.minecraft.client.renderer.RenderType
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.phys.Vec3
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 *  org.joml.Matrix4f
 */
package com.railwayteam.railways.registry;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.railwayteam.railways.Railways;
import com.simibubi.create.foundation.gui.AllIcons;
import com.simibubi.create.foundation.gui.element.DelegatedStencilElement;
import com.simibubi.create.foundation.utility.Color;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.joml.Matrix4f;

public class CRIcons
extends AllIcons {
    public static final ResourceLocation ICON_ATLAS = Railways.asResource("textures/gui/icons.png");
    public static final int ICON_ATLAS_SIZE = 256;
    private static int x = 0;
    private static int y = -1;
    private int iconX;
    private int iconY;
    public static final CRIcons I_SEARCH_DOWN = CRIcons.newRow();
    public static final CRIcons I_SEARCH_UP = CRIcons.next();
    public static final CRIcons I_COUPLING_BOTH = CRIcons.newRow();
    public static final CRIcons I_COUPLING_COUPLE = CRIcons.next();
    public static final CRIcons I_COUPLING_DECOUPLE = CRIcons.next();
    public static final CRIcons I_DOOR_MANUAL = CRIcons.newRow();
    public static final CRIcons I_DOOR_NORMAL = CRIcons.next();
    public static final CRIcons I_DOOR_SPECIAL = CRIcons.next();
    public static final CRIcons I_DOOR_SPECIAL_INVERTED = CRIcons.next();
    public static final CRIcons I_SWITCH_MANUAL = CRIcons.newRow();
    public static final CRIcons I_SWITCH_AUTO = CRIcons.next();
    public static final CRIcons I_SWAP_TRACKS = CRIcons.newRow();
    public static final CRIcons I_NARROW = CRIcons.newRow();
    public static final CRIcons I_STANDARD = CRIcons.next();
    public static final CRIcons I_WIDE = CRIcons.next();
    public static final CRIcons I_FAVORITE = CRIcons.next();
    public static final CRIcons I_FAVORITED = CRIcons.next();

    public CRIcons(int x, int y) {
        super(x, y);
        this.iconX = x * 16;
        this.iconY = y * 16;
    }

    private static CRIcons next() {
        return new CRIcons(++x, y);
    }

    private static CRIcons newRow() {
        x = 0;
        return new CRIcons(0, ++y);
    }

    @OnlyIn(value=Dist.CLIENT)
    public void bind() {
        RenderSystem.setShaderTexture((int)0, (ResourceLocation)ICON_ATLAS);
    }

    @OnlyIn(value=Dist.CLIENT)
    public void render(GuiGraphics graphics, int x, int y) {
        graphics.m_280398_(ICON_ATLAS, x, y, 0, (float)this.iconX, (float)this.iconY, 16, 16, 256, 256);
    }

    @OnlyIn(value=Dist.CLIENT)
    public void render(PoseStack ms, MultiBufferSource buffer, int color) {
        VertexConsumer builder = buffer.m_6299_(RenderType.m_110497_((ResourceLocation)ICON_ATLAS));
        Matrix4f matrix = ms.m_85850_().m_252922_();
        Color rgb = new Color(color);
        int light = 0xF000F0;
        Vec3 vec1 = new Vec3(0.0, 0.0, 0.0);
        Vec3 vec2 = new Vec3(0.0, 1.0, 0.0);
        Vec3 vec3 = new Vec3(1.0, 1.0, 0.0);
        Vec3 vec4 = new Vec3(1.0, 0.0, 0.0);
        float u1 = (float)this.iconX * 1.0f / 256.0f;
        float u2 = (float)(this.iconX + 16) * 1.0f / 256.0f;
        float v1 = (float)this.iconY * 1.0f / 256.0f;
        float v2 = (float)(this.iconY + 16) * 1.0f / 256.0f;
        this.vertex(builder, matrix, vec1, rgb, u1, v1, light);
        this.vertex(builder, matrix, vec2, rgb, u1, v2, light);
        this.vertex(builder, matrix, vec3, rgb, u2, v2, light);
        this.vertex(builder, matrix, vec4, rgb, u2, v1, light);
    }

    @OnlyIn(value=Dist.CLIENT)
    private void vertex(VertexConsumer builder, Matrix4f matrix, Vec3 vec, Color rgb, float u, float v, int light) {
        builder.m_252986_(matrix, (float)vec.f_82479_, (float)vec.f_82480_, (float)vec.f_82481_).m_6122_(rgb.getRed(), rgb.getGreen(), rgb.getBlue(), 255).m_7421_(u, v).m_85969_(light).m_5752_();
    }

    @OnlyIn(value=Dist.CLIENT)
    public DelegatedStencilElement asStencil() {
        return (DelegatedStencilElement)new DelegatedStencilElement().withStencilRenderer((ms, w, h, alpha) -> this.render(ms, 0, 0)).withBounds(16, 16);
    }
}

