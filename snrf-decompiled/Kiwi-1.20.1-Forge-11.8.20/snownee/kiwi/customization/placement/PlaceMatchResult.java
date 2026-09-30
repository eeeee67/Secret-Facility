/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.Vec3i
 *  net.minecraft.world.level.block.state.BlockState
 */
package snownee.kiwi.customization.placement;

import java.util.List;
import net.minecraft.core.Vec3i;
import net.minecraft.world.level.block.state.BlockState;
import snownee.kiwi.customization.placement.SlotLink;

public record PlaceMatchResult(BlockState blockState, int interest, List<SlotLink.MatchResult> links, List<Vec3i> offsets) implements Comparable<PlaceMatchResult>
{
    @Override
    public int compareTo(PlaceMatchResult o) {
        return Integer.compare(o.interest, this.interest);
    }
}

