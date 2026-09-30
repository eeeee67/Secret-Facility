/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.phys.shapes.VoxelShape
 *  org.jetbrains.annotations.Nullable
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Mutable
 *  org.spongepowered.asm.mixin.Shadow
 */
package malte0811.ferritecore.mixin.blockstatecache;

import malte0811.ferritecore.ducks.BlockStateCacheAccess;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(targets={"net.minecraft.world.level.block.state.BlockBehaviour$BlockStateBase$Cache"})
public class BlockStateCacheMixin
implements BlockStateCacheAccess {
    @Shadow
    @Final
    @Mutable
    protected VoxelShape f_60842_;
    @Shadow
    @Final
    @Mutable
    @Nullable
    VoxelShape[] f_60849_;
    @Shadow
    @Final
    @Mutable
    private boolean[] f_60850_;

    @Override
    public VoxelShape getCollisionShape() {
        return this.f_60842_;
    }

    @Override
    public void setCollisionShape(VoxelShape newShape) {
        this.f_60842_ = newShape;
    }

    @Override
    public VoxelShape[] getOcclusionShapes() {
        return this.f_60849_;
    }

    @Override
    public void setOcclusionShapes(@Nullable VoxelShape[] newShapes) {
        this.f_60849_ = newShapes;
    }

    @Override
    public boolean[] getFaceSturdy() {
        return this.f_60850_;
    }

    @Override
    public void setFaceSturdy(boolean[] newFaceSturdyArray) {
        this.f_60850_ = newFaceSturdyArray;
    }
}

