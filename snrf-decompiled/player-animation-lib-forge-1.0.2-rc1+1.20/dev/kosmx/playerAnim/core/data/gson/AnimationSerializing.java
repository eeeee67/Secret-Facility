/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 *  com.google.gson.GsonBuilder
 */
package dev.kosmx.playerAnim.core.data.gson;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import dev.kosmx.playerAnim.core.data.KeyframeAnimation;
import dev.kosmx.playerAnim.core.data.gson.AnimationJson;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class AnimationSerializing {
    public static final Gson SERIALIZER;

    public static List<KeyframeAnimation> deserializeAnimation(Reader stream) {
        return (List)SERIALIZER.fromJson(stream, AnimationJson.getListedTypeToken());
    }

    public static List<KeyframeAnimation> deserializeAnimation(InputStream stream) throws IOException {
        try (InputStreamReader reader = new InputStreamReader(stream, StandardCharsets.UTF_8);){
            List<KeyframeAnimation> list = AnimationSerializing.deserializeAnimation(reader);
            return list;
        }
    }

    public static String serializeAnimation(KeyframeAnimation animation) {
        return SERIALIZER.toJson((Object)animation, KeyframeAnimation.class);
    }

    public static Writer writeAnimation(KeyframeAnimation animation, Writer writer) throws IOException {
        writer.write(AnimationSerializing.serializeAnimation(animation));
        return writer;
    }

    static {
        GsonBuilder builder = new GsonBuilder();
        builder.setPrettyPrinting();
        AnimationJson animationJson = new AnimationJson();
        builder.registerTypeAdapter(AnimationJson.getListedTypeToken(), (Object)animationJson);
        builder.registerTypeAdapter(KeyframeAnimation.class, (Object)animationJson);
        SERIALIZER = builder.create();
    }
}

