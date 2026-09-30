/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.phys.shapes.DiscreteVoxelShape
 *  net.minecraft.world.phys.shapes.VoxelShape
 *  org.jetbrains.annotations.Nullable
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Mutable
 *  org.spongepowered.asm.mixin.gen.Accessor
 */
package malte0811.ferritecore.mixin.blockstatecache;

import net.minecraft.world.phys.shapes.DiscreteVoxelShape;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={VoxelShape.class})
public interface VoxelShapeAccess {
    @Accessor
    public DiscreteVoxelShape getShape();

    @Accessor
    @Nullable
    public VoxelShape[] getFaces();

    @Accessor
    @Mutable
    public void setShape(DiscreteVoxelShape var1);

    @Accessor
    public void setFaces(@Nullable VoxelShape[] var1);
}

