/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.item.ItemStack
 *  net.minecraftforge.items.IItemHandler
 */
package snownee.kiwi.util;

import net.minecraft.world.item.ItemStack;
import net.minecraftforge.items.IItemHandler;

public class InventoryUtil {
    private InventoryUtil() {
    }

    public static boolean consumeItemStack(IItemHandler itemHandler, ItemStack stack, boolean simulated) {
        if (stack.m_41619_()) {
            return true;
        }
        stack = stack.m_41777_();
        for (int i = 0; i < itemHandler.getSlots(); ++i) {
            ItemStack extracted;
            if (!ItemStack.m_41656_((ItemStack)stack, (ItemStack)itemHandler.getStackInSlot(i)) || (extracted = itemHandler.extractItem(i, stack.m_41613_(), true)).m_41613_() != stack.m_41613_()) continue;
            if (!simulated) {
                itemHandler.extractItem(i, stack.m_41613_(), false);
                stack.m_41774_(extracted.m_41613_());
            }
            return true;
        }
        return false;
    }
}

