/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.Registry
 *  net.minecraft.resources.ResourceLocation
 */
package team.creative.creativecore.common.config.premade;

import java.util.Objects;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceLocation;
import team.creative.creativecore.Side;
import team.creative.creativecore.common.config.api.ICreativeConfig;

public class RegistryObjectConfig<T>
implements ICreativeConfig {
    public final Registry<T> registry;
    public ResourceLocation location;
    public T value;

    public RegistryObjectConfig(Registry<T> registry, ResourceLocation location) {
        this.registry = registry;
        this.location = location;
        this.configured(null);
    }

    @Override
    public void configured(Side side) {
        this.value = this.registry.m_7745_(this.location);
    }

    public boolean equals(Object obj) {
        if (obj instanceof RegistryObjectConfig) {
            RegistryObjectConfig re = (RegistryObjectConfig)obj;
            return re.registry == this.registry && Objects.equals(re.location, this.location);
        }
        return super.equals(obj);
    }
}

