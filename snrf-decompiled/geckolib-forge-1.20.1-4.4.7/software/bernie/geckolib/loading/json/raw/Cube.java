/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonDeserializationContext
 *  com.google.gson.JsonDeserializer
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParseException
 *  javax.annotation.Nullable
 *  net.minecraft.util.GsonHelper
 */
package software.bernie.geckolib.loading.json.raw;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import javax.annotation.Nullable;
import net.minecraft.util.GsonHelper;
import software.bernie.geckolib.loading.json.raw.UVUnion;
import software.bernie.geckolib.util.JsonUtil;

public record Cube(@Nullable Double inflate, @Nullable Boolean mirror, double[] origin, double[] pivot, double[] rotation, double[] size, UVUnion uv) {
    public static JsonDeserializer<Cube> deserializer() throws JsonParseException {
        return (json, type, context) -> {
            JsonObject obj = json.getAsJsonObject();
            Double inflate = JsonUtil.getOptionalDouble(obj, "inflate");
            Boolean mirror = JsonUtil.getOptionalBoolean(obj, "mirror");
            double[] origin = JsonUtil.jsonArrayToDoubleArray(GsonHelper.m_13832_((JsonObject)obj, (String)"origin", null));
            double[] pivot = JsonUtil.jsonArrayToDoubleArray(GsonHelper.m_13832_((JsonObject)obj, (String)"pivot", null));
            double[] rotation = JsonUtil.jsonArrayToDoubleArray(GsonHelper.m_13832_((JsonObject)obj, (String)"rotation", null));
            double[] size = JsonUtil.jsonArrayToDoubleArray(GsonHelper.m_13832_((JsonObject)obj, (String)"size", null));
            UVUnion uvUnion = (UVUnion)GsonHelper.m_13845_((JsonObject)obj, (String)"uv", null, (JsonDeserializationContext)context, UVUnion.class);
            return new Cube(inflate, mirror, origin, pivot, rotation, size, uvUnion);
        };
    }
}

