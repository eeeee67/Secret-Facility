/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.renderer.block.model.BakedQuad
 *  net.minecraft.core.Direction
 *  net.minecraftforge.client.model.IQuadTransformer
 */
package team.creative.creativecore.client.render.model;

import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.core.Direction;
import net.minecraftforge.client.model.IQuadTransformer;
import team.creative.creativecore.client.render.box.RenderBox;
import team.creative.creativecore.common.util.mc.ColorUtils;

public class CreativeBakedQuad
extends BakedQuad {
    public final RenderBox cube;

    public CreativeBakedQuad(int[] vertices, BakedQuad quad, RenderBox cube, int tintedColor, boolean shouldOverrideColor) {
        this(vertices, quad, cube, tintedColor, shouldOverrideColor, quad.m_111306_());
    }

    public CreativeBakedQuad(int[] vertices, BakedQuad quad, RenderBox cube, int tintedColor, boolean shouldOverrideColor, Direction facing) {
        super(vertices, shouldOverrideColor ? tintedColor : quad.m_111305_(), facing, quad.m_173410_(), quad.m_111307_());
        this.cube = cube;
    }

    public void updateAlpha() {
        int alpha = ColorUtils.alpha(this.cube.color);
        if (alpha == 255) {
            return;
        }
        for (int k = 0; k < 4; ++k) {
            int index = k * IQuadTransformer.STRIDE + IQuadTransformer.COLOR;
            this.m_111303_()[index] = ColorUtils.setAlpha(this.m_111303_()[index], alpha);
        }
    }
}

