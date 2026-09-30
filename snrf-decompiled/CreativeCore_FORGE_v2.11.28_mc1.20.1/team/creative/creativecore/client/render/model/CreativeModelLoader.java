/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonDeserializationContext
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParseException
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraftforge.client.model.geometry.IGeometryLoader
 */
package team.creative.creativecore.client.render.model;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.client.model.geometry.IGeometryLoader;
import team.creative.creativecore.client.render.model.CreativeUnbakedModel;

public class CreativeModelLoader
implements IGeometryLoader<CreativeUnbakedModel> {
    public CreativeUnbakedModel read(JsonObject jsonObject, JsonDeserializationContext deserializationContext) throws JsonParseException {
        ResourceLocation block = null;
        if (jsonObject.has("block")) {
            block = new ResourceLocation(jsonObject.get("block").getAsString());
        }
        ResourceLocation item = null;
        if (jsonObject.has("item")) {
            item = new ResourceLocation(jsonObject.get("item").getAsString());
        }
        return new CreativeUnbakedModel(item, block);
    }
}

