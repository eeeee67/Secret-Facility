/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.renderer.block.model.BakedQuad
 *  net.minecraft.client.resources.model.ModelResourceLocation
 *  net.minecraft.world.item.ItemStack
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 */
package team.creative.creativecore.client.render.model;

import java.util.Collections;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import team.creative.creativecore.client.render.box.RenderBox;
import team.creative.creativecore.client.render.model.CreativeBakedBoxModel;
import team.creative.creativecore.client.render.model.CreativeBakedModel;
import team.creative.creativecore.client.render.model.CreativeBlockModel;
import team.creative.creativecore.client.render.model.CreativeItemModel;

@OnlyIn(value=Dist.CLIENT)
public abstract class CreativeItemBoxModel
extends CreativeItemModel {
    public static final Minecraft mc = Minecraft.m_91087_();
    public static final CreativeItemBoxModel EMPTY = new CreativeItemBoxModel(new ModelResourceLocation("minecraft", "stone", "inventory")){

        @Override
        public List<? extends RenderBox> getBoxes(ItemStack stack, boolean translucent) {
            return Collections.EMPTY_LIST;
        }
    };

    public CreativeItemBoxModel(ModelResourceLocation location) {
        super(location);
    }

    public abstract List<? extends RenderBox> getBoxes(ItemStack var1, boolean var2);

    public boolean hasTranslucentLayer(ItemStack stack) {
        return false;
    }

    public List<BakedQuad> getCachedModel(boolean translucent, ItemStack stack, boolean threaded) {
        return null;
    }

    public void saveCachedModel(boolean translucent, List<BakedQuad> cachedQuads, ItemStack stack, boolean threaded) {
    }

    public void reload() {
    }

    @Override
    public CreativeBakedModel create(CreativeBlockModel block) {
        return new CreativeBakedBoxModel(this.location, this, block);
    }
}

