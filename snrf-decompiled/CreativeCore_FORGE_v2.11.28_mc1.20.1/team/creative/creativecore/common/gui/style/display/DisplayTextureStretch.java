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

public class DisplayTextureStretch
extends DisplayTexture {
    public int w;
    public int h;

    public DisplayTextureStretch() {
    }

    public DisplayTextureStretch(ResourceLocation location, int u, int v, int width, int height) {
        super(location, u, v);
        this.w = width;
        this.h = height;
    }

    @Override
    public void render(PoseStack pose, double x, double y, double width, double height) {
        RenderSystem.setShaderTexture((int)0, (ResourceLocation)this.location);
        RenderSystem.setShaderColor((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        GuiRenderHelper.textureRect(pose, (int)x, (int)y, (int)width, (int)height, this.u, this.v, this.u + this.w, this.v + this.h);
    }
}

