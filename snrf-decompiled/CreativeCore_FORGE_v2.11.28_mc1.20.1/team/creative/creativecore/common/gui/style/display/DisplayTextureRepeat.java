/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.systems.RenderSystem
 *  com.mojang.blaze3d.vertex.PoseStack
 *  net.minecraft.resources.ResourceLocation
 */
package team.creative.creativecore.common.gui.style.display;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.resources.ResourceLocation;
import team.creative.creativecore.client.render.GuiRenderHelper;
import team.creative.creativecore.common.gui.style.display.DisplayTexture;

public class DisplayTextureRepeat
extends DisplayTexture {
    public int w;
    public int h;

    public DisplayTextureRepeat() {
    }

    public DisplayTextureRepeat(ResourceLocation location, int u, int v, int width, int height) {
        super(location, u, v);
        this.w = width;
        this.h = height;
    }

    @Override
    public void render(PoseStack pose, double x, double y, double width, double height) {
        int renderedWidth;
        RenderSystem.setShaderTexture((int)0, (ResourceLocation)this.location);
        RenderSystem.setShaderColor((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        for (int renderedX = 0; renderedX < (int)width; renderedX += renderedWidth) {
            int renderedHeight;
            renderedWidth = Math.min(this.w, (int)width - renderedX);
            for (int renderedY = 0; renderedY < (int)height; renderedY += renderedHeight) {
                renderedHeight = Math.min(this.h, (int)height - renderedY);
                GuiRenderHelper.textureRect(pose, (int)x + renderedX, renderedY, (int)y + renderedWidth, renderedHeight, this.u, this.v, this.u + renderedWidth, this.v + renderedHeight);
            }
        }
    }
}

