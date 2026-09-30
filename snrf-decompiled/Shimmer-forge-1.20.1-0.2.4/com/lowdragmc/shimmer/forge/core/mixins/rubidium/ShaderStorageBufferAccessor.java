/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.irisshaders.iris.gl.buffer.ShaderStorageBuffer
 *  net.irisshaders.iris.gl.buffer.ShaderStorageInfo
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.gen.Accessor
 *  org.spongepowered.asm.mixin.gen.Invoker
 */
package com.lowdragmc.shimmer.forge.core.mixins.rubidium;

import net.irisshaders.iris.gl.buffer.ShaderStorageBuffer;
import net.irisshaders.iris.gl.buffer.ShaderStorageInfo;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(value={ShaderStorageBuffer.class}, remap=false)
public interface ShaderStorageBufferAccessor {
    @Invoker
    public void callDestroy();

    @Accessor
    public ShaderStorageInfo getInfo();
}

