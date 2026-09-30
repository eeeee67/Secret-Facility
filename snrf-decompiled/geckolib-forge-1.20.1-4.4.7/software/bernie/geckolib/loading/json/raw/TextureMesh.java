/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonDeserializer
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParseException
 *  javax.annotation.Nullable
 *  net.minecraft.util.GsonHelper
 */
package software.bernie.geckolib.loading.json.raw;

import com.google.gson.JsonDeserializer;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import javax.annotation.Nullable;
import net.minecraft.util.GsonHelper;
import software.bernie.geckolib.util.JsonUtil;

public record TextureMesh(double[] localPivot, double[] position, double[] rotation, double[] scale, @Nullable String texture) {
    public static JsonDeserializer<TextureMesh> deserializer() throws JsonParseException {
        return (json, type, context) -> {
            JsonObject obj = json.getAsJsonObject();
            double[] pivot = JsonUtil.jsonArrayToDoubleArray(GsonHelper.m_13832_((JsonObject)obj, (String)"local_pivot", null));
            double[] position = JsonUtil.jsonArrayToDoubleArray(GsonHelper.m_13832_((JsonObject)obj, (String)"position", null));
            double[] rotation = JsonUtil.jsonArrayToDoubleArray(GsonHelper.m_13832_((JsonObject)obj, (String)"rotation", null));
            double[] scale = JsonUtil.jsonArrayToDoubleArray(GsonHelper.m_13832_((JsonObject)obj, (String)"scale", null));
            String texture = GsonHelper.m_13851_((JsonObject)obj, (String)"texture", null);
            return new TextureMesh(pivot, position, rotation, scale, texture);
        };
    }
}

