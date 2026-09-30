/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.nbt.Tag
 *  net.minecraft.world.Container
 *  net.minecraft.world.SimpleContainer
 *  net.minecraft.world.entity.PathfinderMob
 *  net.minecraft.world.item.ItemStack
 */
package de.markusbordihn.easynpc.entity.easynpc.data;

import de.markusbordihn.easynpc.entity.easynpc.EasyNPC;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.item.ItemStack;

public interface InventoryData<T extends PathfinderMob>
extends EasyNPC<T> {
    public static final String DATA_INVENTORY_TAG = "Inventory";

    public Container getInventory();

    default public void defineSynchedInventoryData() {
    }

    default public void addAdditionalInventoryData(CompoundTag compoundTag) {
        SimpleContainer inventory;
        Container container = this.getInventory();
        if (container instanceof SimpleContainer && !(inventory = (SimpleContainer)container).m_7983_()) {
            compoundTag.m_128365_(DATA_INVENTORY_TAG, (Tag)inventory.m_7927_());
        }
    }

    default public void readAdditionalInventoryData(CompoundTag compoundTag) {
        Container container;
        if (compoundTag.m_128425_(DATA_INVENTORY_TAG, 9) && (container = this.getInventory()) instanceof SimpleContainer) {
            SimpleContainer inventory = (SimpleContainer)container;
            inventory.m_7797_(compoundTag.m_128437_(DATA_INVENTORY_TAG, 10));
        }
    }

    default public ItemStack addToInventory(ItemStack itemStack) {
        Container container = this.getInventory();
        if (container instanceof SimpleContainer) {
            SimpleContainer inventory = (SimpleContainer)container;
            return inventory.m_19173_(itemStack);
        }
        return ItemStack.f_41583_;
    }

    default public boolean canAddToInventory(ItemStack itemStack) {
        Container container = this.getInventory();
        if (container instanceof SimpleContainer) {
            SimpleContainer inventory = (SimpleContainer)container;
            return inventory.m_19183_(itemStack);
        }
        return false;
    }
}

