/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.Direction
 *  net.minecraft.core.Direction$Axis
 *  net.minecraft.core.FrontAndTop
 *  net.minecraft.world.item.context.BlockPlaceContext
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.Mirror
 *  net.minecraft.world.level.block.Rotation
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.block.state.StateDefinition$Builder
 *  net.minecraft.world.level.block.state.properties.BlockStateProperties
 *  net.minecraft.world.level.block.state.properties.EnumProperty
 *  net.minecraft.world.level.block.state.properties.Property
 *  org.jetbrains.annotations.Nullable
 */
package snownee.kiwi.customization.block.component;

import net.minecraft.core.Direction;
import net.minecraft.core.FrontAndTop;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.Property;
import org.jetbrains.annotations.Nullable;
import snownee.kiwi.customization.block.KBlockSettings;
import snownee.kiwi.customization.block.component.KBlockComponent;
import snownee.kiwi.customization.block.loader.KBlockComponents;

public record FrontAndTopComponent() implements KBlockComponent
{
    public static final EnumProperty<FrontAndTop> ORIENTATION = BlockStateProperties.f_61375_;
    private static final FrontAndTopComponent INSTANCE = new FrontAndTopComponent();

    public static FrontAndTopComponent getInstance() {
        return INSTANCE;
    }

    @Override
    public KBlockComponent.Type<?> type() {
        return KBlockComponents.FRONT_AND_TOP.getOrCreate();
    }

    @Override
    public void injectProperties(Block block, StateDefinition.Builder<Block, BlockState> builder) {
        builder.m_61104_(new Property[]{ORIENTATION});
    }

    @Override
    public BlockState registerDefaultState(BlockState state) {
        return (BlockState)state.m_61124_(ORIENTATION, (Comparable)FrontAndTop.NORTH_UP);
    }

    @Override
    @Nullable
    public BlockState getStateForPlacement(KBlockSettings settings, BlockState state, BlockPlaceContext context) {
        if (settings.customPlacement) {
            return state;
        }
        Direction front = context.m_43719_();
        Direction top = front.m_122434_() == Direction.Axis.Y ? context.m_8125_() : Direction.UP;
        return (BlockState)state.m_61124_(ORIENTATION, (Comparable)FrontAndTop.m_122622_((Direction)front, (Direction)top));
    }

    @Override
    public Direction getHorizontalFacing(BlockState blockState) {
        FrontAndTop frontAndTop = (FrontAndTop)blockState.m_61143_(ORIENTATION);
        if (frontAndTop.m_122625_().m_122434_().m_122479_()) {
            return frontAndTop.m_122625_();
        }
        return frontAndTop.m_122629_();
    }

    @Override
    public BlockState rotate(BlockState pState, Rotation pRotation) {
        return (BlockState)pState.m_61124_(ORIENTATION, (Comparable)pRotation.m_55948_().m_56530_((FrontAndTop)pState.m_61143_(ORIENTATION)));
    }

    @Override
    public BlockState mirror(BlockState pState, Mirror pMirror) {
        return (BlockState)pState.m_61124_(ORIENTATION, (Comparable)pMirror.m_54842_().m_56530_((FrontAndTop)pState.m_61143_(ORIENTATION)));
    }
}

