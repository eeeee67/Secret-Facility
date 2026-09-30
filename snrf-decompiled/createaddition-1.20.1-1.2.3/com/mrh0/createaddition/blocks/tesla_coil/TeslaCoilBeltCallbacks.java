/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.kinetics.belt.behaviour.BeltProcessingBehaviour$ProcessingResult
 *  com.simibubi.create.content.kinetics.belt.behaviour.TransportedItemStackHandlerBehaviour
 *  com.simibubi.create.content.kinetics.belt.transport.TransportedItemStack
 *  net.minecraft.core.Direction
 *  net.minecraft.world.level.block.state.properties.Property
 */
package com.mrh0.createaddition.blocks.tesla_coil;

import com.mrh0.createaddition.blocks.tesla_coil.TeslaCoilBlock;
import com.mrh0.createaddition.blocks.tesla_coil.TeslaCoilBlockEntity;
import com.simibubi.create.content.kinetics.belt.behaviour.BeltProcessingBehaviour;
import com.simibubi.create.content.kinetics.belt.behaviour.TransportedItemStackHandlerBehaviour;
import com.simibubi.create.content.kinetics.belt.transport.TransportedItemStack;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.state.properties.Property;

public class TeslaCoilBeltCallbacks {
    public static BeltProcessingBehaviour.ProcessingResult onItemReceived(TransportedItemStack transported, TransportedItemStackHandlerBehaviour handler, TeslaCoilBlockEntity te) {
        if (te.m_58900_().m_61143_((Property)TeslaCoilBlock.FACING) == Direction.UP) {
            return BeltProcessingBehaviour.ProcessingResult.HOLD;
        }
        return BeltProcessingBehaviour.ProcessingResult.PASS;
    }

    public static BeltProcessingBehaviour.ProcessingResult whenItemHeld(TransportedItemStack transported, TransportedItemStackHandlerBehaviour handler, TeslaCoilBlockEntity te) {
        return te.onCharge(transported, handler);
    }
}

