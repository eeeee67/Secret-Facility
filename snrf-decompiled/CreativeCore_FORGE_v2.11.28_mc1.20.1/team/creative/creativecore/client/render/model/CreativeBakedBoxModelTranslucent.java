/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.renderer.RenderType
 *  net.minecraft.client.resources.model.ModelResourceLocation
 *  net.minecraft.world.item.ItemStack
 *  net.minecraftforge.client.RenderTypeHelper
 */
package team.creative.creativecore.client.render.model;

import java.util.List;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.client.RenderTypeHelper;
import team.creative.creativecore.client.render.model.CreativeBakedBoxModel;
import team.creative.creativecore.client.render.model.CreativeBlockModel;
import team.creative.creativecore.client.render.model.CreativeItemBoxModel;

public class CreativeBakedBoxModelTranslucent
extends CreativeBakedBoxModel {
    public CreativeBakedBoxModelTranslucent(ModelResourceLocation location, CreativeItemBoxModel item, CreativeBlockModel block) {
        super(location, item, block, false);
    }

    public List<RenderType> getRenderTypes(ItemStack itemStack, boolean fabulous) {
        return List.of(RenderTypeHelper.getEntityRenderType((RenderType)RenderType.m_110466_(), (boolean)fabulous));
    }

    @Override
    public boolean translucent() {
        return true;
    }
}

