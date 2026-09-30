/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.color.item.ItemColor
 *  net.minecraft.client.color.item.ItemColors
 *  net.minecraft.core.Holder$Reference
 *  net.minecraft.world.item.Item
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.gen.Accessor
 */
package snownee.kiwi.mixin.forge;

import java.util.Map;
import net.minecraft.client.color.item.ItemColor;
import net.minecraft.client.color.item.ItemColors;
import net.minecraft.core.Holder;
import net.minecraft.world.item.Item;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={ItemColors.class})
public interface ItemColorsAccess {
    @Accessor
    public Map<Holder.Reference<Item>, ItemColor> getItemColors();
}

