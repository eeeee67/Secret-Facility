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
import software.bernie.geckolib.loading.json.raw.LocatorClass;
import software.bernie.geckolib.util.JsonUtil;

public record LocatorValue(@Nullable LocatorClass locatorClass, double[] values) {
    public static JsonDeserializer<LocatorValue> deserializer() throws JsonParseException {
        return (json, type, context) -> {
            if (json.isJsonArray()) {
                return new LocatorValue(null, JsonUtil.jsonArrayToDoubleArray(json.getAsJsonArray()));
            }
            if (json.isJsonObject()) {
                return new LocatorValue((LocatorClass)context.deserialize((JsonElement)json.getAsJsonObject(), LocatorClass.class), new double[0]);
            }
            throw new JsonParseException("Invalid format for LocatorValue in json");
        };
    }
}

