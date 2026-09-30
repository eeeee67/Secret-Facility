/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.api.connectivity.ConnectivityHandler
 *  com.simibubi.create.foundation.block.connected.CTSpriteShiftEntry
 *  com.simibubi.create.foundation.block.connected.ConnectedTextureBehaviour$Base
 *  net.minecraft.client.renderer.texture.TextureAtlasSprite
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.core.Direction$Axis
 *  net.minecraft.core.Direction$AxisDirection
 *  net.minecraft.world.item.DyeColor
 *  net.minecraft.world.level.BlockAndTintGetter
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.block.state.BlockState
 *  org.jetbrains.annotations.Nullable
 */
package com.github.talrey.createdeco.connected;

import com.github.talrey.createdeco.blocks.ShippingContainerBlock;
import com.github.talrey.createdeco.connected.SpriteShifts;
import com.simibubi.create.api.connectivity.ConnectivityHandler;
import com.simibubi.create.foundation.block.connected.CTSpriteShiftEntry;
import com.simibubi.create.foundation.block.connected.ConnectedTextureBehaviour;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public class ShippingContainerCTBehavior
extends ConnectedTextureBehaviour.Base {
    public CTSpriteShiftEntry getShift(BlockState state, Direction direction, @Nullable TextureAtlasSprite sprite) {
        Direction.Axis vaultBlockAxis = ShippingContainerBlock.getVaultBlockAxis(state);
        boolean small = !ShippingContainerBlock.isLarge(state);
        DyeColor color = ShippingContainerBlock.getColor(state);
        if (vaultBlockAxis == null) {
            return null;
        }
        if (direction.m_122434_() == vaultBlockAxis) {
            return (CTSpriteShiftEntry)SpriteShifts.VAULT_FRONT.get(color).get(small);
        }
        if (direction == Direction.UP) {
            return (CTSpriteShiftEntry)SpriteShifts.VAULT_TOP.get(color).get(small);
        }
        if (direction == Direction.DOWN) {
            return (CTSpriteShiftEntry)SpriteShifts.VAULT_BOTTOM.get(color).get(small);
        }
        return (CTSpriteShiftEntry)SpriteShifts.VAULT_SIDE.get(color).get(small);
    }

    protected Direction getUpDirection(BlockAndTintGetter reader, BlockPos pos, BlockState state, Direction face) {
        boolean alongX;
        Direction.Axis vaultBlockAxis = ShippingContainerBlock.getVaultBlockAxis(state);
        boolean bl = alongX = vaultBlockAxis == Direction.Axis.X;
        if (face.m_122434_().m_122478_() && alongX) {
            return super.getUpDirection(reader, pos, state, face).m_122427_();
        }
        if (face.m_122434_() == vaultBlockAxis || face.m_122434_().m_122478_()) {
            return super.getUpDirection(reader, pos, state, face);
        }
        return Direction.m_122387_((Direction.Axis)vaultBlockAxis, (Direction.AxisDirection)(alongX ? Direction.AxisDirection.POSITIVE : Direction.AxisDirection.NEGATIVE));
    }

    protected Direction getRightDirection(BlockAndTintGetter reader, BlockPos pos, BlockState state, Direction face) {
        Direction.Axis vaultBlockAxis = ShippingContainerBlock.getVaultBlockAxis(state);
        if (face.m_122434_().m_122478_() && vaultBlockAxis == Direction.Axis.X) {
            return super.getRightDirection(reader, pos, state, face).m_122427_();
        }
        if (face.m_122434_() == vaultBlockAxis || face.m_122434_().m_122478_()) {
            return super.getRightDirection(reader, pos, state, face);
        }
        return Direction.m_122387_((Direction.Axis)Direction.Axis.Y, (Direction.AxisDirection)face.m_122421_());
    }

    public boolean buildContextForOccludedDirections() {
        return super.buildContextForOccludedDirections();
    }

    public boolean connectsTo(BlockState state, BlockState other, BlockAndTintGetter reader, BlockPos pos, BlockPos otherPos, Direction face) {
        return state == other && ConnectivityHandler.isConnected((BlockGetter)reader, (BlockPos)pos, (BlockPos)otherPos);
    }
}

