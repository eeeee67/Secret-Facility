/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.BlockPos$MutableBlockPos
 */
package org.embeddedt.modernfix.util.blockpos;

import java.util.Iterator;
import java.util.NoSuchElementException;
import net.minecraft.core.BlockPos;

public class SectionBlockPosIterator
implements Iterator<BlockPos> {
    private final BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
    private int index = 0;
    private final int baseX;
    private final int baseY;
    private final int baseZ;

    public SectionBlockPosIterator(int baseX, int baseY, int baseZ) {
        this.baseX = baseX;
        this.baseY = baseY;
        this.baseZ = baseZ;
    }

    public SectionBlockPosIterator(BlockPos pos) {
        this(pos.m_123341_(), pos.m_123342_(), pos.m_123343_());
    }

    @Override
    public boolean hasNext() {
        return this.index < 4096;
    }

    @Override
    public BlockPos next() {
        int i = this.index;
        if (i >= 4096) {
            throw new NoSuchElementException();
        }
        this.index = i + 1;
        BlockPos.MutableBlockPos pos = this.pos;
        pos.m_122178_(this.baseX + (i & 0xF), this.baseY + (i >> 8 & 0xF), this.baseZ + (i >> 4 & 0xF));
        return pos;
    }
}

