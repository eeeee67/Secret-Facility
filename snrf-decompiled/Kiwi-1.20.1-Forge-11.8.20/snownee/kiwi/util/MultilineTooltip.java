/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.components.Tooltip
 *  net.minecraft.network.chat.Component
 *  net.minecraft.network.chat.MutableComponent
 *  org.jetbrains.annotations.Nullable
 */
package snownee.kiwi.util;

import java.util.List;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import org.jetbrains.annotations.Nullable;

public class MultilineTooltip {
    public static Tooltip create(List<Component> components) {
        return MultilineTooltip.create(components, components);
    }

    public static Tooltip create(List<Component> components, @Nullable List<Component> narration) {
        return Tooltip.m_257563_((Component)MultilineTooltip.compose(components), (Component)(narration == null ? null : MultilineTooltip.compose(narration)));
    }

    private static Component compose(List<Component> components) {
        if (components.isEmpty()) {
            return Component.m_237119_();
        }
        if (components.size() == 1) {
            return components.get(0);
        }
        MutableComponent linebreak = Component.m_237113_((String)"\n");
        return (Component)components.stream().skip(1L).reduce(components.get(0).m_6881_(), (arg_0, arg_1) -> MultilineTooltip.lambda$compose$0((Component)linebreak, arg_0, arg_1), (arg_0, arg_1) -> MultilineTooltip.lambda$compose$1((Component)linebreak, arg_0, arg_1));
    }

    private static /* synthetic */ MutableComponent lambda$compose$1(Component linebreak, MutableComponent a, MutableComponent b) {
        return a.m_7220_(linebreak).m_7220_((Component)b);
    }

    private static /* synthetic */ MutableComponent lambda$compose$0(Component linebreak, MutableComponent a, Component b) {
        return a.m_7220_(linebreak).m_7220_(b);
    }
}

