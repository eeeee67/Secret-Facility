/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.Registry
 *  net.minecraft.resources.ResourceKey
 *  net.minecraft.resources.ResourceLocation
 */
package snownee.kiwi.customization;

import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import snownee.kiwi.Kiwi;
import snownee.kiwi.customization.block.component.KBlockComponent;
import snownee.kiwi.customization.block.loader.KBlockTemplate;
import snownee.kiwi.customization.item.loader.KItemTemplate;

public class CustomizationRegistries {
    public static final ResourceKey<Registry<KBlockComponent.Type<?>>> BLOCK_COMPONENT_KEY = ResourceKey.m_135788_((ResourceLocation)Kiwi.id("block_component"));
    public static Registry<KBlockComponent.Type<?>> BLOCK_COMPONENT;
    public static final ResourceKey<Registry<KBlockTemplate.Type<?>>> BLOCK_TEMPLATE_KEY;
    public static Registry<KBlockTemplate.Type<?>> BLOCK_TEMPLATE;
    public static final ResourceKey<Registry<KItemTemplate.Type<?>>> ITEM_TEMPLATE_KEY;
    public static Registry<KItemTemplate.Type<?>> ITEM_TEMPLATE;

    static {
        BLOCK_TEMPLATE_KEY = ResourceKey.m_135788_((ResourceLocation)Kiwi.id("block_template"));
        ITEM_TEMPLATE_KEY = ResourceKey.m_135788_((ResourceLocation)Kiwi.id("item_template"));
    }
}

