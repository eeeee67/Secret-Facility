/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.BufferBuilder
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.gen.Accessor
 */
package team.creative.creativecore.mixin;

import com.mojang.blaze3d.vertex.BufferBuilder;
import java.nio.ByteBuffer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={BufferBuilder.class})
public interface BufferBuilderAccessor {
    @Accessor
    public int getVertices();

    @Accessor
    public int getNextElementByte();

    @Accessor
    public ByteBuffer getBuffer();
}

