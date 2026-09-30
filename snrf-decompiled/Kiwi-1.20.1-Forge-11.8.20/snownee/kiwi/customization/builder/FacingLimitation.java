/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.Direction
 *  net.minecraft.util.StringRepresentable
 */
package snownee.kiwi.customization.builder;

import net.minecraft.core.Direction;
import net.minecraft.util.StringRepresentable;
import snownee.kiwi.util.NotNullByDefault;

@NotNullByDefault
public enum FacingLimitation implements StringRepresentable
{
    None("none"),
    FrontAndBack("front_and_back"),
    Side("side");

    private final String name;

    private FacingLimitation(String name) {
        this.name = name;
    }

    public String m_7912_() {
        return this.name;
    }

    public boolean test(Direction direction1, Direction direction2) {
        return switch (this) {
            default -> throw new IncompatibleClassChangeError();
            case None -> true;
            case FrontAndBack -> {
                if (direction1.m_122434_() == direction2.m_122434_()) {
                    yield true;
                }
                yield false;
            }
            case Side -> direction1.m_122434_() != direction2.m_122434_();
        };
    }
}

