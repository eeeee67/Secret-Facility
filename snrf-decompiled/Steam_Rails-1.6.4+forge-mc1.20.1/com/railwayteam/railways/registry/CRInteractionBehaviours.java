/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.AllInteractionBehaviours
 *  com.simibubi.create.content.contraptions.behaviour.MovingInteractionBehaviour
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.Blocks
 */
package com.railwayteam.railways.registry;

import com.railwayteam.railways.content.moving_bes.GuiBlockMovingInteractionBehaviour;
import com.simibubi.create.AllInteractionBehaviours;
import com.simibubi.create.content.contraptions.behaviour.MovingInteractionBehaviour;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

public class CRInteractionBehaviours {
    public static void register() {
        CRInteractionBehaviours.add(Blocks.f_50621_, (MovingInteractionBehaviour)new GuiBlockMovingInteractionBehaviour());
        CRInteractionBehaviours.add(Blocks.f_50091_, (MovingInteractionBehaviour)new GuiBlockMovingInteractionBehaviour());
        CRInteractionBehaviours.add(Blocks.f_50623_, (MovingInteractionBehaviour)new GuiBlockMovingInteractionBehaviour());
        CRInteractionBehaviours.add(Blocks.f_50617_, (MovingInteractionBehaviour)new GuiBlockMovingInteractionBehaviour());
        CRInteractionBehaviours.add(Blocks.f_50625_, (MovingInteractionBehaviour)new GuiBlockMovingInteractionBehaviour());
        CRInteractionBehaviours.add(Blocks.f_50679_, (MovingInteractionBehaviour)new GuiBlockMovingInteractionBehaviour());
    }

    private static void add(Block block, MovingInteractionBehaviour behaviour) {
        AllInteractionBehaviours.registerBehaviour((Block)block, (MovingInteractionBehaviour)behaviour);
    }

    private static void add(ResourceLocation block, MovingInteractionBehaviour behaviour) {
        AllInteractionBehaviours.registerBehaviour((ResourceLocation)block, (MovingInteractionBehaviour)behaviour);
    }
}

