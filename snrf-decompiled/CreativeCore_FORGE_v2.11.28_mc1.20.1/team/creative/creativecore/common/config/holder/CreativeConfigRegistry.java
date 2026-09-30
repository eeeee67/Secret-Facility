/*
 * Decompiled with CFR 0.152.
 */
package team.creative.creativecore.common.config.holder;

import team.creative.creativecore.CreativeCore;
import team.creative.creativecore.Side;
import team.creative.creativecore.common.config.holder.ConfigHolderDynamic;
import team.creative.creativecore.common.config.holder.ConfigKey;
import team.creative.creativecore.common.config.holder.ICreativeConfigHolder;
import team.creative.creativecore.common.config.sync.ConfigSynchronization;

public class CreativeConfigRegistry
extends ConfigHolderDynamic {
    public static final CreativeConfigRegistry ROOT = new CreativeConfigRegistry();

    @Override
    public ConfigHolderDynamic registerValue(String key, Object defaultValue) {
        return this.registerValue(key, defaultValue, ConfigSynchronization.UNIVERSAL, false);
    }

    @Override
    public ConfigHolderDynamic registerValue(String key, Object defaultValue, ConfigSynchronization synchronization, boolean requiresRestart) {
        return super.registerValue(key, defaultValue, synchronization, requiresRestart);
    }

    public ICreativeConfigHolder followPath(String ... path) {
        ICreativeConfigHolder current = this;
        for (int i = 0; i < path.length; ++i) {
            Object object = current.get(path[i]);
            if (!(object instanceof ICreativeConfigHolder)) {
                return null;
            }
            current = (ICreativeConfigHolder)object;
        }
        return current;
    }

    public ConfigKey findKey(String[] path) {
        ICreativeConfigHolder current = this;
        for (int i = 0; i < path.length; ++i) {
            if (i + 1 == path.length) {
                return current.getField(path[i]);
            }
            Object object = current.get(path[i]);
            if (!(object instanceof ICreativeConfigHolder)) {
                return null;
            }
            current = (ICreativeConfigHolder)object;
        }
        return null;
    }

    public boolean removeField(String modid) {
        return this.fields.removeKey(modid);
    }

    public static void load(String modid, Side side) {
        CreativeCore.CONFIG_HANDLER.load(modid, side);
    }
}

