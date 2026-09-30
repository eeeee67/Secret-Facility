/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonDeserializer
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonParseException
 *  javax.annotation.Nullable
 */
package software.bernie.geckolib.loading.json.raw;

import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import javax.annotation.Nullable;
import software.bernie.geckolib.loading.json.raw.UVFaces;
import software.bernie.geckolib.util.JsonUtil;

public record UVUnion(double[] boxUVCoords, @Nullable UVFaces faceUV, boolean isBoxUV) {
    public static JsonDeserializer<UVUnion> deserializer() throws JsonParseException {
        return (json, type, context) -> {
            if (json.isJsonObject()) {
                return new UVUnion(new double[0], (UVFaces)context.deserialize((JsonElement)json.getAsJsonObject(), UVFaces.class), false);
            }
            if (json.isJsonArray()) {
                return new UVUnion(JsonUtil.jsonArrayToDoubleArray(json.getAsJsonArray()), null, true);
            }
            throw new JsonParseException("Invalid format provided for UVUnion, must be either double array or UVFaces collection");
        };
    }
}

