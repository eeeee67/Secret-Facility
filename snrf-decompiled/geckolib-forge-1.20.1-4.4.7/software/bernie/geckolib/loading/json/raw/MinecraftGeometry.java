/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonDeserializationContext
 *  com.google.gson.JsonDeserializer
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParseException
 *  javax.annotation.Nullable
 *  net.minecraft.util.GsonHelper
 */
package software.bernie.geckolib.loading.json.raw;

import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import javax.annotation.Nullable;
import net.minecraft.util.GsonHelper;
import software.bernie.geckolib.loading.json.raw.Bone;
import software.bernie.geckolib.loading.json.raw.ModelProperties;
import software.bernie.geckolib.util.JsonUtil;

public record MinecraftGeometry(Bone[] bones, @Nullable String cape, @Nullable ModelProperties modelProperties) {
    public static JsonDeserializer<MinecraftGeometry> deserializer() throws JsonParseException {
        return (json, type, context) -> {
            JsonObject obj = json.getAsJsonObject();
            Bone[] bones = JsonUtil.jsonArrayToObjectArray(GsonHelper.m_13832_((JsonObject)obj, (String)"bones", (JsonArray)new JsonArray(0)), context, Bone.class);
            String cape = GsonHelper.m_13851_((JsonObject)obj, (String)"cape", null);
            ModelProperties modelProperties = (ModelProperties)GsonHelper.m_13845_((JsonObject)obj, (String)"description", null, (JsonDeserializationContext)context, ModelProperties.class);
            return new MinecraftGeometry(bones, cape, modelProperties);
        };
    }
}

