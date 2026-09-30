/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.foundation.block.connected.CTSpriteShiftEntry
 *  com.simibubi.create.foundation.block.connected.CTType
 *  com.simibubi.create.foundation.block.connected.ConnectedTextureBehaviour
 *  com.simibubi.create.foundation.block.connected.ConnectedTextureBehaviour$CTContext
 *  com.simibubi.create.foundation.block.connected.ConnectedTextureBehaviour$ContextRequirement
 *  net.minecraft.client.renderer.texture.TextureAtlasSprite
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.core.Direction$Axis
 *  net.minecraft.core.Direction$AxisDirection
 *  net.minecraft.world.level.BlockAndTintGetter
 *  net.minecraft.world.level.block.state.BlockState
 *  org.jetbrains.annotations.Nullable
 */
package com.railwayteam.railways.content.palettes.boiler;

import com.railwayteam.railways.content.palettes.boiler.BoilerBlock;
import com.simibubi.create.foundation.block.connected.CTSpriteShiftEntry;
import com.simibubi.create.foundation.block.connected.CTType;
import com.simibubi.create.foundation.block.connected.ConnectedTextureBehaviour;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public class BoilerCTBehaviour
extends ConnectedTextureBehaviour {
    private final CTSpriteShiftEntry shift;

    public BoilerCTBehaviour(CTSpriteShiftEntry shift) {
        this.shift = shift;
    }

    @Nullable
    public CTSpriteShiftEntry getShift(BlockState state, Direction direction, @Nullable TextureAtlasSprite sprite) {
        return this.shift;
    }

    @Nullable
    public CTType getDataType(BlockAndTintGetter world, BlockPos pos, BlockState state, Direction direction) {
        CTSpriteShiftEntry shift = this.getShift(state, direction, null);
        if (shift == null) {
            return null;
        }
        return shift.getType();
    }

    private boolean connectsTo(BlockAndTintGetter reader, BlockPos pos, BlockState state, Direction offset) {
        BlockPos otherPos = pos.m_121955_(offset.m_122436_());
        BlockState other = reader.m_8055_(otherPos);
        if (other.m_60734_() != state.m_60734_()) {
            return false;
        }
        return other.m_61143_(BoilerBlock.HORIZONTAL_AXIS) == state.m_61143_(BoilerBlock.HORIZONTAL_AXIS);
    }

    public ConnectedTextureBehaviour.CTContext buildContext(BlockAndTintGetter reader, BlockPos pos, BlockState state, Direction face, ConnectedTextureBehaviour.ContextRequirement requirement) {
        ConnectedTextureBehaviour.CTContext context = new ConnectedTextureBehaviour.CTContext();
        Direction offset1 = Direction.m_122387_((Direction.Axis)((Direction.Axis)state.m_61143_(BoilerBlock.HORIZONTAL_AXIS)), (Direction.AxisDirection)Direction.AxisDirection.POSITIVE);
        Direction offset2 = Direction.m_122387_((Direction.Axis)((Direction.Axis)state.m_61143_(BoilerBlock.HORIZONTAL_AXIS)), (Direction.AxisDirection)Direction.AxisDirection.NEGATIVE);
        context.right = this.connectsTo(reader, pos, state, offset1);
        context.left = this.connectsTo(reader, pos, state, offset2);
        return context;
    }
}

