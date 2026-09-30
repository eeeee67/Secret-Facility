/*
 * Decompiled with CFR 0.152.
 */
package team.creative.creativecore.common.config.holder;

import java.lang.reflect.Field;
import team.creative.creativecore.Side;
import team.creative.creativecore.common.config.api.IConfigObject;
import team.creative.creativecore.common.config.api.ICreativeConfig;
import team.creative.creativecore.common.config.converation.ConfigTypeConveration;
import team.creative.creativecore.common.config.holder.ICreativeConfigHolder;
import team.creative.creativecore.common.config.sync.ConfigSynchronization;

public abstract class ConfigKey {
    public final String name;
    public final ConfigSynchronization synchronization;
    public final boolean requiresRestart;
    protected final Object defaultValue;
    public boolean forceSynchronization;

    public ConfigKey(String fieldName, String name, Object defaultValue, ConfigSynchronization synchronization, boolean requiresRestart) {
        this.synchronization = synchronization;
        this.requiresRestart = requiresRestart;
        this.name = name.isEmpty() ? fieldName : name;
        this.defaultValue = defaultValue;
    }

    public int hashCode() {
        return this.name.hashCode();
    }

    public boolean equals(Object obj) {
        if (obj instanceof ConfigKey) {
            return ((ConfigKey)obj).name.equals(this.name);
        }
        return false;
    }

    public String toString() {
        return this.name;
    }

    public abstract void set(Object var1, Side var2);

    public abstract Object get();

    protected boolean checkEqual(Object one, Object two) {
        return one.equals(two);
    }

    public boolean isDefault(Side side) {
        Object object = this.defaultValue;
        if (object instanceof IConfigObject) {
            IConfigObject configObject = (IConfigObject)object;
            return configObject.isDefault(side);
        }
        return this.checkEqual(this.defaultValue, this.get());
    }

    public boolean isDefault(Object value, Side side) {
        Object object = this.defaultValue;
        if (object instanceof IConfigObject) {
            IConfigObject configObject = (IConfigObject)object;
            return configObject.isDefault(side);
        }
        return this.checkEqual(this.defaultValue, value);
    }

    public void restoreDefault(Side side, boolean ignoreRestart) {
        Object object = this.defaultValue;
        if (object instanceof IConfigObject) {
            IConfigObject configObject = (IConfigObject)object;
            configObject.restoreDefault(side, ignoreRestart);
        }
        if ((object = this.defaultValue) instanceof ICreativeConfigHolder) {
            ICreativeConfigHolder holder = (ICreativeConfigHolder)object;
            holder.restoreDefault(side, ignoreRestart);
        } else {
            this.set(this.defaultValue, side);
        }
    }

    public Object getDefault() {
        return this.defaultValue;
    }

    public Class getType() {
        return this.defaultValue.getClass();
    }

    public boolean is(Side side) {
        if (this.defaultValue instanceof ICreativeConfigHolder) {
            return this.synchronization.useFolder(this.forceSynchronization, side);
        }
        return this.synchronization.useValue(this.forceSynchronization, side);
    }

    public boolean isWithoutForce(Side side) {
        if (this.defaultValue instanceof ICreativeConfigHolder) {
            return this.synchronization.useFolder(false, side);
        }
        return this.synchronization.useValue(false, side);
    }

    public void triggerConfigured(Side side) {
        Object object = this.defaultValue;
        if (object instanceof ICreativeConfigHolder) {
            ICreativeConfigHolder con = (ICreativeConfigHolder)object;
            con.configured(side);
        } else {
            object = this.get();
            if (object instanceof ICreativeConfig) {
                ICreativeConfig con = (ICreativeConfig)object;
                con.configured(side);
            }
        }
    }

    public static class ConfigKeyDynamicField
    extends ConfigKeyField {
        public final Object parent;

        public ConfigKeyDynamicField(Field field, String name, Object defaultValue, ConfigSynchronization synchronization, boolean requiresRestart, Object parent) {
            super(field, name, defaultValue, synchronization, requiresRestart);
            this.parent = parent;
        }

        @Override
        public Object getParent() {
            return this.parent;
        }
    }

    public static abstract class ConfigKeyField
    extends ConfigKey {
        public final Field field;
        public final ConfigTypeConveration converation;

        public ConfigKeyField(Field field, String name, Object defaultValue, ConfigSynchronization synchronization, boolean requiresRestart) {
            super(name, name, defaultValue, synchronization, requiresRestart);
            this.field = field;
            this.converation = defaultValue instanceof ICreativeConfigHolder ? null : ConfigTypeConveration.get(field.getType());
        }

        public abstract Object getParent();

        @Override
        public void set(Object object, Side side) {
            try {
                if (!(this.defaultValue instanceof ICreativeConfigHolder)) {
                    this.field.set(this.getParent(), this.converation.set(this, object));
                }
            }
            catch (IllegalAccessException | IllegalArgumentException e) {
                throw new RuntimeException(e);
            }
        }

        @Override
        public Object get() {
            try {
                if (this.defaultValue instanceof ICreativeConfigHolder) {
                    return this.defaultValue;
                }
                return this.field.get(this.getParent());
            }
            catch (IllegalAccessException | IllegalArgumentException e) {
                throw new RuntimeException(e);
            }
        }

        @Override
        protected boolean checkEqual(Object one, Object two) {
            if (this.converation != null) {
                return this.converation.areEqual(one, two, this);
            }
            return super.checkEqual(one, two);
        }
    }

    public static class ConfigKeyDynamic
    extends ConfigKey {
        private Object value;

        public ConfigKeyDynamic(String name, Object defaultValue, ConfigSynchronization type, boolean requiresRestart) {
            super(name, "", defaultValue, type, requiresRestart);
            this.value = defaultValue instanceof ICreativeConfigHolder ? null : defaultValue;
        }

        @Override
        public void set(Object object, Side side) {
            if (!(this.defaultValue instanceof ICreativeConfigHolder)) {
                this.value = object;
            }
        }

        @Override
        public Object get() {
            if (this.defaultValue instanceof ICreativeConfigHolder) {
                return this.defaultValue;
            }
            return this.value;
        }
    }
}

