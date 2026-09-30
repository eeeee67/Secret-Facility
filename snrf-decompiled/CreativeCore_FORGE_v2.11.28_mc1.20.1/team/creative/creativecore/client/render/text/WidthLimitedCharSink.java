/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.StringSplitter
 *  net.minecraft.client.StringSplitter$WidthProvider
 *  net.minecraft.network.chat.Style
 */
package team.creative.creativecore.client.render.text;

import java.util.Arrays;
import net.minecraft.client.StringSplitter;
import net.minecraft.network.chat.Style;
import team.creative.creativecore.client.render.text.Linebreaker;
import team.creative.creativecore.common.util.text.content.AdvancedContent;
import team.creative.creativecore.common.util.text.content.FormattedSingleSink;
import team.creative.creativecore.mixin.StringSplitterAccessor;

public class WidthLimitedCharSink
implements FormattedSingleSink {
    private final StringSplitter.WidthProvider widthProvider;
    private float maxWidth;
    private int position;
    private final int[] lastPositions = new int[Linebreaker.values().length];

    public WidthLimitedCharSink(float maxWidth, StringSplitter splitter) {
        this.maxWidth = maxWidth;
        this.widthProvider = ((StringSplitterAccessor)splitter).getWidthProvider();
        this.resetPosition();
    }

    @Override
    public boolean m_6411_(int pos, Style style, int character) {
        this.maxWidth -= this.widthProvider.m_92515_(character, style);
        for (int i = 0; i < this.lastPositions.length; ++i) {
            if (!Linebreaker.values()[i].predicate.test(Character.valueOf((char)character))) continue;
            this.lastPositions[i] = this.position;
        }
        if (this.maxWidth >= 0.0f) {
            this.position = pos + Character.charCount(character);
            return true;
        }
        return false;
    }

    @Override
    public boolean accept(Style style, AdvancedContent content) {
        this.maxWidth -= (float)content.width(this.widthProvider, style);
        return this.maxWidth >= 0.0f;
    }

    public int getPosition() {
        return this.position;
    }

    public Linebreaker lastBreaker() {
        for (int i = 0; i < this.lastPositions.length; ++i) {
            if (this.lastPositions[i] == -1) continue;
            return Linebreaker.values()[i];
        }
        return null;
    }

    public int lastBreakerPos() {
        for (int i = 0; i < this.lastPositions.length; ++i) {
            if (this.lastPositions[i] == -1) continue;
            return this.lastPositions[i];
        }
        return this.position;
    }

    public void resetPosition() {
        this.position = 0;
        Arrays.fill(this.lastPositions, -1);
    }
}

