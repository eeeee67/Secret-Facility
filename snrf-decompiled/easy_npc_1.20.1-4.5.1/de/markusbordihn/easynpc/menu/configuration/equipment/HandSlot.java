/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.util.Pair
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.Container
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.entity.EquipmentSlot
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.inventory.InventoryMenu
 *  net.minecraft.world.inventory.Slot
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.enchantment.EnchantmentHelper
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package de.markusbordihn.easynpc.menu.configuration.equipment;

import com.mojang.datafixers.util.Pair;
import de.markusbordihn.easynpc.menu.configuration.equipment.EquipmentConfigurationMenu;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.Container;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class HandSlot
extends Slot {
    public static final ResourceLocation EMPTY_ARMOR_SLOT_WEAPON = new ResourceLocation("easy_npc", "item/empty_armor/empty_armor_slot_weapon");
    public static final ResourceLocation EMPTY_ARMOR_SLOT_SHIELD = new ResourceLocation("easy_npc", "item/empty_armor/empty_armor_slot_shield");
    protected static final Logger log = LogManager.getLogger((String)"Easy NPC");
    static final ResourceLocation[] TEXTURE_EMPTY_SLOTS = new ResourceLocation[]{EMPTY_ARMOR_SLOT_WEAPON, EMPTY_ARMOR_SLOT_SHIELD};
    private static final EquipmentSlot[] SLOT_IDS = new EquipmentSlot[]{EquipmentSlot.MAINHAND, EquipmentSlot.OFFHAND};
    final EquipmentSlot equipmentSlot;
    final EquipmentConfigurationMenu menu;

    public HandSlot(EquipmentConfigurationMenu menu, Container container, int index, int x, int y) {
        super(container, index, x, y);
        this.menu = menu;
        this.equipmentSlot = SLOT_IDS[index];
    }

    public EquipmentSlot getEquipmentSlot() {
        return this.equipmentSlot;
    }

    public void m_5852_(ItemStack itemStack) {
        super.m_5852_(itemStack);
        this.menu.setHandChanged(this.getSlotIndex() == 0 ? InteractionHand.MAIN_HAND : InteractionHand.OFF_HAND, itemStack);
    }

    public boolean m_5857_(ItemStack itemStack) {
        return itemStack != null && !itemStack.m_41619_() && this.equipmentSlot == LivingEntity.m_147233_((ItemStack)itemStack);
    }

    public boolean m_8010_(Player player) {
        ItemStack itemStack = this.m_7993_();
        return !itemStack.m_41619_() && (player.m_7500_() || !EnchantmentHelper.m_44920_((ItemStack)itemStack)) && super.m_8010_(player);
    }

    public Pair<ResourceLocation, ResourceLocation> m_7543_() {
        return Pair.of((Object)InventoryMenu.f_39692_, (Object)TEXTURE_EMPTY_SLOTS[this.equipmentSlot.m_20749_()]);
    }
}

