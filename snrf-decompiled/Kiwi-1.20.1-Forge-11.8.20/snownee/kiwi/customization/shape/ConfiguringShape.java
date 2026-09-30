/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.phys.shapes.CollisionContext
 *  net.minecraft.world.phys.shapes.VoxelShape
 */
package snownee.kiwi.customization.shape;

import java.util.stream.Stream;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import snownee.kiwi.customization.shape.BakingContext;
import snownee.kiwi.customization.shape.BlockShapeType;
import snownee.kiwi.customization.shape.ShapeGenerator;
import snownee.kiwi.customization.shape.UnbakedShape;

public interface ConfiguringShape
extends ShapeGenerator,
UnbakedShape {
    public void configure(Block var1, BlockShapeType var2);

    @Override
    default public VoxelShape getShape(BlockState blockState, CollisionContext context) {
        throw new UnsupportedOperationException("ConfiguringShape should not be used directly");
    }

    @Override
    default public ShapeGenerator bake(BakingContext context) {
        return this;
    }

    @Override
    default public Stream<UnbakedShape> dependencies() {
        return Stream.empty();
    }
}

