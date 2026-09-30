/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.phys.shapes.VoxelShape
 *  org.jetbrains.annotations.Nullable
 */
package malte0811.ferritecore.ducks;

import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

public interface BlockStateCacheAccess {
    public VoxelShape getCollisionShape();

    public void setCollisionShape(VoxelShape var1);

    public VoxelShape[] getOcclusionShapes();

    public void setOcclusionShapes(@Nullable VoxelShape[] var1);

    public boolean[] getFaceSturdy();

    public void setFaceSturdy(boolean[] var1);
}

