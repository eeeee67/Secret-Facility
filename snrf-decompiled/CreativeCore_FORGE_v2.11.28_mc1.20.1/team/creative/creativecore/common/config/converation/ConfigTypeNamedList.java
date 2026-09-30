/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 *  org.jetbrains.annotations.Nullable
 */
package team.creative.creativecore.common.config.converation;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.reflect.ParameterizedType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.Nullable;
import team.creative.creativecore.Side;
import team.creative.creativecore.common.config.converation.ConfigTypeConveration;
import team.creative.creativecore.common.config.gui.GuiConfigSubControl;
import team.creative.creativecore.common.config.gui.GuiConfigSubControlHolder;
import team.creative.creativecore.common.config.gui.IGuiConfigParent;
import team.creative.creativecore.common.config.holder.ConfigHolderObject;
import team.creative.creativecore.common.config.holder.ConfigKey;
import team.creative.creativecore.common.config.premade.NamedList;
import team.creative.creativecore.common.gui.GuiControl;
import team.creative.creativecore.common.gui.GuiParent;
import team.creative.creativecore.common.gui.controls.collection.GuiListBoxBase;
import team.creative.creativecore.common.gui.controls.simple.GuiButton;

public class ConfigTypeNamedList<T extends NamedList>
extends ConfigTypeConveration<T> {
    protected void addToList(T list, String name, Object object) {
        ((HashMap)list).put((String)name, (Object)object);
    }

    protected T create(Class clazz) {
        return (T)new NamedList();
    }

    @Override
    public T readElement(T defaultValue, boolean loadDefault, boolean ignoreRestart, JsonElement element, Side side, @Nullable ConfigKey.ConfigKeyField key) {
        Class clazz = this.getListType(key);
        T list = this.create(clazz);
        if (element.isJsonObject()) {
            JsonObject object = (JsonObject)element;
            ConfigTypeConveration configTypeConveration = ConfigTypeNamedList.getUnsafe(clazz);
            for (Map.Entry entry : object.entrySet()) {
                if (configTypeConveration != null) {
                    this.addToList(list, (String)entry.getKey(), configTypeConveration.readElement(ConfigTypeConveration.createObject(clazz), loadDefault, ignoreRestart, (JsonElement)entry.getValue(), side, null));
                    continue;
                }
                Object value = ConfigTypeConveration.createObject(clazz);
                holderConveration.readElement(ConfigHolderObject.createUnrelated(side, value, value), loadDefault, ignoreRestart, (JsonElement)entry.getValue(), side, null);
                this.addToList(list, (String)entry.getKey(), value);
            }
            return list;
        }
        for (Map.Entry entry : ((NamedList)defaultValue).entrySet()) {
            this.addToList(list, (String)entry.getKey(), ConfigTypeNamedList.copy(side, entry.getValue(), clazz));
        }
        return list;
    }

    @Override
    public JsonElement writeElement(T value, T defaultValue, boolean saveDefault, boolean ignoreRestart, Side side, @Nullable ConfigKey.ConfigKeyField key) {
        JsonObject array = new JsonObject();
        Class clazz = this.getListType(key);
        ConfigTypeConveration conversation = ConfigTypeNamedList.getUnsafe(clazz);
        for (Map.Entry entry : ((NamedList)value).entrySet()) {
            if (conversation != null) {
                array.add(entry.getKey(), conversation.writeElement(entry.getValue(), null, true, ignoreRestart, side, key));
                continue;
            }
            array.add(entry.getKey(), holderConveration.writeElement(ConfigHolderObject.createUnrelated(side, entry.getValue(), entry.getValue()), null, true, ignoreRestart, side, key));
        }
        return array;
    }

    @Override
    @OnlyIn(value=Dist.CLIENT)
    public void createControls(GuiParent parent, IGuiConfigParent configParent, @Nullable ConfigKey.ConfigKeyField key, Class clazz) {
        GuiListBoxBase listBox = (GuiListBoxBase)new GuiListBoxBase("data", true, new ArrayList()).setDim(50, 130).setExpandable();
        listBox.canBeModified = x -> !x.defaultHolder;
        parent.add((GuiControl)listBox);
        Class subClass = this.getListType(key);
        ConfigTypeConveration converation = ConfigTypeNamedList.getUnsafe(subClass);
        parent.add((GuiControl)new GuiButton("add", x -> {
            GuiConfigSubControl control;
            if (converation != null) {
                control = new GuiConfigSubControl("0");
                converation.createControls(control, null, null, subClass);
                control.addNameTextfield("");
            } else {
                Object value = ConfigTypeConveration.createObject(subClass);
                ConfigHolderObject holder = ConfigHolderObject.createUnrelated(Side.SERVER, value, value);
                control = new GuiConfigSubControlHolder("0", holder, value, configParent::changed);
                ((GuiConfigSubControlHolder)control).createControls();
                control.addNameTextfield("");
            }
            listBox.addItem(control);
        }).setTranslate("gui.add"));
    }

    @Override
    @OnlyIn(value=Dist.CLIENT)
    public void restoreDefault(T value, GuiParent parent, IGuiConfigParent configParent, @Nullable ConfigKey.ConfigKeyField key) {
        this.loadValue(this.readElement(value, true, false, this.writeElement(value, value, true, false, Side.SERVER, key), Side.SERVER, key), parent, configParent, key);
    }

    @Override
    @OnlyIn(value=Dist.CLIENT)
    public void loadValue(T value, GuiParent parent, IGuiConfigParent configParent, @Nullable ConfigKey.ConfigKeyField key) {
        GuiListBoxBase box = (GuiListBoxBase)parent.get("data");
        if (!box.isEmpty()) {
            box.clearItems();
        }
        Class clazz = this.getListType(key);
        ConfigTypeConveration converation = ConfigTypeNamedList.getUnsafe(clazz);
        ArrayList<GuiConfigSubControl> controls = new ArrayList<GuiConfigSubControl>(((HashMap)value).size());
        int i = 0;
        for (Map.Entry entry : ((NamedList)value).entrySet()) {
            GuiConfigSubControl control;
            if (converation != null) {
                control = new GuiConfigSubControl("" + i);
                if (entry.getKey().equals("default")) {
                    control.addNameUnmodifieable(entry.getKey());
                } else {
                    control.addNameTextfield(entry.getKey());
                }
                converation.createControls(control, null, null, clazz);
                converation.loadValue(entry.getValue(), control, null, null);
            } else {
                Object copiedEntry = ConfigTypeNamedList.copy(Side.SERVER, entry.getValue(), clazz);
                control = new GuiConfigSubControlHolder("0", ConfigHolderObject.createUnrelated(Side.SERVER, copiedEntry, copiedEntry), copiedEntry, configParent::changed);
                if (entry.getKey().equals("default")) {
                    control.addNameUnmodifieable(entry.getKey());
                } else {
                    control.addNameTextfield(entry.getKey());
                }
                ((GuiConfigSubControlHolder)control).createControls();
            }
            control.defaultHolder = entry.getKey().equals("default");
            controls.add(control);
            ++i;
        }
        box.addAllItems(controls);
    }

    @Override
    @OnlyIn(value=Dist.CLIENT)
    protected T saveValue(GuiParent parent, IGuiConfigParent configParent, Class clazz, @Nullable ConfigKey.ConfigKeyField key) {
        Class subClass = this.getListType(key);
        ConfigTypeConveration converation = ConfigTypeNamedList.getUnsafe(subClass);
        GuiListBoxBase box = (GuiListBoxBase)parent.get("data");
        T value = this.create(subClass);
        for (int i = 0; i < box.size(); ++i) {
            if (converation != null) {
                this.addToList(value, ((GuiConfigSubControl)box.get(i)).getName(), converation.save((GuiParent)box.get(i), null, subClass, null));
                continue;
            }
            ((GuiConfigSubControlHolder)box.get(i)).save();
            this.addToList(value, ((GuiConfigSubControl)box.get(i)).getName(), ((GuiConfigSubControlHolder)box.get((int)i)).value);
        }
        return value;
    }

    @Override
    public T set(ConfigKey.ConfigKeyField key, T value) {
        return value;
    }

    public Class getListType(ConfigKey.ConfigKeyField key) {
        ParameterizedType type = (ParameterizedType)key.field.getGenericType();
        return (Class)type.getActualTypeArguments()[0];
    }

    @Override
    public boolean areEqual(T one, T two, @Nullable ConfigKey.ConfigKeyField key) {
        Class clazz = this.getListType(key);
        ConfigTypeConveration conversation = ConfigTypeNamedList.getUnsafe(clazz);
        if (((HashMap)one).size() != ((HashMap)two).size()) {
            return false;
        }
        for (Map.Entry entry : ((NamedList)one).entrySet()) {
            Object other = ((LinkedHashMap)two).get(entry.getKey());
            if (conversation != null && !conversation.areEqual(entry.getValue(), other, null)) {
                return false;
            }
            if (conversation != null || entry.getValue().equals(other)) continue;
            return false;
        }
        return true;
    }
}

