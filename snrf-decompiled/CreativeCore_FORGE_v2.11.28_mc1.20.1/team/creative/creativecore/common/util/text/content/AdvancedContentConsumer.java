/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.chat.FormattedText$StyledContentConsumer
 *  net.minecraft.network.chat.Style
 */
package team.creative.creativecore.common.util.text.content;

import java.util.Optional;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.network.chat.Style;
import team.creative.creativecore.common.util.text.content.AdvancedContent;

public interface AdvancedContentConsumer<T>
extends FormattedText.StyledContentConsumer<T> {
    public Optional<T> accept(Style var1, AdvancedContent var2);

    public Optional<T> m_7164_(Style var1, String var2);
}

