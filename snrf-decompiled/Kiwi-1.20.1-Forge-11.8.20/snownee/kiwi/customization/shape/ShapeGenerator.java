/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.phys.shapes.CollisionContext
 *  net.minecraft.world.phys.shapes.VoxelShape
 */
package snownee.kiwi.customization.shape;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public interface ShapeGenerator {
    public VoxelShape getShape(BlockState var1, CollisionContext var2);

    public static ShapeGenerator unit(VoxelShape shape) {
        return new Unit(shape);
    }

    public record Unit(VoxelShape shape) implements ShapeGenerator
    {
        public static VoxelShape unboxOrThrow(ShapeGenerator unit) {
            if (unit instanceof Unit) {
                return ((Unit)unit).shape;
            }
            throw new IllegalArgumentException("Not a unit shape");
        }

        @Override
        public VoxelShape getShape(BlockState blockState, CollisionContext context) {
            return this.shape;
        }
    }
}

