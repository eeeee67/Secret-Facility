/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.equipment.sandPaper.SandPaperItem
 *  com.simibubi.create.content.equipment.sandPaper.SandPaperItemRenderer
 *  com.simibubi.create.foundation.item.render.CustomRenderedItemModelRenderer
 *  com.simibubi.create.foundation.item.render.SimpleCustomRenderer
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.Item$Properties
 *  net.minecraft.world.item.ItemStack
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 *  net.minecraftforge.client.extensions.common.IClientItemExtensions
 */
package com.mrh0.createaddition.item;

import com.mrh0.createaddition.config.Config;
import com.simibubi.create.content.equipment.sandPaper.SandPaperItem;
import com.simibubi.create.content.equipment.sandPaper.SandPaperItemRenderer;
import com.simibubi.create.foundation.item.render.CustomRenderedItemModelRenderer;
import com.simibubi.create.foundation.item.render.SimpleCustomRenderer;
import java.util.function.Consumer;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;

public class DiamondGritSandpaper
extends SandPaperItem {
    private static final int USES = (Integer)Config.DIAMOND_GRIT_SANDPAPER_USES.get();

    public DiamondGritSandpaper(Item.Properties properties) {
        super(properties);
    }

    public int getMaxDamage(ItemStack stack) {
        return USES;
    }

    @OnlyIn(value=Dist.CLIENT)
    public void initializeClient(Consumer<IClientItemExtensions> consumer) {
        consumer.accept((IClientItemExtensions)SimpleCustomRenderer.create((Item)this, (CustomRenderedItemModelRenderer)new SandPaperItemRenderer()));
    }
}

