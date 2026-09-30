/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.BlockPos$MutableBlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.nbt.Tag
 *  net.minecraft.network.chat.Component
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.InteractionResult
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.Item$Properties
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.TooltipFlag
 *  net.minecraft.world.item.context.UseOnContext
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.phys.AABB
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package de.markusbordihn.easynpc.item.configuration;

import de.markusbordihn.easynpc.entity.easynpc.EasyNPC;
import java.util.List;
import java.util.UUID;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class EasyNPCPresetItem
extends Item {
    public static final String NAME = "easy_npc_preset";
    public static final String PRESET_TAG = "Preset";
    public static final String ENTITY_TYPE_TAG = "EntityType";
    public static final String SPAWNER_UUID_TAG = "SpawnerUUID";
    protected static final Logger log = LogManager.getLogger((String)"Easy NPC");
    private static final String FALL_DISTANCE_TAG = "FallDistance";
    private static final String FIRE_TAG = "Fire";
    private static final String MOTION_TAG = "Motion";
    private static final String ON_GROUND_TAG = "OnGround";
    private static final String CUSTOM_NAME_TAG = "CustomName";
    private static final String TEXT_TAG = "text";

    public EasyNPCPresetItem(Item.Properties properties) {
        super(properties);
    }

    public static boolean hasPreset(ItemStack itemStack) {
        CompoundTag compoundTag = itemStack.m_41784_();
        return compoundTag.m_128441_(PRESET_TAG) && !compoundTag.m_128469_(PRESET_TAG).m_128456_();
    }

    public static CompoundTag getPreset(ItemStack itemStack) {
        CompoundTag compoundTag = itemStack.m_41784_();
        return compoundTag.m_128469_(PRESET_TAG);
    }

    public static void savePreset(ItemStack itemStack, ResourceLocation entityType, CompoundTag presetData) {
        CompoundTag compoundTag = itemStack.m_41784_();
        compoundTag.m_128359_(ENTITY_TYPE_TAG, entityType.toString());
        compoundTag.m_128365_(PRESET_TAG, (Tag)presetData);
        if (compoundTag.m_128441_(FIRE_TAG)) {
            compoundTag.m_128473_(FIRE_TAG);
        }
        if (compoundTag.m_128441_(FALL_DISTANCE_TAG)) {
            compoundTag.m_128473_(FALL_DISTANCE_TAG);
        }
        if (compoundTag.m_128441_(MOTION_TAG)) {
            compoundTag.m_128473_(MOTION_TAG);
        }
        if (compoundTag.m_128441_(ON_GROUND_TAG)) {
            compoundTag.m_128473_(ON_GROUND_TAG);
        }
    }

    public static String getCustomName(ItemStack itemStack) {
        CompoundTag customNameTag;
        CompoundTag compoundTag = EasyNPCPresetItem.getPreset(itemStack);
        if (compoundTag.m_128441_(CUSTOM_NAME_TAG) && (customNameTag = compoundTag.m_128469_(CUSTOM_NAME_TAG)).m_128441_(TEXT_TAG)) {
            return customNameTag.m_128461_(TEXT_TAG);
        }
        return null;
    }

    public static boolean hasEntityType(ItemStack itemStack) {
        CompoundTag compoundTag = itemStack.m_41784_();
        return compoundTag.m_128441_(ENTITY_TYPE_TAG) && !compoundTag.m_128461_(ENTITY_TYPE_TAG).isEmpty();
    }

    public static EntityType<?> getEntityType(ItemStack itemStack) {
        CompoundTag compoundTag = itemStack.m_41784_();
        if (compoundTag.m_128441_(ENTITY_TYPE_TAG)) {
            return EntityType.m_20632_((String)compoundTag.m_128461_(ENTITY_TYPE_TAG)).orElse(null);
        }
        return null;
    }

    public static boolean hasSpawnerUUID(ItemStack itemStack) {
        CompoundTag compoundTag = itemStack.m_41784_();
        return compoundTag.m_128441_(SPAWNER_UUID_TAG) && compoundTag.m_128342_(SPAWNER_UUID_TAG) != null;
    }

    public static void setSpawnerUUID(ItemStack itemStack, UUID uuid) {
        CompoundTag compoundTag = itemStack.m_41784_();
        if (uuid != null) {
            compoundTag.m_128362_(SPAWNER_UUID_TAG, uuid);
        } else {
            compoundTag.m_128473_(SPAWNER_UUID_TAG);
        }
    }

    public static UUID getSpawnerUUID(ItemStack itemStack) {
        CompoundTag compoundTag = itemStack.m_41784_();
        if (compoundTag.m_128441_(SPAWNER_UUID_TAG)) {
            return compoundTag.m_128342_(SPAWNER_UUID_TAG);
        }
        return null;
    }

    public static boolean spawnAtPosition(BlockPos blockPos, ItemStack itemStack, Level level) {
        if (level.f_46443_ || !EasyNPCPresetItem.hasPreset(itemStack) || !EasyNPCPresetItem.hasEntityType(itemStack)) {
            return false;
        }
        CompoundTag entityPreset = EasyNPCPresetItem.getPreset(itemStack);
        EntityType<?> entityType = EasyNPCPresetItem.getEntityType(itemStack);
        if (entityType == null) {
            log.error("No valid entity type found in {}!", (Object)itemStack);
            return false;
        }
        Entity entity = entityType.m_20615_(level);
        if (entityPreset.m_128441_("UUID")) {
            entityPreset.m_128473_("UUID");
        }
        entity.m_20258_(entityPreset);
        if (EasyNPCPresetItem.hasSpawnerUUID(itemStack) && entity instanceof EasyNPC) {
            EasyNPC easyNPC = (EasyNPC)entity;
            easyNPC.getEasyNPCSpawnerData().setSpawnerUUID(EasyNPCPresetItem.getSpawnerUUID(itemStack));
        }
        entity.m_6027_((double)((float)blockPos.m_123341_() + 0.5f), (double)blockPos.m_123342_(), (double)((float)blockPos.m_123343_() + 0.5f));
        if (level.m_7967_(entity)) {
            log.debug("Spawned {} at {} with {} in {}", entityType, (Object)blockPos, (Object)entityPreset, (Object)level);
            return true;
        }
        return false;
    }

    public InteractionResult m_6225_(UseOnContext context) {
        Level level = context.m_43725_();
        if (level.f_46443_) {
            return InteractionResult.SUCCESS;
        }
        ItemStack itemStack = context.m_43722_();
        if (itemStack.m_41619_() || !EasyNPCPresetItem.hasPreset(itemStack) || !EasyNPCPresetItem.hasEntityType(itemStack)) {
            log.warn("No valid preset found in {}!", (Object)itemStack);
            return InteractionResult.FAIL;
        }
        Iterable possibleSpawnPositions = BlockPos.m_121935_((BlockPos)context.m_8083_(), (int)4, (Direction)Direction.NORTH, (Direction)Direction.EAST);
        for (BlockPos.MutableBlockPos blockPos : possibleSpawnPositions) {
            AABB aabb = new AABB((BlockPos)blockPos).m_82400_(0.1);
            BlockPos targetBlockPos = new BlockPos(blockPos.m_123341_(), blockPos.m_123342_() + 1, blockPos.m_123343_());
            if (!level.m_8055_(targetBlockPos.m_7494_()).m_60795_() || !level.m_45976_(Entity.class, aabb).isEmpty() || !EasyNPCPresetItem.spawnAtPosition(targetBlockPos, itemStack, level)) continue;
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.PASS;
    }

    public boolean m_6777_(BlockState blockState, Level level, BlockPos blockPos, Player player) {
        return false;
    }

    public void m_7373_(ItemStack itemStack, Level level, List<Component> tooltipList, TooltipFlag tooltipFlag) {
        EntityType<?> entityType;
        if (EasyNPCPresetItem.hasPreset(itemStack) && (entityType = EasyNPCPresetItem.getEntityType(itemStack)) != null) {
            tooltipList.add((Component)Component.m_237115_((String)"text.easy_npc.item.easy_npc_preset"));
            String customName = EasyNPCPresetItem.getCustomName(itemStack);
            if (customName != null) {
                tooltipList.add((Component)Component.m_237110_((String)"text.easy_npc.item.easy_npc_preset.custom_name", (Object[])new Object[]{customName}));
            }
            tooltipList.add((Component)Component.m_237110_((String)"text.easy_npc.item.easy_npc_preset.entity_type", (Object[])new Object[]{entityType.m_20676_()}));
        }
    }
}

