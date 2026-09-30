/*
 * Decompiled with CFR 0.152.
 */
package team.creative.creativecore.common.config.premade;

import team.creative.creativecore.Side;
import team.creative.creativecore.common.config.api.ICreativeConfig;

public class ToggleableConfig<T>
implements ICreativeConfig {
    public final T value;
    private boolean enabled;

    public ToggleableConfig(T value) {
        this.value = value;
    }

    public ToggleableConfig(T value, boolean enabled) {
        this.value = value;
        this.enabled = enabled;
    }

    @Override
    public void configured(Side side) {
        T t = this.value;
        if (t instanceof ICreativeConfig) {
            ICreativeConfig config = (ICreativeConfig)t;
            config.configured(side);
        }
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public boolean isEnabled() {
        return this.enabled;
    }

    public boolean equals(Object obj) {
        if (obj instanceof ToggleableConfig) {
            ToggleableConfig config = (ToggleableConfig)obj;
            return config.enabled == this.enabled && config.value.equals(this.value);
        }
        return false;
    }
}

