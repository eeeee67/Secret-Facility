/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.Direction$Axis
 *  net.minecraft.world.phys.shapes.SliceShape
 *  net.minecraft.world.phys.shapes.VoxelShape
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.gen.Accessor
 */
package malte0811.ferritecore.mixin.blockstatecache;

import malte0811.ferritecore.mixin.blockstatecache.VoxelShapeAccess;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.shapes.SliceShape;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={SliceShape.class})
public interface SliceShapeAccess
extends VoxelShapeAccess {
    @Accessor
    public VoxelShape getDelegate();

    @Accessor
    public Direction.Axis getAxis();
}

