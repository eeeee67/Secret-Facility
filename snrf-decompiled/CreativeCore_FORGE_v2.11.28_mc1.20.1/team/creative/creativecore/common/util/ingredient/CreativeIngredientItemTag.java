/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.ChatFormatting
 *  net.minecraft.core.HolderSet$Named
 *  net.minecraft.core.registries.BuiltInRegistries
 *  net.minecraft.core.registries.Registries
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.network.chat.Component
 *  net.minecraft.resources.ResourceKey
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.tags.TagKey
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.ItemLike
 */
package team.creative.creativecore.common.util.ingredient;

import java.util.Optional;
import net.minecraft.ChatFormatting;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import team.creative.creativecore.common.util.ingredient.CreativeIngredient;

public class CreativeIngredientItemTag
extends CreativeIngredient {
    public TagKey<Item> tag;

    public CreativeIngredientItemTag(TagKey<Item> tag) {
        this.tag = tag;
    }

    public CreativeIngredientItemTag() {
    }

    @Override
    protected void saveExtra(CompoundTag nbt) {
        nbt.m_128359_("tag", this.tag.f_203868_().toString());
    }

    @Override
    protected void loadExtra(CompoundTag nbt) {
        this.tag = TagKey.m_203882_((ResourceKey)Registries.f_256913_, (ResourceLocation)new ResourceLocation(nbt.m_128461_("tag")));
    }

    @Override
    public boolean is(ItemStack stack) {
        return stack.m_41720_().m_204114_().m_203656_(this.tag);
    }

    @Override
    public boolean is(CreativeIngredient info) {
        return info instanceof CreativeIngredientItemTag && ((CreativeIngredientItemTag)info).tag == this.tag;
    }

    @Override
    public ItemStack getExample() {
        Optional optional = BuiltInRegistries.f_257033_.m_203431_(this.tag);
        if (optional.isEmpty() || ((HolderSet.Named)optional.get()).m_203632_() == 0) {
            return ItemStack.f_41583_;
        }
        return new ItemStack((ItemLike)((HolderSet.Named)optional.get()).m_203662_(0).m_203334_());
    }

    @Override
    public boolean equals(CreativeIngredient object) {
        return object instanceof CreativeIngredientItemTag && ((CreativeIngredientItemTag)object).tag == this.tag;
    }

    @Override
    public CreativeIngredient copy() {
        return new CreativeIngredientItemTag(this.tag);
    }

    @Override
    public Component description() {
        return Component.m_237113_((String)this.tag.f_203868_().toString());
    }

    @Override
    public Component descriptionDetail() {
        return Component.m_237115_((String)"minecraft.item_tag").m_130946_(": " + ChatFormatting.YELLOW + this.tag.f_203868_());
    }
}

