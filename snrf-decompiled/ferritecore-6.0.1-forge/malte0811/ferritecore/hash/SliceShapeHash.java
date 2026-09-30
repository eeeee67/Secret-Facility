/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.Hash$Strategy
 */
package malte0811.ferritecore.hash;

import it.unimi.dsi.fastutil.Hash;
import java.util.Objects;
import malte0811.ferritecore.hash.DiscreteVSHash;
import malte0811.ferritecore.hash.VoxelShapeHash;
import malte0811.ferritecore.mixin.blockstatecache.SliceShapeAccess;

public class SliceShapeHash
implements Hash.Strategy<SliceShapeAccess> {
    public static final SliceShapeHash INSTANCE = new SliceShapeHash();

    public int hashCode(SliceShapeAccess o) {
        int result = Objects.hashCode(o.getAxis());
        result = 31 * result + DiscreteVSHash.INSTANCE.hashCode(o.getShape());
        result = 31 * result + VoxelShapeHash.INSTANCE.hashCode(o.getDelegate());
        return result;
    }

    public boolean equals(SliceShapeAccess a, SliceShapeAccess b) {
        if (a == b) {
            return true;
        }
        if (a == null || b == null) {
            return false;
        }
        return Objects.equals(a.getAxis(), b.getAxis()) && VoxelShapeHash.INSTANCE.equals(a.getDelegate(), b.getDelegate()) && DiscreteVSHash.INSTANCE.equals(a.getShape(), b.getShape());
    }
}

