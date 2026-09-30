/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.PoseStack
 *  net.minecraft.client.StringSplitter$WidthProvider
 *  net.minecraft.network.chat.FormattedText
 *  net.minecraft.network.chat.FormattedText$ContentConsumer
 *  net.minecraft.network.chat.FormattedText$StyledContentConsumer
 *  net.minecraft.network.chat.Style
 */
package team.creative.creativecore.common.util.text.content;

import com.mojang.blaze3d.vertex.PoseStack;
import java.util.Optional;
import net.minecraft.client.StringSplitter;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.network.chat.Style;

public interface AdvancedFormattedText
extends FormattedText {
    default public <T> Optional<T> m_5651_(FormattedText.ContentConsumer<T> consumer) {
        return Optional.empty();
    }

    default public <T> Optional<T> m_7451_(FormattedText.StyledContentConsumer<T> consumer, Style style) {
        return Optional.empty();
    }

    public int width(StringSplitter.WidthProvider var1, Style var2);

    public int height();

    public void render(PoseStack var1, int var2);
}

