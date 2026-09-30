/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.phys.shapes.DiscreteVoxelShape
 *  net.minecraft.world.phys.shapes.SubShape
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.gen.Accessor
 */
package malte0811.ferritecore.mixin.blockstatecache;

import malte0811.ferritecore.mixin.blockstatecache.DiscreteVSAccess;
import net.minecraft.world.phys.shapes.DiscreteVoxelShape;
import net.minecraft.world.phys.shapes.SubShape;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={SubShape.class})
public interface SubShapeAccess
extends DiscreteVSAccess {
    @Accessor
    public DiscreteVoxelShape getParent();

    @Accessor
    public int getStartX();

    @Accessor
    public int getStartY();

    @Accessor
    public int getStartZ();

    @Accessor
    public int getEndX();

    @Accessor
    public int getEndY();

    @Accessor
    public int getEndZ();
}

