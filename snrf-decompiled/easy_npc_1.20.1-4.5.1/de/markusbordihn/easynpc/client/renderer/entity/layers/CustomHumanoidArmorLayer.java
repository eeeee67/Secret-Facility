/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.HumanoidModel
 *  net.minecraft.client.renderer.entity.RenderLayerParent
 *  net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer
 *  net.minecraft.client.resources.model.ModelManager
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EquipmentSlot
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.item.ItemStack
 */
package de.markusbordihn.easynpc.client.renderer.entity.layers;

import de.markusbordihn.easynpc.Constants;
import de.markusbordihn.easynpc.entity.easynpc.EasyNPC;
import de.markusbordihn.easynpc.entity.easynpc.data.ModelData;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer;
import net.minecraft.client.resources.model.ModelManager;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

public class CustomHumanoidArmorLayer<T extends LivingEntity, M extends HumanoidModel<T>, A extends HumanoidModel<T>>
extends HumanoidArmorLayer<T, M, A> {
    public CustomHumanoidArmorLayer(RenderLayerParent<T, M> renderer, A innerModel, A outerModel, ModelManager modelManager) {
        super(renderer, innerModel, outerModel, modelManager);
    }

    public ResourceLocation getArmorResource(Entity entity, ItemStack itemStack, EquipmentSlot equipmentSlot, String type) {
        EasyNPC easyNPC;
        ModelData modelData;
        if (entity instanceof EasyNPC && (modelData = (easyNPC = (EasyNPC)entity).getEasyNPCModelData()) != null && (equipmentSlot == EquipmentSlot.CHEST && modelData.isModelChestplateVisible() || equipmentSlot == EquipmentSlot.LEGS && modelData.isModelLeggingsVisible() || equipmentSlot == EquipmentSlot.FEET && modelData.isModelBootsVisible() || equipmentSlot == EquipmentSlot.HEAD && modelData.isModelHelmetVisible())) {
            return super.getArmorResource(entity, itemStack, equipmentSlot, type);
        }
        return Constants.BLANK_ENTITY_TEXTURE;
    }
}

