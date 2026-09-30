/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.AllItems
 *  com.simibubi.create.AllSoundEvents
 *  com.simibubi.create.content.contraptions.AbstractContraptionEntity
 *  com.simibubi.create.content.contraptions.actors.trainControls.ControlsInteractionBehaviour
 *  com.simibubi.create.content.trains.entity.CarriageContraptionEntity
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Position
 *  net.minecraft.core.Vec3i
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.phys.Vec3
 */
package com.railwayteam.railways.content.handcar;

import com.railwayteam.railways.content.coupling.TrainUtils;
import com.railwayteam.railways.registry.CRBlocks;
import com.railwayteam.railways.util.AdventureUtils;
import com.simibubi.create.AllItems;
import com.simibubi.create.AllSoundEvents;
import com.simibubi.create.content.contraptions.AbstractContraptionEntity;
import com.simibubi.create.content.contraptions.actors.trainControls.ControlsInteractionBehaviour;
import com.simibubi.create.content.trains.entity.CarriageContraptionEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Position;
import net.minecraft.core.Vec3i;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;

public class HandcarControlsInteractionBehaviour
extends ControlsInteractionBehaviour {
    public boolean handlePlayerInteraction(Player player, InteractionHand activeHand, BlockPos localPos, AbstractContraptionEntity contraptionEntity) {
        if (!AdventureUtils.isAdventure(player) && AllItems.WRENCH.isIn(player.m_21120_(activeHand)) && contraptionEntity instanceof CarriageContraptionEntity) {
            CarriageContraptionEntity cce = (CarriageContraptionEntity)contraptionEntity;
            if (player.f_19853_.f_46443_) {
                return true;
            }
            ItemStack stack = CRBlocks.HANDCAR.asStack();
            if (!player.m_7500_()) {
                player.m_150109_().m_150079_(stack);
            }
            AllSoundEvents.WRENCH_REMOVE.playOnServer(player.f_19853_, (Vec3i)BlockPos.m_274446_((Position)cce.toGlobalVector(Vec3.m_82512_((Vec3i)localPos), 0.5f)), 1.0f, player.m_217043_().m_188501_() * 0.5f + 0.5f);
            TrainUtils.discardTrain(cce.getCarriage().train);
            return true;
        }
        return super.handlePlayerInteraction(player, activeHand, localPos, contraptionEntity);
    }
}

