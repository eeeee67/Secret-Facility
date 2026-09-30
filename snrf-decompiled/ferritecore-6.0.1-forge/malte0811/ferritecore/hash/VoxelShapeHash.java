/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.Hash$Strategy
 *  net.minecraft.world.phys.shapes.CubeVoxelShape
 *  net.minecraft.world.phys.shapes.VoxelShape
 */
package malte0811.ferritecore.hash;

import it.unimi.dsi.fastutil.Hash;
import malte0811.ferritecore.hash.ArrayVoxelShapeHash;
import malte0811.ferritecore.hash.DiscreteVSHash;
import malte0811.ferritecore.hash.SliceShapeHash;
import malte0811.ferritecore.mixin.blockstatecache.ArrayVSAccess;
import malte0811.ferritecore.mixin.blockstatecache.SliceShapeAccess;
import malte0811.ferritecore.mixin.blockstatecache.VoxelShapeAccess;
import net.minecraft.world.phys.shapes.CubeVoxelShape;
import net.minecraft.world.phys.shapes.VoxelShape;

public class VoxelShapeHash
implements Hash.Strategy<VoxelShape> {
    public static final VoxelShapeHash INSTANCE = new VoxelShapeHash();

    public int hashCode(VoxelShape o) {
        return this.hashCode((VoxelShapeAccess)o);
    }

    public int hashCode(VoxelShapeAccess o) {
        if (o instanceof SliceShapeAccess) {
            SliceShapeAccess access = (SliceShapeAccess)o;
            return SliceShapeHash.INSTANCE.hashCode(access);
        }
        if (o instanceof ArrayVSAccess) {
            ArrayVSAccess access = (ArrayVSAccess)o;
            return ArrayVoxelShapeHash.INSTANCE.hashCode(access);
        }
        if (this.isCubeShape(o)) {
            return DiscreteVSHash.INSTANCE.hashCode(o.getShape());
        }
        return o.hashCode();
    }

    public boolean equals(VoxelShape a, VoxelShape b) {
        return this.equals((VoxelShapeAccess)a, (VoxelShapeAccess)b);
    }

    public boolean equals(VoxelShapeAccess a, VoxelShapeAccess b) {
        if (a == b) {
            return true;
        }
        if (a == null || b == null) {
            return false;
        }
        if (a.getClass() != b.getClass()) {
            return false;
        }
        if (a instanceof SliceShapeAccess) {
            SliceShapeAccess accessA = (SliceShapeAccess)a;
            return SliceShapeHash.INSTANCE.equals(accessA, (SliceShapeAccess)b);
        }
        if (a instanceof ArrayVSAccess) {
            ArrayVSAccess accessA = (ArrayVSAccess)a;
            return ArrayVoxelShapeHash.INSTANCE.equals(accessA, (ArrayVSAccess)b);
        }
        if (this.isCubeShape(a)) {
            return DiscreteVSHash.INSTANCE.equals(a.getShape(), b.getShape());
        }
        return a.equals(b);
    }

    private boolean isCubeShape(Object o) {
        return o instanceof CubeVoxelShape;
    }
}

