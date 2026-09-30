/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.server.packs.resources.ResourceManager
 *  net.minecraft.util.GsonHelper
 *  org.apache.commons.io.IOUtils
 */
package software.bernie.geckolib.loading;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.nio.charset.Charset;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.util.GsonHelper;
import org.apache.commons.io.IOUtils;
import software.bernie.geckolib.GeckoLib;
import software.bernie.geckolib.loading.json.raw.Model;
import software.bernie.geckolib.loading.object.BakedAnimations;
import software.bernie.geckolib.util.JsonUtil;

public final class FileLoader {
    public static BakedAnimations loadAnimationsFile(ResourceLocation location, ResourceManager manager) {
        return (BakedAnimations)JsonUtil.GEO_GSON.fromJson((JsonElement)GsonHelper.m_13930_((JsonObject)FileLoader.loadFile(location, manager), (String)"animations"), BakedAnimations.class);
    }

    public static Model loadModelFile(ResourceLocation location, ResourceManager manager) {
        return (Model)JsonUtil.GEO_GSON.fromJson((JsonElement)FileLoader.loadFile(location, manager), Model.class);
    }

    public static JsonObject loadFile(ResourceLocation location, ResourceManager manager) {
        return (JsonObject)GsonHelper.m_13794_((Gson)JsonUtil.GEO_GSON, (String)FileLoader.getFileContents(location, manager), JsonObject.class);
    }

    public static String getFileContents(ResourceLocation location, ResourceManager manager) {
        String string;
        block8: {
            InputStream inputStream = manager.m_215593_(location).m_215507_();
            try {
                string = IOUtils.toString((InputStream)inputStream, (Charset)Charset.defaultCharset());
                if (inputStream == null) break block8;
            }
            catch (Throwable throwable) {
                try {
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        }
                        catch (Throwable throwable2) {
                            throwable.addSuppressed(throwable2);
                        }
                    }
                    throw throwable;
                }
                catch (Exception e) {
                    GeckoLib.LOGGER.error("Couldn't load " + location, (Throwable)e);
                    throw new RuntimeException(new FileNotFoundException(location.toString()));
                }
            }
            inputStream.close();
        }
        return string;
    }
}

