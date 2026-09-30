/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 *  com.google.gson.GsonBuilder
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonPrimitive
 *  com.google.gson.JsonSyntaxException
 *  com.google.gson.stream.JsonWriter
 *  net.minecraft.client.Minecraft
 *  net.minecraft.server.MinecraftServer
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 *  net.minecraftforge.common.MinecraftForge
 *  net.minecraftforge.event.OnDatapackSyncEvent
 *  net.minecraftforge.event.level.LevelEvent$Load
 *  net.minecraftforge.event.server.ServerAboutToStartEvent
 *  net.minecraftforge.eventbus.api.SubscribeEvent
 *  org.apache.logging.log4j.Logger
 *  org.jetbrains.annotations.NotNull
 */
package team.creative.creativecore.common.config.event;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSyntaxException;
import com.google.gson.stream.JsonWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Reader;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.OnDatapackSyncEvent;
import net.minecraftforge.event.level.LevelEvent;
import net.minecraftforge.event.server.ServerAboutToStartEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;
import team.creative.creativecore.CreativeCore;
import team.creative.creativecore.Side;
import team.creative.creativecore.common.config.holder.ConfigKey;
import team.creative.creativecore.common.config.holder.CreativeConfigRegistry;
import team.creative.creativecore.common.config.holder.ICreativeConfigHolder;
import team.creative.creativecore.common.config.sync.ConfigurationClientPacket;
import team.creative.creativecore.common.config.sync.ConfigurationPacket;
import team.creative.creativecore.common.level.IOrientatedLevel;
import team.creative.creativecore.common.network.CreativePacket;
import team.creative.creativecore.common.util.mc.JsonUtils;

public class ConfigEventHandler {
    private final DecimalFormat df = this.generateFormat();
    private final File CONFIG_DIRECTORY;
    private final Logger LOGGER;
    private final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    private DecimalFormat generateFormat() {
        DecimalFormat df = new DecimalFormat("0", DecimalFormatSymbols.getInstance(Locale.ENGLISH));
        df.setMaximumFractionDigits(340);
        return df;
    }

    public ConfigEventHandler(File CONFIG_DIRECTORY, Logger LOGGER) {
        this.CONFIG_DIRECTORY = CONFIG_DIRECTORY;
        this.LOGGER = LOGGER;
        MinecraftForge.EVENT_BUS.register((Object)this);
    }

    @SubscribeEvent
    public void playerLoggedIn(OnDatapackSyncEvent event) {
        if (!(event.getPlayer() == null || event.getPlayer().m_20194_().m_129792_() && this.isOwner(event.getPlayer().m_20194_()))) {
            CreativeCore.NETWORK.sendToClient((CreativePacket)new ConfigurationClientPacket(CreativeConfigRegistry.ROOT), event.getPlayer());
            CreativeCore.NETWORK.sendToClient((CreativePacket)new ConfigurationPacket(CreativeConfigRegistry.ROOT, false), event.getPlayer());
        }
    }

    @OnlyIn(value=Dist.CLIENT)
    public boolean isOwner(MinecraftServer server) {
        return server.m_236731_().getName().equals(Minecraft.m_91087_().m_91094_().m_92546_());
    }

    @SubscribeEvent
    public void loadLevel(LevelEvent.Load event) {
        if (event.getLevel().m_5776_() && !(event.getLevel() instanceof IOrientatedLevel)) {
            this.load(Side.CLIENT);
        }
    }

    @SubscribeEvent
    public void startServer(ServerAboutToStartEvent event) {
        this.load(Side.SERVER);
    }

    public void sync(MinecraftServer server, ICreativeConfigHolder holder) {
        CreativeCore.NETWORK.sendToClientAll(server, new ConfigurationPacket(holder, true));
    }

    public void sync(ICreativeConfigHolder holder, ServerPlayer player) {
        CreativeCore.NETWORK.sendToClient((CreativePacket)new ConfigurationPacket(holder, true), player);
    }

    public void syncAll(MinecraftServer server) {
        this.sync(server, CreativeConfigRegistry.ROOT);
    }

    public void syncAll(ServerPlayer player) {
        this.sync(CreativeConfigRegistry.ROOT, player);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void saveClientFields() {
        File config = new File(this.CONFIG_DIRECTORY, "client-fields.json");
        List<String> enabled = ConfigEventHandler.loadClientFieldList(CreativeConfigRegistry.ROOT);
        if (enabled.isEmpty()) {
            config.delete();
            return;
        }
        JsonArray array = new JsonArray();
        for (int i = 0; i < enabled.size(); ++i) {
            array.add(enabled.get(i));
        }
        try (FileWriter writer = new FileWriter(config);){
            this.GSON.toJson((JsonElement)array, (Appendable)writer);
        }
        catch (IOException e) {
            this.LOGGER.error("Failed to save client field config file {0}", (Throwable)e);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void save(String modid, Side side) {
        block7: {
            try {
                Object object = CreativeConfigRegistry.ROOT.get(modid);
                File config = new File(this.CONFIG_DIRECTORY, modid + (side.isClient() ? "-client" : "") + ".json");
                if (object instanceof ICreativeConfigHolder || object == null) {
                    ICreativeConfigHolder holder = (ICreativeConfigHolder)object;
                    JsonObject json = holder.save(true, false, side);
                    JsonUtils.cleanUp(json);
                    if (json.size() <= 0) break block7;
                    FileWriter writer = new FileWriter(config);
                    JsonWriter jsonWriter = this.getJsonWriter(writer);
                    try {
                        this.GSON.toJson((JsonElement)json, jsonWriter);
                        break block7;
                    }
                    finally {
                        writer.close();
                    }
                }
                if (config.exists()) {
                    config.delete();
                }
            }
            catch (IOException e) {
                this.LOGGER.error("Failed to save config file of '{0}', {1}", (Object)modid, (Object)e);
            }
        }
    }

    @NotNull
    private JsonWriter getJsonWriter(FileWriter writer) {
        JsonWriter jsonWriter = new JsonWriter(writer){

            public JsonWriter value(double value) throws IOException {
                if (Double.isNaN(value) || Double.isInfinite(value)) {
                    throw new IllegalArgumentException("Numeric values must be finite, but was " + value);
                }
                return this.jsonValue(ConfigEventHandler.this.df.format(value));
            }

            public JsonWriter value(Number value) throws IOException {
                if (value instanceof Double || value.getClass() == Double.TYPE) {
                    return this.value(value.doubleValue());
                }
                return super.value(value);
            }
        };
        jsonWriter.setIndent("  ");
        return jsonWriter;
    }

    public void save(Side side) {
        for (String modid : CreativeConfigRegistry.ROOT.names()) {
            this.save(modid, side);
        }
    }

    public void loadClientFields() {
        ArrayList<String> list;
        block6: {
            File config = new File(this.CONFIG_DIRECTORY, "client-fields.json");
            if (config.exists()) {
                try {
                    FileReader reader = new FileReader(config);
                    JsonArray array = (JsonArray)this.GSON.fromJson((Reader)reader, JsonArray.class);
                    if (array != null) {
                        list = new ArrayList<String>(array.size());
                        for (int i = 0; i < array.size(); ++i) {
                            JsonElement element = array.get(i);
                            if (!element.isJsonPrimitive() || !((JsonPrimitive)element).isString()) continue;
                            list.add(element.getAsString());
                        }
                        break block6;
                    }
                    list = Collections.EMPTY_LIST;
                }
                catch (FileNotFoundException e) {
                    list = Collections.EMPTY_LIST;
                    this.LOGGER.error("Failed to load client fields config file, {0}", (Throwable)e);
                }
            } else {
                list = Collections.EMPTY_LIST;
            }
        }
        ConfigEventHandler.saveClientFieldList(CreativeConfigRegistry.ROOT, (List<String>)list);
    }

    public void load(String modid, Side side) {
        Object object = CreativeConfigRegistry.ROOT.get(modid);
        if (object instanceof ICreativeConfigHolder) {
            ICreativeConfigHolder holder = (ICreativeConfigHolder)object;
            File config = new File(this.CONFIG_DIRECTORY, modid + (side.isClient() ? "-client" : "") + ".json");
            if (config.exists()) {
                try {
                    FileReader reader = new FileReader(config);
                    JsonObject json = null;
                    try {
                        json = (JsonObject)this.GSON.fromJson((Reader)reader, JsonObject.class);
                    }
                    catch (JsonSyntaxException e) {
                        this.LOGGER.error((Object)e);
                    }
                    if (json == null) {
                        json = new JsonObject();
                    }
                    holder.load(true, false, json, side);
                }
                catch (FileNotFoundException e) {
                    this.LOGGER.error("Failed to load config file of '{0}', {1}", (Object)modid, (Object)e);
                }
            } else {
                holder.restoreDefault(side, false);
            }
        }
    }

    public void load(Side side) {
        this.loadClientFields();
        for (String modid : CreativeConfigRegistry.ROOT.names()) {
            this.load(modid, side);
        }
        this.save(side);
    }

    public boolean isSynchronizedWithServer(String key) {
        String[] path = key.split("\\.");
        ConfigKey config = CreativeConfigRegistry.ROOT.findKey(path);
        if (config != null) {
            return config.is(Side.SERVER);
        }
        return false;
    }

    public static List<String> loadClientFieldList(ICreativeConfigHolder holder) {
        ArrayList<String> enabled = new ArrayList<String>();
        for (ConfigKey configKey : holder.fields()) {
            if (!configKey.isWithoutForce(Side.CLIENT)) continue;
            ConfigEventHandler.loadClientFieldList(holder, configKey, enabled);
        }
        return enabled;
    }

    private static List<String> loadClientFieldList(ICreativeConfigHolder parent, ConfigKey field, List<String> list) {
        if (field.forceSynchronization) {
            list.add((String)(parent.path().length > 0 ? String.join((CharSequence)".", parent.path()) + "." : "") + field.name);
            return list;
        }
        Iterator<? extends ConfigKey> iterator = field.get();
        if (iterator instanceof ICreativeConfigHolder) {
            ICreativeConfigHolder holder = (ICreativeConfigHolder)((Object)iterator);
            for (ConfigKey configKey : holder.fields()) {
                if (!configKey.isWithoutForce(Side.CLIENT)) continue;
                ConfigEventHandler.loadClientFieldList(holder, configKey, list);
            }
        }
        return list;
    }

    public static void saveClientFieldList(ICreativeConfigHolder holder, List<String> enabled) {
        for (ConfigKey configKey : holder.fields()) {
            if (!configKey.isWithoutForce(Side.CLIENT)) continue;
            ConfigEventHandler.saveClientFieldList(String.join((CharSequence)".", holder.path()), configKey, enabled);
        }
    }

    private static void saveClientFieldList(String path, ConfigKey field, List<String> enabled) {
        if (!((String)path).isEmpty()) {
            path = (String)path + ".";
        }
        if (enabled.contains(path = (String)path + field.name)) {
            ConfigEventHandler.enable(field);
        } else {
            field.forceSynchronization = false;
            Object object = field.get();
            if (object instanceof ICreativeConfigHolder) {
                for (ConfigKey configKey : ((ICreativeConfigHolder)object).fields()) {
                    if (!configKey.isWithoutForce(Side.CLIENT)) continue;
                    ConfigEventHandler.saveClientFieldList((String)path, configKey, enabled);
                }
            }
        }
    }

    private static void enable(ConfigKey field) {
        field.forceSynchronization = true;
        Object object = field.get();
        if (object instanceof ICreativeConfigHolder) {
            for (ConfigKey configKey : ((ICreativeConfigHolder)object).fields()) {
                if (!configKey.isWithoutForce(Side.CLIENT)) continue;
                ConfigEventHandler.enable(configKey);
            }
        }
    }

    public boolean modFileExist(String modid, Dist side) {
        File config = new File(this.CONFIG_DIRECTORY, modid + (side.isClient() ? "-client" : "") + ".json");
        return config.exists();
    }
}

