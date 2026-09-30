/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.block.entity.BlockEntity
 *  net.minecraft.world.level.block.state.BlockState
 */
package team.creative.creativecore.common.level;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import team.creative.creativecore.common.util.type.map.HashMapList;

public class NeighborUpdateCollector {
    private final HashMapList<Level, BlockPos> blocksToUpdate = new HashMapList();

    public NeighborUpdateCollector(Level level, Collection<BlockPos> positions) {
        this.blocksToUpdate.add(level, (BlockPos)positions);
    }

    public NeighborUpdateCollector() {
    }

    public void add(Level level, BlockPos pos) {
        this.blocksToUpdate.add(level, pos);
    }

    public void add(BlockEntity be) {
        this.blocksToUpdate.add(be.m_58904_(), be.m_58899_());
    }

    public void add(Level level, Collection<BlockPos> positions) {
        this.blocksToUpdate.add(level, (BlockPos)positions);
    }

    protected void processPosition(Level level, BlockPos pos, HashSet<BlockPos> notifiedBlocks) {
        BlockState origin = level.m_8055_(pos);
        for (int i = 0; i < 6; ++i) {
            BlockPos neighbour = pos.m_121945_(Direction.values()[i]);
            if (notifiedBlocks.contains(neighbour) || this.blocksToUpdate.contains(neighbour)) continue;
            level.m_8055_(neighbour).m_60690_(level, neighbour, origin.m_60734_(), pos, false);
            notifiedBlocks.add(neighbour);
        }
    }

    public void process(Level level) {
        HashSet<BlockPos> notifiedBlocks = new HashSet<BlockPos>();
        ArrayList<BlockPos> positions = this.blocksToUpdate.removeKey(level);
        for (BlockPos pos : positions) {
            this.processPosition(level, pos, notifiedBlocks);
        }
    }

    public void process() {
        HashSet<BlockPos> notifiedBlocks = new HashSet<BlockPos>();
        for (Map.Entry<Level, ArrayList<BlockPos>> entry : this.blocksToUpdate.entrySet()) {
            for (BlockPos pos : entry.getValue()) {
                this.processPosition(entry.getKey(), pos, notifiedBlocks);
            }
            notifiedBlocks.clear();
        }
        this.blocksToUpdate.clear();
    }
}

