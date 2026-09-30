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
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.util.GsonHelper;
import software.bernie.geckolib.loading.json.raw.Cube;
import software.bernie.geckolib.loading.json.raw.LocatorValue;
import software.bernie.geckolib.loading.json.raw.PolyMesh;
import software.bernie.geckolib.loading.json.raw.TextureMesh;
import software.bernie.geckolib.util.JsonUtil;

public record Bone(double[] bindPoseRotation, Cube[] cubes, @Nullable Boolean debug, @Nullable Double inflate, @Nullable Map<String, LocatorValue> locators, @Nullable Boolean mirror, @Nullable String name, @Nullable Boolean neverRender, @Nullable String parent, double[] pivot, @Nullable PolyMesh polyMesh, @Nullable Long renderGroupId, @Nullable Boolean reset, double[] rotation, @Nullable TextureMesh[] textureMeshes) {
    public static JsonDeserializer<Bone> deserializer() throws JsonParseException {
        return (json, type, context) -> {
            JsonObject obj = json.getAsJsonObject();
            double[] bindPoseRotation = JsonUtil.jsonArrayToDoubleArray(GsonHelper.m_13832_((JsonObject)obj, (String)"bind_pose_rotation", null));
            Cube[] cubes = JsonUtil.jsonArrayToObjectArray(GsonHelper.m_13832_((JsonObject)obj, (String)"cubes", (JsonArray)new JsonArray(0)), context, Cube.class);
            Boolean debug = JsonUtil.getOptionalBoolean(obj, "debug");
            Double inflate = JsonUtil.getOptionalDouble(obj, "inflate");
            Map<String, LocatorValue> locators = obj.has("locators") ? JsonUtil.jsonObjToMap(GsonHelper.m_13930_((JsonObject)obj, (String)"locators"), context, LocatorValue.class) : null;
            Boolean mirror = JsonUtil.getOptionalBoolean(obj, "mirror");
            String name = GsonHelper.m_13851_((JsonObject)obj, (String)"name", null);
            Boolean neverRender = JsonUtil.getOptionalBoolean(obj, "neverRender");
            String parent = GsonHelper.m_13851_((JsonObject)obj, (String)"parent", null);
            double[] pivot = JsonUtil.jsonArrayToDoubleArray(GsonHelper.m_13832_((JsonObject)obj, (String)"pivot", (JsonArray)new JsonArray(0)));
            PolyMesh polyMesh = (PolyMesh)GsonHelper.m_13845_((JsonObject)obj, (String)"poly_mesh", null, (JsonDeserializationContext)context, PolyMesh.class);
            Long renderGroupId = JsonUtil.getOptionalLong(obj, "render_group_id");
            Boolean reset = JsonUtil.getOptionalBoolean(obj, "reset");
            double[] rotation = JsonUtil.jsonArrayToDoubleArray(GsonHelper.m_13832_((JsonObject)obj, (String)"rotation", null));
            TextureMesh[] textureMeshes = JsonUtil.jsonArrayToObjectArray(GsonHelper.m_13832_((JsonObject)obj, (String)"texture_meshes", (JsonArray)new JsonArray(0)), context, TextureMesh.class);
            return new Bone(bindPoseRotation, cubes, debug, inflate, locators, mirror, name, neverRender, parent, pivot, polyMesh, renderGroupId, reset, rotation, textureMeshes);
        };
    }
}

