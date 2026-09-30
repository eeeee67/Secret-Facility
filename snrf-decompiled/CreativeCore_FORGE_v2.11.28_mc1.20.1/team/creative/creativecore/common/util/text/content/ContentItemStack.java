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
 *  net.minecraft.world.item.ItemStack
 */
package team.creative.creativecore.common.util.text.content;

import com.mojang.blaze3d.vertex.PoseStack;
import java.util.Optional;
import net.minecraft.client.StringSplitter;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.network.chat.Style;
import net.minecraft.world.item.ItemStack;
import team.creative.creativecore.client.render.GuiRenderHelper;
import team.creative.creativecore.common.util.text.content.AdvancedContent;
import team.creative.creativecore.common.util.text.content.AdvancedFormattedText;

public record ContentItemStack(ItemStack stack) implements AdvancedContent
{
    public <T> Optional<T> m_213724_(FormattedText.StyledContentConsumer<T> consumer, Style style) {
        return this.stack.m_41786_().m_7451_(consumer, style);
    }

    public <T> Optional<T> m_213874_(FormattedText.ContentConsumer<T> consumer) {
        return this.stack.m_41786_().m_5651_(consumer);
    }

    @Override
    public int width(StringSplitter.WidthProvider widthProvider, Style style) {
        return 14;
    }

    @Override
    public int height() {
        return 8;
    }

    @Override
    public FormattedText asText() {
        return new ContentItemStackText(this);
    }

    private record ContentItemStackText(ContentItemStack content) implements AdvancedFormattedText
    {
        @Override
        public int width(StringSplitter.WidthProvider widthProvider, Style style) {
            return this.content.width(widthProvider, style);
        }

        @Override
        public int height() {
            return this.content.height();
        }

        @Override
        public void render(PoseStack pose, int defaultColor) {
            pose.m_85836_();
            pose.m_252880_(0.0f, -2.0f, 10.0f);
            pose.m_85841_(0.8f, 0.8f, 0.8f);
            GuiRenderHelper.drawItemStack(pose, this.content.stack, 1.0f);
            pose.m_85849_();
        }
    }
}

