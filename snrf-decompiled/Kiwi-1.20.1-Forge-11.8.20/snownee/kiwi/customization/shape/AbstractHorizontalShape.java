/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.Direction
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.phys.shapes.CollisionContext
 *  net.minecraft.world.phys.shapes.VoxelShape
 */
package snownee.kiwi.customization.shape;

import net.minecraft.core.Direction;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import snownee.kiwi.customization.shape.ShapeGenerator;
import snownee.kiwi.util.VoxelUtil;

public interface AbstractHorizontalShape
extends ShapeGenerator {
    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    default public VoxelShape getShape(BlockState blockState, CollisionContext context) {
        Direction direction = this.getDirection(blockState);
        int index = direction.m_122416_();
        VoxelShape[] shapes = this.shapes();
        VoxelShape shape = shapes[index];
        if (shape != null) return shape;
        VoxelShape[] voxelShapeArray = shapes;
        synchronized (shapes) {
            shape = shapes[index];
            if (shape != null) return shape;
            shapes[index] = shape = VoxelUtil.rotateHorizontal(shapes[Direction.NORTH.m_122416_()], direction);
            // ** MonitorExit[var7_7] (shouldn't be in output)
            return shape;
        }
    }

    public VoxelShape[] shapes();

    public Direction getDirection(BlockState var1);
}

