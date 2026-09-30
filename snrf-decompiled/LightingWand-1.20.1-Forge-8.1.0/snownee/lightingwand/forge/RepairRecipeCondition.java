/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraftforge.common.crafting.conditions.ICondition
 *  net.minecraftforge.common.crafting.conditions.ICondition$IContext
 *  net.minecraftforge.common.crafting.conditions.IConditionSerializer
 */
package snownee.lightingwand.forge;

import com.google.gson.JsonObject;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.common.crafting.conditions.ICondition;
import net.minecraftforge.common.crafting.conditions.IConditionSerializer;
import snownee.lightingwand.CommonConfig;

public class RepairRecipeCondition
implements ICondition {
    private static final ResourceLocation NAME = new ResourceLocation("lightingwand", "repair_recipe");
    private static final RepairRecipeCondition INSTANCE = new RepairRecipeCondition();

    private RepairRecipeCondition() {
    }

    public ResourceLocation getID() {
        return NAME;
    }

    public boolean test(ICondition.IContext context) {
        return CommonConfig.repairRecipe;
    }

    public static class Serializer
    implements IConditionSerializer<RepairRecipeCondition> {
        public void write(JsonObject json, RepairRecipeCondition value) {
        }

        public RepairRecipeCondition read(JsonObject json) {
            return INSTANCE;
        }

        public ResourceLocation getID() {
            return NAME;
        }
    }
}

