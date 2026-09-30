/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.phys.shapes.VoxelShape
 */
package snownee.kiwi.customization.shape;

import java.util.stream.Stream;
import net.minecraft.world.phys.shapes.VoxelShape;
import snownee.kiwi.customization.shape.BakingContext;
import snownee.kiwi.customization.shape.ShapeGenerator;

public interface UnbakedShape {
    public ShapeGenerator bake(BakingContext var1);

    public Stream<UnbakedShape> dependencies();

    public record Inlined(VoxelShape shape) implements UnbakedShape
    {
        @Override
        public ShapeGenerator bake(BakingContext context) {
            return ShapeGenerator.unit(this.shape);
        }

        @Override
        public Stream<UnbakedShape> dependencies() {
            return Stream.empty();
        }
    }
}

