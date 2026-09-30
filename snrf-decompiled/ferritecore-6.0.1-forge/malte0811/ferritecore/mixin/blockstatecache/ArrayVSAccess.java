/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.doubles.DoubleList
 *  net.minecraft.world.phys.shapes.ArrayVoxelShape
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Mutable
 *  org.spongepowered.asm.mixin.gen.Accessor
 */
package malte0811.ferritecore.mixin.blockstatecache;

import it.unimi.dsi.fastutil.doubles.DoubleList;
import malte0811.ferritecore.mixin.blockstatecache.VoxelShapeAccess;
import net.minecraft.world.phys.shapes.ArrayVoxelShape;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={ArrayVoxelShape.class})
public interface ArrayVSAccess
extends VoxelShapeAccess {
    @Accessor(value="xs")
    @Mutable
    public void setXPoints(DoubleList var1);

    @Accessor(value="ys")
    @Mutable
    public void setYPoints(DoubleList var1);

    @Accessor(value="zs")
    @Mutable
    public void setZPoints(DoubleList var1);

    @Accessor(value="xs")
    public DoubleList getXPoints();

    @Accessor(value="ys")
    public DoubleList getYPoints();

    @Accessor(value="zs")
    public DoubleList getZPoints();
}

