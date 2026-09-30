/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  net.minecraft.ChatFormatting
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.client.resources.language.I18n
 *  net.minecraft.network.chat.Component
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.Item$Properties
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.TooltipFlag
 *  net.minecraft.world.level.Level
 *  org.jetbrains.annotations.Nullable
 */
package snownee.kiwi.item;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.resources.language.I18n;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;
import snownee.kiwi.KiwiClientConfig;

public class ModItem
extends Item {
    public ModItem(Item.Properties builder) {
        super(builder);
    }

    public void m_7373_(ItemStack stack, @Nullable Level worldIn, List<Component> tooltip, TooltipFlag flagIn) {
        if (!KiwiClientConfig.globalTooltip) {
            ModItem.addTip(stack, tooltip, flagIn);
        }
    }

    public static void addTip(ItemStack stack, List<Component> tooltip, TooltipFlag flagIn) {
        boolean ctrl;
        if (tooltip.isEmpty()) {
            return;
        }
        boolean shift = Screen.m_96638_();
        String key = shift == (ctrl = Screen.m_96637_()) ? stack.m_41778_() + ".tip" : (shift ? stack.m_41778_() + ".tip.shift" : stack.m_41778_() + ".tip.ctrl");
        boolean hasKey = I18n.m_118936_((String)key);
        if (!hasKey && shift != ctrl) {
            return;
        }
        if (hasKey) {
            ArrayList lines = Lists.newArrayList((Object[])I18n.m_118938_((String)key, (Object[])new Object[0]).split("\n"));
            tooltip.addAll(lines.stream().map(Component::m_237113_).peek(c -> c.m_130940_(ChatFormatting.GRAY)).toList());
        }
        if (shift == ctrl) {
            boolean hasShiftKey = I18n.m_118936_((String)(key + ".shift"));
            boolean hasCtrlKey = I18n.m_118936_((String)(key + ".ctrl"));
            if (hasShiftKey && hasCtrlKey) {
                tooltip.add((Component)Component.m_237115_((String)"tip.kiwi.press_shift_or_ctrl"));
            } else if (hasShiftKey) {
                tooltip.add((Component)Component.m_237115_((String)"tip.kiwi.press_shift"));
            } else if (hasCtrlKey) {
                tooltip.add((Component)Component.m_237115_((String)"tip.kiwi.press_ctrl"));
            }
        }
    }
}

