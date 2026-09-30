/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.util.StringRepresentable
 */
package snownee.kiwi.customization.shape;

import java.util.List;
import net.minecraft.util.StringRepresentable;
import snownee.kiwi.util.NotNullByDefault;

@NotNullByDefault
public enum BlockShapeType implements StringRepresentable
{
    MAIN("main"),
    COLLISION("collision"),
    INTERACTION("interaction");

    public static final List<BlockShapeType> VALUES;
    private final String name;

    private BlockShapeType(String name) {
        this.name = name;
    }

    public String m_7912_() {
        return this.name;
    }

    static {
        VALUES = List.of(BlockShapeType.values());
    }
}

