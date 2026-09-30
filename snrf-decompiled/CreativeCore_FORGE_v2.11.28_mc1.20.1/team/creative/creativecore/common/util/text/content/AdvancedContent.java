/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.StringSplitter$WidthProvider
 *  net.minecraft.network.chat.ComponentContents
 *  net.minecraft.network.chat.FormattedText
 *  net.minecraft.network.chat.Style
 */
package team.creative.creativecore.common.util.text.content;

import java.util.Optional;
import net.minecraft.client.StringSplitter;
import net.minecraft.network.chat.ComponentContents;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.network.chat.Style;
import team.creative.creativecore.common.util.text.content.AdvancedContentConsumer;

public interface AdvancedContent
extends ComponentContents {
    default public <T> Optional<T> visit(AdvancedContentConsumer<T> consumer, Style style) {
        return consumer.accept(style, this);
    }

    public int width(StringSplitter.WidthProvider var1, Style var2);

    public int height();

    public FormattedText asText();
}

