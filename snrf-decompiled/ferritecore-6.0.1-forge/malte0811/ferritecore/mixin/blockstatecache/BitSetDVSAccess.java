/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.phys.shapes.BitSetDiscreteVoxelShape
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.gen.Accessor
 */
package malte0811.ferritecore.mixin.blockstatecache;

import java.util.BitSet;
import malte0811.ferritecore.mixin.blockstatecache.DiscreteVSAccess;
import net.minecraft.world.phys.shapes.BitSetDiscreteVoxelShape;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={BitSetDiscreteVoxelShape.class})
public interface BitSetDVSAccess
extends DiscreteVSAccess {
    @Accessor
    public BitSet getStorage();

    @Accessor
    public int getXMin();

    @Accessor
    public int getYMin();

    @Accessor
    public int getZMin();

    @Accessor
    public int getXMax();

    @Accessor
    public int getYMax();

    @Accessor
    public int getZMax();
}

