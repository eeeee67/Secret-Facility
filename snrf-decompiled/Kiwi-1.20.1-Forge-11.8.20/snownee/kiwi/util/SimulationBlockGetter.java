/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Vec3i
 *  net.minecraft.world.level.LightLayer
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraft.world.level.block.entity.BlockEntity
 *  net.minecraft.world.level.block.state.BlockState
 */
package snownee.kiwi.util;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import snownee.kiwi.util.WrappedBlockGetter;

public class SimulationBlockGetter
extends WrappedBlockGetter {
    private BlockEntity simulatedBlockEntity;
    private BlockPos simulatedPos;
    private boolean useSelfLight;
    private int globalLight = -1;

    public void setBlockEntity(BlockEntity blockEntity) {
        this.simulatedBlockEntity = blockEntity;
    }

    public void setPos(BlockPos pos) {
        this.simulatedPos = pos;
    }

    @Override
    public BlockEntity m_7702_(BlockPos pos) {
        if (this.simulatedBlockEntity != null && pos.equals((Object)this.simulatedPos)) {
            return this.simulatedBlockEntity;
        }
        return super.m_7702_(pos);
    }

    public void useSelfLight(boolean useSelfLight) {
        this.useSelfLight = useSelfLight;
    }

    @Override
    public BlockState m_8055_(BlockPos pos) {
        if (this.globalLight != -1 && !pos.equals((Object)this.simulatedPos)) {
            return Blocks.f_50016_.m_49966_();
        }
        if (this.useSelfLight && this.simulatedPos != null && this.simulatedPos.m_123333_((Vec3i)pos) < 3) {
            return Blocks.f_50016_.m_49966_();
        }
        return super.m_8055_(pos);
    }

    public int m_45517_(LightLayer lightType, BlockPos pos) {
        if (this.globalLight != -1) {
            return this.globalLight;
        }
        if (this.useSelfLight && this.simulatedPos != null && this.simulatedPos.m_123333_((Vec3i)pos) < 3) {
            pos = this.simulatedPos;
        }
        return super.m_45517_(lightType, pos);
    }

    public void setOverrideLight(int i) {
        this.globalLight = i;
    }
}

