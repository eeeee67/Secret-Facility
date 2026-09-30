/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.AllBlocks
 *  com.simibubi.create.content.decoration.girder.GirderBlock
 *  com.simibubi.create.content.decoration.girder.GirderEncasedShaftBlock
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.core.Direction$Axis
 *  net.minecraft.util.StringRepresentable
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.block.state.properties.Property
 */
package com.mrh0.createaddition.blocks.connector.base;

import com.simibubi.create.AllBlocks;
import com.simibubi.create.content.decoration.girder.GirderBlock;
import com.simibubi.create.content.decoration.girder.GirderEncasedShaftBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;

public enum ConnectorVariant implements StringRepresentable
{
    Default("default"),
    Girder("girder");

    private String name;

    private ConnectorVariant(String name) {
        this.name = name;
    }

    public String m_7912_() {
        return this.name;
    }

    public static ConnectorVariant test(Level level, BlockPos pos, Direction face) {
        BlockState state = level.m_8055_(pos);
        if (state.m_60713_((Block)AllBlocks.METAL_GIRDER.get())) {
            if (((Boolean)state.m_61143_((Property)GirderBlock.TOP)).booleanValue() && face == Direction.UP) {
                return Default;
            }
            if (((Boolean)state.m_61143_((Property)GirderBlock.BOTTOM)).booleanValue() && face == Direction.DOWN) {
                return Default;
            }
            if (((Boolean)state.m_61143_((Property)GirderBlock.X)).booleanValue() && face.m_122434_() == Direction.Axis.X) {
                return Default;
            }
            if (((Boolean)state.m_61143_((Property)GirderBlock.Z)).booleanValue() && face.m_122434_() == Direction.Axis.Z) {
                return Default;
            }
            return Girder;
        }
        if (state.m_60713_((Block)AllBlocks.METAL_GIRDER_ENCASED_SHAFT.get())) {
            if (!((Boolean)state.m_61143_((Property)GirderEncasedShaftBlock.TOP)).booleanValue() && face == Direction.UP) {
                return Girder;
            }
            if (!((Boolean)state.m_61143_((Property)GirderEncasedShaftBlock.BOTTOM)).booleanValue() && face == Direction.DOWN) {
                return Girder;
            }
            return Default;
        }
        return Default;
    }
}

