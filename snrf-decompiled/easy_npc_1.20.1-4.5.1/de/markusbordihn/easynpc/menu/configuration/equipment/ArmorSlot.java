/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.util.Pair
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.Container
 *  net.minecraft.world.entity.EquipmentSlot
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.inventory.InventoryMenu
 *  net.minecraft.world.inventory.Slot
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.enchantment.EnchantmentHelper
 */
package de.markusbordihn.easynpc.menu.configuration.equipment;

import com.mojang.datafixers.util.Pair;
import de.markusbordihn.easynpc.menu.configuration.equipment.EquipmentConfigurationMenu;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.Container;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;

public class ArmorSlot
extends Slot {
    public static final ResourceLocation EMPTY_ARMOR_SLOT_HELMET = new ResourceLocation("easy_npc", "item/empty_armor/empty_armor_slot_helmet");
    public static final ResourceLocation EMPTY_ARMOR_SLOT_CHESTPLATE = new ResourceLocation("easy_npc", "item/empty_armor/empty_armor_slot_chestplate");
    public static final ResourceLocation EMPTY_ARMOR_SLOT_LEGGINGS = new ResourceLocation("easy_npc", "item/empty_armor/empty_armor_slot_leggings");
    public static final ResourceLocation EMPTY_ARMOR_SLOT_BOOTS = new ResourceLocation("easy_npc", "item/empty_armor/empty_armor_slot_boots");
    static final ResourceLocation[] TEXTURE_EMPTY_SLOTS = new ResourceLocation[]{EMPTY_ARMOR_SLOT_BOOTS, EMPTY_ARMOR_SLOT_LEGGINGS, EMPTY_ARMOR_SLOT_CHESTPLATE, EMPTY_ARMOR_SLOT_HELMET};
    private static final EquipmentSlot[] SLOT_IDS = new EquipmentSlot[]{EquipmentSlot.FEET, EquipmentSlot.LEGS, EquipmentSlot.CHEST, EquipmentSlot.HEAD};
    final EquipmentSlot equipmentSlot;
    final EquipmentConfigurationMenu menu;

    public ArmorSlot(EquipmentConfigurationMenu menu, Container container, int index, int x, int y) {
        super(container, index, x, y);
        this.menu = menu;
        this.equipmentSlot = SLOT_IDS[index];
    }

    public void m_5852_(ItemStack itemStack) {
        super.m_5852_(itemStack);
        this.menu.setArmorChanged(this.equipmentSlot, this.getSlotIndex(), itemStack);
    }

    public int m_6641_() {
        return 1;
    }

    public boolean m_5857_(ItemStack itemStack) {
        return this.equipmentSlot == LivingEntity.m_147233_((ItemStack)itemStack);
    }

    public boolean m_8010_(Player player) {
        ItemStack itemStack = this.m_7993_();
        return !itemStack.m_41619_() && (player.m_7500_() || !EnchantmentHelper.m_44920_((ItemStack)itemStack)) && super.m_8010_(player);
    }

    public Pair<ResourceLocation, ResourceLocation> m_7543_() {
        return Pair.of((Object)InventoryMenu.f_39692_, (Object)TEXTURE_EMPTY_SLOTS[this.equipmentSlot.m_20749_()]);
    }
}

