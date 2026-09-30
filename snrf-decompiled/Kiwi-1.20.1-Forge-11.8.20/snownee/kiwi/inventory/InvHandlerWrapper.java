/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.Container
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.ItemStack
 *  net.minecraftforge.items.IItemHandlerModifiable
 */
package snownee.kiwi.inventory;

import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.items.IItemHandlerModifiable;

public class InvHandlerWrapper
implements Container {
    protected final IItemHandlerModifiable handler;

    public InvHandlerWrapper(IItemHandlerModifiable handler) {
        this.handler = handler;
    }

    public void m_6211_() {
        int size = this.m_6643_();
        for (int i = 0; i < size; ++i) {
            this.m_8016_(i);
        }
    }

    public int m_6643_() {
        return this.handler.getSlots();
    }

    public boolean m_7983_() {
        int size = this.m_6643_();
        for (int i = 0; i < size; ++i) {
            if (this.m_8020_(i).m_41619_()) continue;
            return false;
        }
        return true;
    }

    public ItemStack m_8020_(int index) {
        return this.handler.getStackInSlot(index);
    }

    public ItemStack m_7407_(int index, int count) {
        ItemStack stack = this.m_8020_(index);
        if (stack.m_41619_()) {
            return ItemStack.f_41583_;
        }
        ItemStack ret = stack.m_41620_(count);
        this.m_6836_(index, stack);
        return ret;
    }

    public ItemStack m_8016_(int index) {
        ItemStack stack = this.m_8020_(index);
        this.m_6836_(index, ItemStack.f_41583_);
        return stack;
    }

    public void m_6836_(int index, ItemStack stack) {
        this.handler.setStackInSlot(index, stack);
    }

    public void m_6596_() {
    }

    public boolean m_6542_(Player player) {
        return true;
    }

    public boolean m_7013_(int index, ItemStack stack) {
        return this.handler.isItemValid(index, stack);
    }
}

