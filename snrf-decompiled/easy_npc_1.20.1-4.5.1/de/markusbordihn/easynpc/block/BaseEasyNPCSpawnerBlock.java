/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.InteractionResult
 *  net.minecraft.world.MenuProvider
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.block.BaseEntityBlock
 *  net.minecraft.world.level.block.RenderShape
 *  net.minecraft.world.level.block.entity.BlockEntity
 *  net.minecraft.world.level.block.state.BlockBehaviour$Properties
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.phys.BlockHitResult
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package de.markusbordihn.easynpc.block;

import de.markusbordihn.easynpc.block.entity.BaseEasyNPCSpawnerBlockEntity;
import java.util.UUID;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class BaseEasyNPCSpawnerBlock
extends BaseEntityBlock {
    public static final String NAME = "easy_npc_spawner";
    protected static final Logger log = LogManager.getLogger((String)"Easy NPC");

    public BaseEasyNPCSpawnerBlock(BlockBehaviour.Properties properties) {
        super(properties);
    }

    public BlockEntity m_142194_(BlockPos blockPos, BlockState blockState) {
        return new BaseEasyNPCSpawnerBlockEntity(null, blockPos, blockState);
    }

    protected void openMenu(Level level, BlockPos blockPos, Player player) {
        BlockEntity blockEntity = level.m_7702_(blockPos);
        if (blockEntity instanceof BaseEasyNPCSpawnerBlockEntity) {
            BaseEasyNPCSpawnerBlockEntity baseEasyNPCSpawnerBlockEntity = (BaseEasyNPCSpawnerBlockEntity)blockEntity;
            player.m_5893_((MenuProvider)baseEasyNPCSpawnerBlockEntity);
        }
    }

    public void m_6402_(Level level, BlockPos blockPos, BlockState blockState, LivingEntity livingEntity, ItemStack itemStack) {
        BlockEntity blockEntity = level.m_7702_(blockPos);
        if (blockEntity instanceof BaseEasyNPCSpawnerBlockEntity) {
            BaseEasyNPCSpawnerBlockEntity blockEntityInstance = (BaseEasyNPCSpawnerBlockEntity)blockEntity;
            if (livingEntity != null) {
                blockEntityInstance.setSpawnerUUID(UUID.randomUUID());
                blockEntityInstance.setOwner(livingEntity);
                log.debug("Registered new NPC spawner with UUID {} for owner {} at {}", (Object)blockEntityInstance.getSpawnerUUID(), (Object)blockEntityInstance.getOwner(), (Object)blockPos);
            }
        }
    }

    public InteractionResult m_6227_(BlockState blockState, Level level, BlockPos blockPos, Player player, InteractionHand interactionHand, BlockHitResult blockHitResult) {
        if (level.f_46443_) {
            return InteractionResult.SUCCESS;
        }
        this.openMenu(level, blockPos, player);
        return InteractionResult.CONSUME;
    }

    public RenderShape m_7514_(BlockState blockstate) {
        return RenderShape.MODEL;
    }
}

