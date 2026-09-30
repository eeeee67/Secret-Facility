/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonDeserializationContext
 *  com.google.gson.JsonDeserializer
 *  com.google.gson.JsonObject
 *  javax.annotation.Nullable
 *  net.minecraft.core.Direction
 *  net.minecraft.util.GsonHelper
 */
package software.bernie.geckolib.loading.json.raw;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonObject;
import javax.annotation.Nullable;
import net.minecraft.core.Direction;
import net.minecraft.util.GsonHelper;
import software.bernie.geckolib.loading.json.raw.FaceUV;

public record UVFaces(@Nullable FaceUV north, @Nullable FaceUV south, @Nullable FaceUV east, @Nullable FaceUV west, @Nullable FaceUV up, @Nullable FaceUV down) {
    public static JsonDeserializer<UVFaces> deserializer() {
        return (json, type, context) -> {
            JsonObject obj = json.getAsJsonObject();
            FaceUV north = (FaceUV)GsonHelper.m_13845_((JsonObject)obj, (String)"north", null, (JsonDeserializationContext)context, FaceUV.class);
            FaceUV south = (FaceUV)GsonHelper.m_13845_((JsonObject)obj, (String)"south", null, (JsonDeserializationContext)context, FaceUV.class);
            FaceUV east = (FaceUV)GsonHelper.m_13845_((JsonObject)obj, (String)"east", null, (JsonDeserializationContext)context, FaceUV.class);
            FaceUV west = (FaceUV)GsonHelper.m_13845_((JsonObject)obj, (String)"west", null, (JsonDeserializationContext)context, FaceUV.class);
            FaceUV up = (FaceUV)GsonHelper.m_13845_((JsonObject)obj, (String)"up", null, (JsonDeserializationContext)context, FaceUV.class);
            FaceUV down = (FaceUV)GsonHelper.m_13845_((JsonObject)obj, (String)"down", null, (JsonDeserializationContext)context, FaceUV.class);
            return new UVFaces(north, south, east, west, up, down);
        };
    }

    public FaceUV fromDirection(Direction direction) {
        return switch (direction) {
            default -> throw new IncompatibleClassChangeError();
            case Direction.NORTH -> this.north;
            case Direction.SOUTH -> this.south;
            case Direction.EAST -> this.east;
            case Direction.WEST -> this.west;
            case Direction.UP -> this.up;
            case Direction.DOWN -> this.down;
        };
    }
}

