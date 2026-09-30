/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 *  org.jetbrains.annotations.Nullable
 */
package team.creative.creativecore.common.config.converation;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import java.lang.reflect.Array;
import java.util.ArrayList;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.Nullable;
import team.creative.creativecore.Side;
import team.creative.creativecore.common.config.converation.ConfigTypeConveration;
import team.creative.creativecore.common.config.gui.GuiConfigSubControl;
import team.creative.creativecore.common.config.gui.IGuiConfigParent;
import team.creative.creativecore.common.config.holder.ConfigKey;
import team.creative.creativecore.common.gui.GuiControl;
import team.creative.creativecore.common.gui.GuiParent;
import team.creative.creativecore.common.gui.controls.collection.GuiListBoxBase;

public class ConfigTypeArray
extends ConfigTypeConveration {
    public Object readElement(Object defaultValue, boolean loadDefault, boolean ignoreRestart, JsonElement element, Side side, @Nullable ConfigKey.ConfigKeyField key) {
        Class<?> clazz = defaultValue.getClass().getComponentType();
        if (element.isJsonArray()) {
            JsonArray array = (JsonArray)element;
            int size = Math.min(array.size(), Array.getLength(defaultValue));
            Object object = Array.newInstance(clazz, size);
            for (int i = 0; i < size; ++i) {
                Array.set(object, i, ConfigTypeArray.read(defaultValue.getClass().getComponentType(), Array.get(defaultValue, i), loadDefault, ignoreRestart, array.get(i), side, null));
            }
            return object;
        }
        int size = Array.getLength(defaultValue);
        Object object = Array.newInstance(clazz, size);
        for (int i = 0; i < size; ++i) {
            Array.set(object, i, ConfigTypeArray.copy(side, Array.get(object, i), clazz));
        }
        return object;
    }

    public JsonElement writeElement(Object value, Object defaultValue, boolean saveDefault, boolean ignoreRestart, Side side, @Nullable ConfigKey.ConfigKeyField key) {
        int length = Array.getLength(value);
        JsonArray array = new JsonArray();
        for (int i = 0; i < length; ++i) {
            array.add(ConfigTypeArray.write(value.getClass().getComponentType(), Array.get(value, i), Array.get(defaultValue, i), saveDefault, ignoreRestart, side, null));
        }
        return array;
    }

    @Override
    @OnlyIn(value=Dist.CLIENT)
    public void createControls(GuiParent parent, IGuiConfigParent configParent, @Nullable ConfigKey.ConfigKeyField key, Class clazz) {
        parent.add((GuiControl)new GuiListBoxBase("data", false, new ArrayList()).setDim(50, 150).setExpandable());
    }

    @OnlyIn(value=Dist.CLIENT)
    public void loadValue(Object value, GuiParent parent, IGuiConfigParent configParent, @Nullable ConfigKey.ConfigKeyField key) {
        GuiListBoxBase box = (GuiListBoxBase)parent.get("data");
        if (!box.isEmpty()) {
            box.clear();
        }
        Class<?> clazz = value.getClass().getComponentType();
        ConfigTypeConveration converation = ConfigTypeArray.get(clazz);
        int length = Array.getLength(value);
        ArrayList<GuiConfigSubControl> controls = new ArrayList<GuiConfigSubControl>(length);
        for (int i = 0; i < length; ++i) {
            Object entry = Array.get(value, i);
            GuiConfigSubControl control = new GuiConfigSubControl("" + i);
            converation.createControls(control, null, null, clazz);
            converation.loadValue(entry, control, null, null);
            controls.add(control);
        }
        box.addAllItems(controls);
    }

    @OnlyIn(value=Dist.CLIENT)
    protected Object saveValue(GuiParent parent, IGuiConfigParent configParent, Class clazz, @Nullable ConfigKey.ConfigKeyField key) {
        Class<?> subClass = clazz.getComponentType();
        ConfigTypeConveration converation = ConfigTypeArray.get(subClass);
        GuiListBoxBase box = (GuiListBoxBase)parent.get("data");
        Object value = Array.newInstance(subClass, box.size());
        for (int i = 0; i < box.size(); ++i) {
            Array.set(value, i, converation.save((GuiParent)box.get(i), null, subClass, null));
        }
        return value;
    }

    public Object set(ConfigKey.ConfigKeyField key, Object value) {
        return value;
    }

    public boolean areEqual(Object one, Object two, @Nullable ConfigKey.ConfigKeyField key) {
        int lengthOne = Array.getLength(one);
        int lengthTwo = Array.getLength(two);
        Class<?> clazz = key.getDefault().getClass().getComponentType();
        ConfigTypeConveration conversation = ConfigTypeArray.getUnsafe(clazz);
        if (lengthOne != lengthTwo) {
            return false;
        }
        for (int i = 0; i < lengthOne; ++i) {
            Object entryOne = Array.get(one, i);
            Object entryTwo = Array.get(two, i);
            if (conversation != null && !conversation.areEqual(entryOne, entryTwo, null)) {
                return false;
            }
            if (conversation != null || entryOne.equals(entryTwo)) continue;
            return false;
        }
        return true;
    }
}

