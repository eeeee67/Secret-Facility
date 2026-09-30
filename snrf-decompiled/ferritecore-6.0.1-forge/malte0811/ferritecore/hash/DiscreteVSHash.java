/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.Hash$Strategy
 *  net.minecraft.world.phys.shapes.DiscreteVoxelShape
 */
package malte0811.ferritecore.hash;

import it.unimi.dsi.fastutil.Hash;
import java.util.Objects;
import malte0811.ferritecore.mixin.blockstatecache.BitSetDVSAccess;
import malte0811.ferritecore.mixin.blockstatecache.DiscreteVSAccess;
import malte0811.ferritecore.mixin.blockstatecache.SubShapeAccess;
import net.minecraft.world.phys.shapes.DiscreteVoxelShape;

public class DiscreteVSHash
implements Hash.Strategy<DiscreteVoxelShape> {
    public static final DiscreteVSHash INSTANCE = new DiscreteVSHash();

    public int hashCode(DiscreteVoxelShape shape) {
        return this.hashCode((DiscreteVSAccess)shape);
    }

    public int hashCode(DiscreteVSAccess o) {
        int result = o.getXSize();
        result = 31 * result + o.getYSize();
        result = 31 * result + o.getZSize();
        if (o instanceof SubShapeAccess) {
            SubShapeAccess access = (SubShapeAccess)o;
            result = 31 * result + access.getStartX();
            result = 31 * result + access.getStartY();
            result = 31 * result + access.getStartZ();
            result = 31 * result + access.getEndX();
            result = 31 * result + access.getEndY();
            result = 31 * result + access.getEndZ();
            result = 31 * result + this.hashCode((DiscreteVSAccess)access.getParent());
            return result;
        }
        if (o instanceof BitSetDVSAccess) {
            BitSetDVSAccess access = (BitSetDVSAccess)o;
            result = 31 * result + access.getXMin();
            result = 31 * result + access.getYMin();
            result = 31 * result + access.getZMin();
            result = 31 * result + access.getXMax();
            result = 31 * result + access.getYMax();
            result = 31 * result + access.getZMax();
            result = 31 * result + Objects.hashCode(access.getStorage());
            return result;
        }
        return 31 * result + Objects.hashCode(o);
    }

    public boolean equals(DiscreteVoxelShape a, DiscreteVoxelShape b) {
        return this.equals((DiscreteVSAccess)a, (DiscreteVSAccess)b);
    }

    public boolean equals(DiscreteVSAccess a, DiscreteVSAccess b) {
        if (a == b) {
            return true;
        }
        if (a == null || b == null) {
            return false;
        }
        if (a.getClass() != b.getClass()) {
            return false;
        }
        if (a.getXSize() != b.getXSize() || a.getYSize() != b.getYSize() || a.getZSize() != b.getZSize()) {
            return false;
        }
        if (a instanceof SubShapeAccess) {
            SubShapeAccess accessA = (SubShapeAccess)a;
            SubShapeAccess accessB = (SubShapeAccess)b;
            return accessA.getEndX() == accessB.getEndX() && accessA.getEndY() == accessB.getEndY() && accessA.getEndZ() == accessB.getEndZ() && accessA.getStartX() == accessB.getStartX() && accessA.getStartY() == accessB.getStartY() && accessA.getStartZ() == accessB.getStartZ() && this.equals((DiscreteVSAccess)accessA.getParent(), (DiscreteVSAccess)accessB.getParent());
        }
        if (a instanceof BitSetDVSAccess) {
            BitSetDVSAccess accessA = (BitSetDVSAccess)a;
            BitSetDVSAccess accessB = (BitSetDVSAccess)b;
            return accessA.getXMax() == accessB.getXMax() && accessA.getYMax() == accessB.getYMax() && accessA.getZMax() == accessB.getZMax() && accessA.getXMin() == accessB.getXMin() && accessA.getYMin() == accessB.getYMin() && accessA.getZMin() == accessB.getZMin() && accessA.getStorage().equals(accessB.getStorage());
        }
        return a.equals(b);
    }
}

