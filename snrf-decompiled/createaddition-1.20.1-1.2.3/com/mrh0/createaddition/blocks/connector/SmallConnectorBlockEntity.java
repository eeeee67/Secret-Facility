/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.world.level.block.entity.BlockEntityType
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.block.state.properties.Property
 *  net.minecraft.world.phys.Vec3
 */
package com.mrh0.createaddition.blocks.connector;

import com.mrh0.createaddition.blocks.connector.ConnectorType;
import com.mrh0.createaddition.blocks.connector.base.AbstractConnectorBlock;
import com.mrh0.createaddition.blocks.connector.base.AbstractConnectorBlockEntity;
import com.mrh0.createaddition.config.Config;
import com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.phys.Vec3;

public class SmallConnectorBlockEntity
extends AbstractConnectorBlockEntity {
    private static final float OFFSET_HEIGHT = 3.0f;
    public static final Vec3 OFFSET_DOWN = new Vec3(0.0, -0.1875, 0.0);
    public static final Vec3 OFFSET_UP = new Vec3(0.0, 0.1875, 0.0);
    public static final Vec3 OFFSET_NORTH = new Vec3(0.0, 0.0, -0.1875);
    public static final Vec3 OFFSET_WEST = new Vec3(-0.1875, 0.0, 0.0);
    public static final Vec3 OFFSET_SOUTH = new Vec3(0.0, 0.0, 0.1875);
    public static final Vec3 OFFSET_EAST = new Vec3(0.1875, 0.0, 0.0);

    public SmallConnectorBlockEntity(BlockEntityType<?> blockEntityTypeIn, BlockPos pos, BlockState state) {
        super(blockEntityTypeIn, pos, state);
    }

    public void addBehaviours(List<BlockEntityBehaviour> list) {
    }

    @Override
    public int getMaxIn() {
        return (Integer)Config.SMALL_CONNECTOR_MAX_INPUT.get();
    }

    @Override
    public int getMaxOut() {
        return (Integer)Config.SMALL_CONNECTOR_MAX_OUTPUT.get();
    }

    @Override
    public int getNodeCount() {
        return 4;
    }

    @Override
    public Vec3 getNodeOffset(int node) {
        return switch ((Direction)this.m_58900_().m_61143_((Property)AbstractConnectorBlock.FACING)) {
            default -> throw new IncompatibleClassChangeError();
            case Direction.DOWN -> OFFSET_DOWN;
            case Direction.UP -> OFFSET_UP;
            case Direction.NORTH -> OFFSET_NORTH;
            case Direction.WEST -> OFFSET_WEST;
            case Direction.SOUTH -> OFFSET_SOUTH;
            case Direction.EAST -> OFFSET_EAST;
        };
    }

    @Override
    public ConnectorType getConnectorType() {
        return ConnectorType.Small;
    }

    @Override
    public int getMaxWireLength() {
        return (Integer)Config.SMALL_CONNECTOR_MAX_LENGTH.get();
    }
}

