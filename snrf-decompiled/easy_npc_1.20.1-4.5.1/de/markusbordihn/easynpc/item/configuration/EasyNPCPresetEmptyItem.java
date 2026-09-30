/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.registries.BuiltInRegistries
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.network.chat.Component
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.InteractionResult
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.Item$Properties
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.TooltipFlag
 *  net.minecraft.world.level.ItemLike
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.block.state.BlockState
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package de.markusbordihn.easynpc.item.configuration;

import de.markusbordihn.easynpc.entity.easynpc.EasyNPC;
import de.markusbordihn.easynpc.entity.easynpc.data.PresetData;
import de.markusbordihn.easynpc.item.configuration.EasyNPCPresetItem;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class EasyNPCPresetEmptyItem
extends Item {
    public static final String NAME = "easy_npc_preset_empty";
    protected static final Logger log = LogManager.getLogger((String)"Easy NPC");

    public EasyNPCPresetEmptyItem(Item.Properties properties) {
        super(properties);
    }

    public InteractionResult m_6880_(ItemStack itemStack, Player player, LivingEntity livingEntity, InteractionHand hand) {
        if (livingEntity instanceof Player) {
            return InteractionResult.FAIL;
        }
        Level level = livingEntity.m_9236_();
        if (livingEntity instanceof EasyNPC) {
            EasyNPC easyNPC = (EasyNPC)livingEntity;
            if (level.f_46443_) {
                return InteractionResult.SUCCESS;
            }
            Item item = BuiltInRegistries.f_257033_.m_6612_(new ResourceLocation("easy_npc", "easy_npc_preset")).orElse(null);
            if (item == null) {
                log.error("Can't find item for storing preset {}", (Object)"easy_npc_preset");
                return InteractionResult.FAIL;
            }
            PresetData presetData = easyNPC.getEasyNPCPresetData();
            if (presetData == null) {
                log.error("Can't export preset data from {}", (Object)easyNPC);
                return InteractionResult.FAIL;
            }
            CompoundTag compoundTag = presetData.exportPresetData();
            EntityType entityType = livingEntity.m_6095_();
            ResourceLocation entityTypeRegistryName = EntityType.m_20613_((EntityType)entityType);
            ItemStack presetItemStack = new ItemStack((ItemLike)item);
            EasyNPCPresetItem.savePreset(presetItemStack, entityTypeRegistryName, compoundTag);
            log.info("Captured NPC preset from {} with {} to {}", (Object)easyNPC, (Object)compoundTag, (Object)presetItemStack);
            if (!player.m_150109_().m_36054_(presetItemStack)) {
                player.m_36176_(presetItemStack, false);
            }
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.m_19078_((boolean)level.f_46443_);
    }

    public boolean m_6777_(BlockState blockState, Level level, BlockPos blockPos, Player player) {
        return false;
    }

    public void m_7373_(ItemStack itemStack, Level level, List<Component> tooltipList, TooltipFlag tooltipFlag) {
        tooltipList.add((Component)Component.m_237115_((String)"text.easy_npc.item.easy_npc_preset_empty"));
    }
}

