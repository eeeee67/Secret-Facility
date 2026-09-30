/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.PoseStack
 *  net.minecraft.client.resources.model.ModelResourceLocation
 *  net.minecraft.world.item.ItemDisplayContext
 *  net.minecraft.world.item.ItemStack
 */
package team.creative.creativecore.client.render.model;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import team.creative.creativecore.client.render.model.CreativeBakedModel;
import team.creative.creativecore.client.render.model.CreativeBlockModel;

public class CreativeItemModel {
    protected final ModelResourceLocation location;

    public CreativeItemModel(ModelResourceLocation location) {
        this.location = location;
    }

    public void applyCustomOpenGLHackery(PoseStack pose, ItemStack stack, ItemDisplayContext context) {
    }

    public CreativeBakedModel create(CreativeBlockModel block) {
        return new CreativeBakedModel(this.location, this);
    }
}

