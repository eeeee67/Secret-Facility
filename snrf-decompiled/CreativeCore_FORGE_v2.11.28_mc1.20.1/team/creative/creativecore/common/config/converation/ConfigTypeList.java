/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  net.minecraft.network.chat.Component
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 *  org.jetbrains.annotations.Nullable
 */
package team.creative.creativecore.common.config.converation;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import java.lang.reflect.ParameterizedType;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.network.chat.Component;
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
import team.creative.creativecore.common.gui.GuiControl;
import team.creative.creativecore.common.gui.GuiParent;
import team.creative.creativecore.common.gui.controls.collection.GuiListBoxBase;
import team.creative.creativecore.common.gui.controls.simple.GuiButton;
import team.creative.creativecore.common.gui.flow.GuiFlow;

public class ConfigTypeList
extends ConfigTypeConveration<List> {
    @Override
    public List readElement(List defaultValue, boolean loadDefault, boolean ignoreRestart, JsonElement element, Side side, @Nullable ConfigKey.ConfigKeyField key) {
        Class clazz = this.getListType(key);
        if (element.isJsonArray()) {
            JsonArray array = (JsonArray)element;
            ArrayList<Object> list = new ArrayList<Object>(array.size());
            ConfigTypeConveration conversation = ConfigTypeList.getUnsafe(clazz);
            for (int i = 0; i < array.size(); ++i) {
                if (conversation != null) {
                    list.add(conversation.readElement(ConfigTypeConveration.createObject(clazz), loadDefault, ignoreRestart, array.get(i), side, null));
                    continue;
                }
                Object value = ConfigTypeConveration.createObject(clazz);
                holderConveration.readElement(ConfigHolderObject.createUnrelated(side, value, value), loadDefault, ignoreRestart, array.get(i), side, null);
                list.add(value);
            }
            return list;
        }
        ArrayList<Object> list = new ArrayList<Object>(defaultValue.size());
        for (int i = 0; i < defaultValue.size(); ++i) {
            list.add(ConfigTypeList.copy(side, defaultValue.get(i), clazz));
        }
        return list;
    }

    @Override
    public JsonElement writeElement(List value, List defaultValue, boolean saveDefault, boolean ignoreRestart, Side side, @Nullable ConfigKey.ConfigKeyField key) {
        JsonArray array = new JsonArray();
        Class clazz = this.getListType(key);
        ConfigTypeConveration conversation = ConfigTypeList.getUnsafe(clazz);
        for (int i = 0; i < value.size(); ++i) {
            if (conversation != null) {
                array.add(conversation.writeElement(value.get(i), null, true, ignoreRestart, side, null));
                continue;
            }
            array.add(holderConveration.writeElement(ConfigHolderObject.createUnrelated(side, value.get(i), value.get(i)), null, true, ignoreRestart, side, null));
        }
        return array;
    }

    @Override
    @OnlyIn(value=Dist.CLIENT)
    public void createControls(GuiParent parent, IGuiConfigParent configParent, @Nullable ConfigKey.ConfigKeyField key, Class clazz) {
        parent.flow = GuiFlow.STACK_Y;
        GuiListBoxBase listBox = (GuiListBoxBase)new GuiListBoxBase("data", true, new ArrayList()).setDim(50, 130).setExpandable();
        parent.add((GuiControl)listBox);
        listBox.spacing = -1;
        Class subClass = this.getListType(key);
        ConfigTypeConveration converation = ConfigTypeList.getUnsafe(subClass);
        parent.add((GuiControl)new GuiButton("add", x -> {
            GuiConfigSubControl control;
            if (converation != null) {
                control = new GuiConfigSubControl("0");
                converation.createControls(control, null, null, subClass);
            } else {
                Object value = ConfigTypeConveration.createObject(subClass);
                ConfigHolderObject holder = ConfigHolderObject.createUnrelated(Side.SERVER, value, value);
                control = new GuiConfigSubControlHolder("0", holder, value, configParent::changed);
                ((GuiConfigSubControlHolder)control).createControls();
            }
            listBox.addItem(control);
        }).setTitle((Component)Component.m_237115_((String)"gui.add")));
    }

    @Override
    @OnlyIn(value=Dist.CLIENT)
    public void restoreDefault(List value, GuiParent parent, IGuiConfigParent configParent, @Nullable ConfigKey.ConfigKeyField key) {
        this.loadValue(this.readElement(value, true, false, this.writeElement(value, value, true, false, Side.SERVER, key), Side.SERVER, key), parent, configParent, key);
    }

    @Override
    @OnlyIn(value=Dist.CLIENT)
    public void loadValue(List value, GuiParent parent, IGuiConfigParent configParent, @Nullable ConfigKey.ConfigKeyField key) {
        GuiListBoxBase box = (GuiListBoxBase)parent.get("data");
        if (!box.isEmpty()) {
            box.clearItems();
        }
        Class clazz = this.getListType(key);
        ConfigTypeConveration converation = ConfigTypeList.getUnsafe(clazz);
        ArrayList<GuiConfigSubControl> controls = new ArrayList<GuiConfigSubControl>(value.size());
        for (int i = 0; i < value.size(); ++i) {
            GuiConfigSubControl control;
            Object entry = value.get(i);
            if (converation != null) {
                control = new GuiConfigSubControl("" + i);
                converation.createControls(control, null, null, clazz);
                converation.loadValue(entry, control, null, null);
            } else {
                entry = ConfigTypeList.copy(Side.SERVER, entry, clazz);
                control = new GuiConfigSubControlHolder("0", ConfigHolderObject.createUnrelated(Side.SERVER, entry, entry), entry, configParent::changed);
                ((GuiConfigSubControlHolder)control).createControls();
            }
            controls.add(control);
        }
        box.addAllItems(controls);
    }

    @Override
    @OnlyIn(value=Dist.CLIENT)
    protected List saveValue(GuiParent parent, IGuiConfigParent configParent, Class clazz, @Nullable ConfigKey.ConfigKeyField key) {
        Class subClass = this.getListType(key);
        ConfigTypeConveration converation = ConfigTypeList.getUnsafe(subClass);
        GuiListBoxBase box = (GuiListBoxBase)parent.get("data");
        ArrayList<Object> value = new ArrayList<Object>(box.size());
        for (int i = 0; i < box.size(); ++i) {
            if (converation != null) {
                value.add(converation.save((GuiParent)box.get(i), null, subClass, null));
                continue;
            }
            ((GuiConfigSubControlHolder)box.get(i)).save();
            value.add(((GuiConfigSubControlHolder)box.get((int)i)).value);
        }
        return value;
    }

    @Override
    public List set(ConfigKey.ConfigKeyField key, List value) {
        return value;
    }

    public Class getListType(ConfigKey.ConfigKeyField key) {
        ParameterizedType type = (ParameterizedType)key.field.getGenericType();
        return (Class)type.getActualTypeArguments()[0];
    }

    @Override
    public boolean areEqual(List one, List two, @Nullable ConfigKey.ConfigKeyField key) {
        Class clazz = this.getListType(key);
        ConfigTypeConveration conversation = ConfigTypeList.getUnsafe(clazz);
        if (one.size() != two.size()) {
            return false;
        }
        for (int i = 0; i < one.size(); ++i) {
            Object entryOne = one.get(i);
            Object entryTwo = two.get(i);
            if (conversation != null && !conversation.areEqual(entryOne, entryTwo, null)) {
                return false;
            }
            if (conversation != null || entryOne.equals(entryTwo)) continue;
            return false;
        }
        return true;
    }
}

