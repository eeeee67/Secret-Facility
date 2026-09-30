/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonSyntaxException
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.util.GsonHelper
 *  net.minecraftforge.common.crafting.conditions.ICondition
 *  net.minecraftforge.common.crafting.conditions.ICondition$IContext
 *  net.minecraftforge.common.crafting.conditions.IConditionSerializer
 */
package snownee.kiwi.recipe;

import com.google.gson.JsonObject;
import com.google.gson.JsonSyntaxException;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.GsonHelper;
import net.minecraftforge.common.crafting.conditions.ICondition;
import net.minecraftforge.common.crafting.conditions.IConditionSerializer;
import snownee.kiwi.Kiwi;
import snownee.kiwi.shadowed.com.ezylang.evalex.Expression;
import snownee.kiwi.util.KEval;

public class EvalCondition
implements ICondition {
    public static final ResourceLocation ID = Kiwi.id("eval");
    private final String expression;

    public EvalCondition(String expression) {
        this.expression = expression;
    }

    public ResourceLocation getID() {
        return ID;
    }

    public boolean test(ICondition.IContext context) {
        try {
            return new Expression(this.expression, KEval.config()).evaluate().getBooleanValue();
        }
        catch (Throwable e) {
            throw new JsonSyntaxException(e);
        }
    }

    public static enum Serializer implements IConditionSerializer<EvalCondition>
    {
        INSTANCE;


        public void write(JsonObject json, EvalCondition value) {
            json.addProperty("ex", value.expression);
        }

        public EvalCondition read(JsonObject json) {
            return new EvalCondition(GsonHelper.m_13906_((JsonObject)json, (String)"ex"));
        }

        public ResourceLocation getID() {
            return ID;
        }
    }
}

