/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraftforge.client.model.lighting.ForgeModelBlockRenderer
 *  net.minecraftforge.client.model.lighting.QuadLighter
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.gen.Accessor
 */
package team.creative.creativecore.mixin;

import net.minecraftforge.client.model.lighting.ForgeModelBlockRenderer;
import net.minecraftforge.client.model.lighting.QuadLighter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={ForgeModelBlockRenderer.class}, remap=false)
public interface ForgeModelBlockRendererAccessor {
    @Accessor
    public ThreadLocal<QuadLighter> getFlatLighter();

    @Accessor
    public ThreadLocal<QuadLighter> getSmoothLighter();
}

