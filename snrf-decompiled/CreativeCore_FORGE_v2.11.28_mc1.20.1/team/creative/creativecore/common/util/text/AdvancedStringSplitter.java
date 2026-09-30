/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.StringSplitter
 *  net.minecraft.client.StringSplitter$WidthProvider
 *  net.minecraft.client.gui.Font
 *  net.minecraft.network.chat.Component
 *  net.minecraft.network.chat.FormattedText
 *  net.minecraft.network.chat.Style
 *  org.apache.commons.lang3.mutable.MutableFloat
 */
package team.creative.creativecore.common.util.text;

import java.util.Objects;
import net.minecraft.client.StringSplitter;
import net.minecraft.client.gui.Font;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.network.chat.Style;
import org.apache.commons.lang3.mutable.MutableFloat;
import team.creative.creativecore.common.util.text.AdvancedComponentHelper;
import team.creative.creativecore.common.util.text.content.AdvancedContent;
import team.creative.creativecore.common.util.text.content.FormattedSingleSink;
import team.creative.creativecore.mixin.StringSplitterAccessor;

public class AdvancedStringSplitter
extends StringSplitter {
    public final StringSplitter.WidthProvider width;
    public final int lineHeight;

    public AdvancedStringSplitter(Font font) {
        super(((StringSplitterAccessor)font.m_92865_()).getWidthProvider());
        this.width = ((StringSplitterAccessor)font.m_92865_()).getWidthProvider();
        Objects.requireNonNull(font);
        this.lineHeight = 9;
    }

    public float m_92384_(FormattedText text) {
        if (text instanceof Component) {
            Component component = (Component)text;
            final MutableFloat mutablefloat = new MutableFloat();
            AdvancedComponentHelper.iterateFormatted(component, Style.f_131099_, new FormattedSingleSink(){

                @Override
                public boolean accept(Style style, AdvancedContent content) {
                    mutablefloat.add((float)content.width(AdvancedStringSplitter.this.width, style));
                    return true;
                }

                @Override
                public boolean m_6411_(int index, Style style, int character) {
                    mutablefloat.add(AdvancedStringSplitter.this.width.m_92515_(character, style));
                    return true;
                }
            });
            return mutablefloat.floatValue();
        }
        return super.m_92384_(text);
    }
}

