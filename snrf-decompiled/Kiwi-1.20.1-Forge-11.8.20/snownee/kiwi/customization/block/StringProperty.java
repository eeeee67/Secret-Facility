/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableSortedSet
 *  net.minecraft.world.level.block.state.properties.EnumProperty
 *  net.minecraft.world.level.block.state.properties.Property
 */
package snownee.kiwi.customization.block;

import com.google.common.collect.ImmutableSortedSet;
import java.util.Collection;
import java.util.Optional;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.Property;
import snownee.kiwi.customization.block.KBlockUtils;
import snownee.kiwi.util.NotNullByDefault;

@NotNullByDefault
public class StringProperty
extends Property<String> {
    private final ImmutableSortedSet<String> values;

    public StringProperty(String pName, Collection<String> values) {
        super(pName, String.class);
        this.values = ImmutableSortedSet.copyOf(values.stream().map(String::intern).toList());
    }

    public static StringProperty convert(EnumProperty<?> property) {
        return KBlockUtils.internProperty(new StringProperty(property.m_61708_(), property.m_6908_().stream().map(v -> KBlockUtils.getNameByValue(property, v)).toList()));
    }

    public Collection<String> m_6908_() {
        return this.values;
    }

    public String getName(String value) {
        return value;
    }

    public Optional<String> m_6215_(String key) {
        return this.values.contains((Object)key) ? Optional.of(key) : Optional.empty();
    }

    public boolean equals(Object pOther) {
        if (this == pOther) {
            return true;
        }
        if (pOther instanceof StringProperty) {
            StringProperty stringProperty = (StringProperty)((Object)pOther);
            return this.m_61708_().equals(stringProperty.m_61708_()) && this.values.equals(stringProperty.values);
        }
        return false;
    }

    public int m_6310_() {
        return 31 * this.m_61708_().hashCode() + this.values.hashCode();
    }
}

