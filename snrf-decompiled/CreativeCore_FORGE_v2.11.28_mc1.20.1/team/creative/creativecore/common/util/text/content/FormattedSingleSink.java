/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.chat.Style
 *  net.minecraft.util.FormattedCharSink
 */
package team.creative.creativecore.common.util.text.content;

import net.minecraft.network.chat.Style;
import net.minecraft.util.FormattedCharSink;
import team.creative.creativecore.common.util.text.content.AdvancedContent;

public interface FormattedSingleSink
extends FormattedCharSink {
    public boolean m_6411_(int var1, Style var2, int var3);

    public boolean accept(Style var1, AdvancedContent var2);
}

