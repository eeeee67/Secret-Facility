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
import team.creative.creativecore.common.gui.style.display.StyleDisplay;

public class DisplayTexture
extends StyleDisplay {
    public ResourceLocation location;
    public int u;
    public int v;

    public DisplayTexture() {
        this(new ResourceLocation("missing"), 0, 0);
    }

    public DisplayTexture(ResourceLocation location, int u, int v) {
        this.location = location;
        this.u = u;
        this.v = v;
    }

    @Override
    public void render(PoseStack pose, double x, double y, double width, double height) {
        RenderSystem.setShaderTexture((int)0, (ResourceLocation)this.location);
        RenderSystem.setShaderColor((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        GuiRenderHelper.textureRect(pose, (int)x, (int)y, (int)width, (int)height, this.u, this.v);
    }
}

