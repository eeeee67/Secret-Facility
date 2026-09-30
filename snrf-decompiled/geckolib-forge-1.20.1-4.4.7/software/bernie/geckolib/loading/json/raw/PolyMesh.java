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
import software.bernie.geckolib.loading.json.raw.PolysUnion;
import software.bernie.geckolib.util.JsonUtil;

public record PolyMesh(@Nullable Boolean normalizedUVs, double[] normals, @Nullable PolysUnion polysUnion, double[] positions, double[] uvs) {
    public static JsonDeserializer<PolyMesh> deserializer() throws JsonParseException {
        return (json, type, context) -> {
            JsonObject obj = json.getAsJsonObject();
            Boolean normalizedUVs = JsonUtil.getOptionalBoolean(obj, "normalized_uvs");
            double[] normals = JsonUtil.jsonArrayToDoubleArray(GsonHelper.m_13832_((JsonObject)obj, (String)"normals", null));
            PolysUnion polysUnion = (PolysUnion)GsonHelper.m_13845_((JsonObject)obj, (String)"polys", null, (JsonDeserializationContext)context, PolysUnion.class);
            double[] positions = JsonUtil.jsonArrayToDoubleArray(GsonHelper.m_13832_((JsonObject)obj, (String)"positions", null));
            double[] uvs = JsonUtil.jsonArrayToDoubleArray(GsonHelper.m_13832_((JsonObject)obj, (String)"uvs", null));
            return new PolyMesh(normalizedUVs, normals, polysUnion, positions, uvs);
        };
    }
}

