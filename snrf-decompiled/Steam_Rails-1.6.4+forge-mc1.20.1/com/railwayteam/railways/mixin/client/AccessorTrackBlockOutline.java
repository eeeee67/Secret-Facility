/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.trains.track.TrackBlockOutline
 *  net.minecraft.world.phys.shapes.VoxelShape
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.gen.Accessor
 */
package com.railwayteam.railways.mixin.client;

import com.simibubi.create.content.trains.track.TrackBlockOutline;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={TrackBlockOutline.class})
public interface AccessorTrackBlockOutline {
    @Accessor(value="LONG_CROSS")
    public static VoxelShape getLongCross() {
        throw new AssertionError();
    }

    @Accessor(value="LONG_ORTHO")
    public static VoxelShape getLongOrtho() {
        throw new AssertionError();
    }

    @Accessor(value="LONG_ORTHO_OFFSET")
    public static VoxelShape getLongOrthoOffset() {
        throw new AssertionError();
    }
}

