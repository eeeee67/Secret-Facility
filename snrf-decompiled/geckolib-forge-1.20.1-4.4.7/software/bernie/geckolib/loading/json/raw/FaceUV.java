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

public record FaceUV(@Nullable String materialInstance, double[] uv, double[] uvSize) {
    public static JsonDeserializer<FaceUV> deserializer() throws JsonParseException {
        return (json, type, context) -> {
            JsonObject obj = json.getAsJsonObject();
            String materialInstance = GsonHelper.m_13851_((JsonObject)obj, (String)"material_instance", null);
            double[] uv = JsonUtil.jsonArrayToDoubleArray(GsonHelper.m_13832_((JsonObject)obj, (String)"uv", null));
            double[] uvSize = JsonUtil.jsonArrayToDoubleArray(GsonHelper.m_13832_((JsonObject)obj, (String)"uv_size", null));
            return new FaceUV(materialInstance, uv, uvSize);
        };
    }
}

