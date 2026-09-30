/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 */
package team.creative.creativecore.common.util.mc;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;

public class JsonUtils {
    public static void set(JsonObject root, String[] path, String key, JsonElement element) {
        JsonUtils.get(root, path).add(key, element);
    }

    public static JsonObject tryGet(JsonObject root, String[] path) {
        JsonObject current = root;
        for (int i = 0; i < path.length; ++i) {
            JsonElement e;
            if (current.has(path[i])) {
                e = current.get(path[i]);
                if (!e.isJsonObject()) {
                    throw new RuntimeException("Could not create path " + Arrays.toString(path) + " in " + root);
                }
            } else {
                return null;
            }
            current = (JsonObject)e;
        }
        return current;
    }

    public static JsonObject get(JsonObject root, String[] path) {
        JsonObject current = root;
        for (int i = 0; i < path.length; ++i) {
            if (current.has(path[i])) {
                JsonElement e = current.get(path[i]);
                if (e.isJsonObject()) {
                    current = (JsonObject)e;
                    continue;
                }
                throw new RuntimeException("Could not create path " + Arrays.toString(path) + " in " + root);
            }
            JsonObject newObject = new JsonObject();
            current.add(path[i], (JsonElement)newObject);
            current = newObject;
        }
        return current;
    }

    public static boolean cleanUp(JsonObject json) {
        Iterator iterator = json.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry type = (Map.Entry)iterator.next();
            if (!(type.getValue() instanceof JsonObject) || !JsonUtils.cleanUp((JsonObject)type.getValue())) continue;
            iterator.remove();
        }
        return json.size() == 0;
    }
}

