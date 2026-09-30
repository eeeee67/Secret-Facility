/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonSyntaxException
 *  net.minecraft.core.registries.Registries
 *  net.minecraft.resources.ResourceKey
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.tags.TagKey
 *  net.minecraft.util.GsonHelper
 *  net.minecraft.world.item.crafting.Ingredient
 *  net.minecraftforge.common.crafting.CraftingHelper
 *  net.minecraftforge.common.crafting.conditions.ICondition
 *  net.minecraftforge.common.crafting.conditions.ICondition$IContext
 *  net.minecraftforge.common.crafting.conditions.IConditionSerializer
 */
package snownee.kiwi.recipe;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSyntaxException;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraftforge.common.crafting.CraftingHelper;
import net.minecraftforge.common.crafting.conditions.ICondition;
import net.minecraftforge.common.crafting.conditions.IConditionSerializer;
import snownee.kiwi.Kiwi;

@Deprecated
public class TryParseCondition
implements ICondition {
    private static final ResourceLocation ID = Kiwi.id("try_parse");
    private final JsonElement e;

    public TryParseCondition(JsonElement e) {
        this.e = e;
    }

    public ResourceLocation getID() {
        return ID;
    }

    public boolean test(ICondition.IContext ctx) {
        try {
            Ingredient ingredient = TryParseCondition.getIngredient(this.e, ctx);
            return !ingredient.m_43947_();
        }
        catch (Exception e) {
            return false;
        }
    }

    public static Ingredient getIngredient(JsonElement e, ICondition.IContext ctx) {
        ResourceLocation resourcelocation;
        TagKey tagkey;
        JsonObject o;
        if (e.isJsonObject() && (o = e.getAsJsonObject()).size() == 1 && o.has("tag") && ctx.getTag(tagkey = TagKey.m_203882_((ResourceKey)Registries.f_256913_, (ResourceLocation)(resourcelocation = new ResourceLocation(GsonHelper.m_13906_((JsonObject)o, (String)"tag"))))).isEmpty()) {
            throw new JsonSyntaxException("hasNoMatchingItems");
        }
        return CraftingHelper.getIngredient((JsonElement)e, (boolean)false);
    }

    public static enum Serializer implements IConditionSerializer<TryParseCondition>
    {
        INSTANCE;


        public void write(JsonObject json, TryParseCondition condition) {
            json.add("value", condition.e);
        }

        public TryParseCondition read(JsonObject json) {
            return new TryParseCondition(json.get("value"));
        }

        public ResourceLocation getID() {
            return ID;
        }
    }
}

