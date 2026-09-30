/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.LevelReader
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.SupportType
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.block.state.properties.DirectionProperty
 *  net.minecraft.world.level.block.state.properties.Property
 */
package snownee.kiwi.customization.block.behavior;

import com.google.common.collect.Maps;
import java.util.List;
import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SupportType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.properties.Property;

public interface CanSurviveHandler {
    public boolean isSensitiveSide(BlockState var1, Direction var2);

    public boolean canSurvive(BlockState var1, LevelReader var2, BlockPos var3);

    public static CanSurviveHandler checkFloor() {
        return Impls.CHECK_FLOOR;
    }

    public static CanSurviveHandler checkCeiling() {
        return Impls.CHECK_CEILING;
    }

    public static CanSurviveHandler checkFace(DirectionProperty property) {
        return Impls.CHECK_FACE.computeIfAbsent(property, key -> new CanSurviveHandler((DirectionProperty)key){
            final /* synthetic */ DirectionProperty val$key;
            {
                this.val$key = directionProperty;
            }

            @Override
            public boolean isSensitiveSide(BlockState state, Direction side) {
                return side == ((Direction)state.m_61143_((Property)this.val$key)).m_122424_();
            }

            @Override
            public boolean canSurvive(BlockState state, LevelReader world, BlockPos pos) {
                Direction direction = (Direction)state.m_61143_((Property)this.val$key);
                BlockPos neighbor = pos.m_121945_(direction);
                return world.m_8055_(neighbor).m_60659_((BlockGetter)world, neighbor, direction.m_122424_(), SupportType.RIGID);
            }
        });
    }

    public static Compound any(List<CanSurviveHandler> handlers) {
        return new Compound(true, handlers);
    }

    public static Compound all(List<CanSurviveHandler> handlers) {
        return new Compound(false, handlers);
    }

    public static final class Impls {
        private static final CanSurviveHandler CHECK_FLOOR = new CanSurviveHandler(){

            @Override
            public boolean isSensitiveSide(BlockState state, Direction side) {
                return side == Direction.DOWN;
            }

            @Override
            public boolean canSurvive(BlockState state, LevelReader world, BlockPos pos) {
                return Block.m_49936_((BlockGetter)world, (BlockPos)pos.m_7495_());
            }
        };
        private static final CanSurviveHandler CHECK_CEILING = new CanSurviveHandler(){

            @Override
            public boolean isSensitiveSide(BlockState state, Direction side) {
                return side == Direction.UP;
            }

            @Override
            public boolean canSurvive(BlockState state, LevelReader world, BlockPos pos) {
                pos = pos.m_7494_();
                return world.m_8055_(pos).m_60659_((BlockGetter)world, pos, Direction.DOWN, SupportType.RIGID);
            }
        };
        private static final Map<DirectionProperty, CanSurviveHandler> CHECK_FACE = Maps.newHashMap();

        private Impls() {
        }
    }

    public record Compound(boolean any, List<CanSurviveHandler> handlers) implements CanSurviveHandler
    {
        @Override
        public boolean isSensitiveSide(BlockState state, Direction side) {
            for (CanSurviveHandler handler : this.handlers) {
                if (!handler.isSensitiveSide(state, side)) continue;
                return true;
            }
            return false;
        }

        @Override
        public boolean canSurvive(BlockState state, LevelReader world, BlockPos pos) {
            for (CanSurviveHandler handler : this.handlers) {
                if (handler.canSurvive(state, world, pos) != this.any) continue;
                return this.any;
            }
            return !this.any;
        }
    }
}

