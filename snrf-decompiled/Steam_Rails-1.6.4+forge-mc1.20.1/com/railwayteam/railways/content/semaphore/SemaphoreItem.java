/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.foundation.placement.IPlacementHelper
 *  com.simibubi.create.foundation.placement.PlacementHelpers
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.InteractionResult
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.BlockItem
 *  net.minecraft.world.item.Item$Properties
 *  net.minecraft.world.item.context.BlockPlaceContext
 *  net.minecraft.world.level.ClipContext
 *  net.minecraft.world.level.ClipContext$Block
 *  net.minecraft.world.level.ClipContext$Fluid
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.phys.BlockHitResult
 *  net.minecraft.world.phys.Vec3
 */
package com.railwayteam.railways.content.semaphore;

import com.railwayteam.railways.content.semaphore.SemaphoreBlock;
import com.railwayteam.railways.util.EntityUtils;
import com.simibubi.create.foundation.placement.IPlacementHelper;
import com.simibubi.create.foundation.placement.PlacementHelpers;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

public class SemaphoreItem
extends BlockItem {
    public SemaphoreItem(Block pBlock, Item.Properties pProperties) {
        super(pBlock, pProperties);
    }

    public InteractionResult m_40576_(BlockPlaceContext pContext) {
        IPlacementHelper placementHelper = PlacementHelpers.get((int)SemaphoreBlock.placementHelperId);
        Level world = pContext.m_43725_();
        Player player = pContext.m_43723_();
        BlockPos pos = pContext.m_8083_();
        if (!pContext.m_7058_()) {
            pos = pos.m_121955_(pContext.m_43719_().m_122424_().m_122436_());
        }
        BlockState state = world.m_8055_(pos);
        double pHitDistance = EntityUtils.getReachDistance(player);
        Vec3 eyePos = player.m_146892_();
        Vec3 viewVec = player.m_20252_(0.0f);
        Vec3 endPos = eyePos.m_82520_(viewVec.f_82479_ * pHitDistance, viewVec.f_82480_ * pHitDistance, viewVec.f_82481_ * pHitDistance);
        BlockHitResult ray = pContext.m_43725_().m_45547_(new ClipContext(eyePos, endPos, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, (Entity)player));
        if (!placementHelper.matchesState(state)) {
            return super.m_40576_(pContext);
        }
        InteractionResult result = placementHelper.getOffset(player, world, state, pos, ray).placeInWorld(world, (BlockItem)this, player, pContext.m_43724_(), ray);
        if (result.m_19077_()) {
            return result;
        }
        return super.m_40576_(pContext);
    }
}

