/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.systems.RenderSystem
 *  com.mojang.blaze3d.vertex.BufferBuilder
 *  com.mojang.blaze3d.vertex.PoseStack
 *  com.mojang.blaze3d.vertex.Tesselator
 *  net.minecraft.client.ComponentCollector
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.Font
 *  net.minecraft.client.gui.Font$DisplayMode
 *  net.minecraft.client.renderer.MultiBufferSource
 *  net.minecraft.client.renderer.MultiBufferSource$BufferSource
 *  net.minecraft.locale.Language
 *  net.minecraft.network.chat.Component
 *  net.minecraft.network.chat.ComponentContents
 *  net.minecraft.network.chat.FormattedText
 *  net.minecraft.network.chat.FormattedText$StyledContentConsumer
 *  net.minecraft.network.chat.Style
 *  net.minecraft.util.FormattedCharSink
 *  net.minecraft.util.Mth
 *  net.minecraft.util.StringDecomposer
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 */
package team.creative.creativecore.client.render.text;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.Tesselator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import net.minecraft.client.ComponentCollector;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.locale.Language;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentContents;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.network.chat.Style;
import net.minecraft.util.FormattedCharSink;
import net.minecraft.util.Mth;
import net.minecraft.util.StringDecomposer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import team.creative.creativecore.CreativeCore;
import team.creative.creativecore.client.render.text.Linebreaker;
import team.creative.creativecore.client.render.text.WidthLimitedCharSink;
import team.creative.creativecore.common.gui.Align;
import team.creative.creativecore.common.gui.VAlign;
import team.creative.creativecore.common.util.text.AdvancedComponentHelper;
import team.creative.creativecore.common.util.text.content.AdvancedContent;
import team.creative.creativecore.common.util.text.content.AdvancedContentConsumer;
import team.creative.creativecore.common.util.text.content.AdvancedFormattedText;
import team.creative.creativecore.common.util.type.list.SingletonList;

public class CompiledText {
    public static final CompiledText EMPTY = new CompiledText(0, 0){
        {
            this.original = Collections.EMPTY_LIST;
            this.lines = Collections.EMPTY_LIST;
        }

        @Override
        public void setText(Component component) {
        }

        @Override
        public void setText(List<Component> components) {
        }

        @Override
        protected void compile() {
        }

        @Override
        public int getTotalHeight() {
            return 0;
        }

        @Override
        @OnlyIn(value=Dist.CLIENT)
        public void render(PoseStack stack) {
        }
    };
    private int maxWidth;
    private int maxHeight;
    private int usedWidth;
    private int usedHeight;
    private int lineSpacing = 2;
    private boolean shadow = true;
    private int defaultColor = -1;
    private Align align = Align.LEFT;
    private VAlign valign = VAlign.TOP;
    protected List<CompiledLine> lines;
    protected List<Component> original;

    private static int width(FormattedText text) {
        if (text instanceof AdvancedFormattedText) {
            AdvancedFormattedText adv = (AdvancedFormattedText)text;
            return adv.width(AdvancedComponentHelper.SPLITTER.width, Style.f_131099_);
        }
        return Mth.m_14167_((float)AdvancedComponentHelper.SPLITTER.m_92384_(text));
    }

    private static int lineHeight(FormattedText text) {
        Component comp;
        ComponentContents componentContents;
        if (text instanceof AdvancedContent) {
            AdvancedContent adv = (AdvancedContent)text;
            return adv.height();
        }
        if (text instanceof Component && (componentContents = (comp = (Component)text).m_214077_()) instanceof AdvancedContent) {
            AdvancedContent adv = (AdvancedContent)componentContents;
            return adv.height();
        }
        return AdvancedComponentHelper.SPLITTER.lineHeight;
    }

    public CompiledText(int width, int height) {
        this.maxWidth = width;
        this.maxHeight = height;
        this.setText(Collections.EMPTY_LIST);
    }

    public void setMaxHeight(int height) {
        this.maxHeight = height;
    }

    public void setDimension(int width, int height) {
        this.maxWidth = width;
        this.maxHeight = height;
        this.compile();
    }

    public int getMaxWidht() {
        return this.maxWidth;
    }

    public int getMaxHeight() {
        return this.maxHeight;
    }

    public void setDefaultColor(int color) {
        this.defaultColor = color;
    }

    public void setShadow(boolean shadow) {
        this.shadow = shadow;
    }

    public void setAlign(Align align) {
        this.align = align;
    }

    public void setVAlign(VAlign valign) {
        this.valign = valign;
    }

    public void setText(Component component) {
        this.setText(new SingletonList<Component>(component));
    }

    public void setText(List<Component> components) {
        this.original = components;
        this.compile();
    }

    protected void compile() {
        if (CreativeCore.loader().getOverallSide().isServer()) {
            return;
        }
        ArrayList<Component> copy = new ArrayList<Component>();
        for (Component component : this.original) {
            copy.add(AdvancedComponentHelper.copy(component));
        }
        this.lines = new ArrayList<CompiledLine>();
        this.compileNext(null, true, copy);
    }

    @OnlyIn(value=Dist.CLIENT)
    private CompiledLine compileNext(CompiledLine currentLine, boolean newLine, List<? extends FormattedText> components) {
        for (FormattedText formattedText : components) {
            if (newLine) {
                currentLine = new CompiledLine();
                this.lines.add(currentLine);
            }
            currentLine = this.compileNext(currentLine, formattedText);
        }
        return currentLine;
    }

    @OnlyIn(value=Dist.CLIENT)
    private CompiledLine compileNext(CompiledLine currentLine, boolean newLine, FormattedText component) {
        if (newLine) {
            currentLine = new CompiledLine();
            this.lines.add(currentLine);
        }
        return this.compileNext(currentLine, component);
    }

    private CompiledLine compileNext(CompiledLine currentLine, FormattedText component) {
        FormattedText next;
        ArrayList siblings = null;
        if (component instanceof Component && !((Component)component).m_7360_().isEmpty()) {
            siblings = new ArrayList(((Component)component).m_7360_());
            ((Component)component).m_7360_().clear();
        }
        if ((next = currentLine.add(component)) != null) {
            currentLine = new CompiledLine();
            this.lines.add(currentLine);
            currentLine = this.compileNext(currentLine, false, next);
        }
        if (siblings != null) {
            currentLine = this.compileNext(currentLine, false, siblings);
        }
        return currentLine;
    }

    @OnlyIn(value=Dist.CLIENT)
    public int getTotalHeight() {
        int height = -this.lineSpacing;
        for (CompiledLine line : this.lines) {
            height += line.height + this.lineSpacing;
        }
        return height;
    }

    @OnlyIn(value=Dist.CLIENT)
    public void render(PoseStack stack) {
        if (this.lines == null) {
            return;
        }
        this.usedWidth = 0;
        this.usedHeight = -this.lineSpacing;
        int totalHeight = this.getTotalHeight();
        stack.m_85836_();
        float y = Math.max(0, switch (this.valign) {
            case VAlign.CENTER -> this.maxHeight / 2 - totalHeight / 2;
            case VAlign.BOTTOM -> this.maxHeight - totalHeight;
            default -> 0;
        });
        stack.m_252880_(0.0f, y, 0.0f);
        this.usedHeight += (int)y;
        for (CompiledLine line : this.lines) {
            switch (this.align) {
                case CENTER: {
                    int x = this.maxWidth / 2 - line.width / 2;
                    stack.m_252880_((float)x, 0.0f, 0.0f);
                    line.render(stack);
                    stack.m_252880_((float)(-x), 0.0f, 0.0f);
                    this.usedWidth = Math.max(this.usedWidth, this.maxWidth);
                    break;
                }
                case RIGHT: {
                    int x = this.maxWidth - line.width;
                    stack.m_252880_((float)x, 0.0f, 0.0f);
                    line.render(stack);
                    stack.m_252880_((float)(-x), 0.0f, 0.0f);
                    this.usedWidth = Math.max(this.usedWidth, this.maxWidth);
                    break;
                }
                default: {
                    line.render(stack);
                    this.usedWidth = Math.max(this.usedWidth, line.width);
                }
            }
            int height = line.height + this.lineSpacing;
            stack.m_252880_(0.0f, (float)height, 0.0f);
            this.usedHeight += height;
            if (this.usedHeight <= this.maxHeight) continue;
            break;
        }
        stack.m_85849_();
        RenderSystem.enableBlend();
    }

    @OnlyIn(value=Dist.CLIENT)
    public FormattedTextSplit splitByWidth(FormattedText text, int width, Style style, final boolean force) {
        final WidthLimitedCharSink charSink = new WidthLimitedCharSink(width, Minecraft.m_91087_().f_91062_.m_92865_());
        final ComponentCollector head = new ComponentCollector();
        final ComponentCollector tail = new ComponentCollector();
        if (text instanceof Component) {
            Component comp = (Component)text;
            AdvancedComponentHelper.visit(comp, new AdvancedContentConsumer(){

                public Optional accept(Style style, AdvancedContent content) {
                    if (charSink.accept(style, content) || force) {
                        head.m_90675_(content.asText());
                    } else {
                        tail.m_90675_(content.asText());
                    }
                    return Optional.empty();
                }

                public Optional m_7164_(Style style, String text) {
                    charSink.resetPosition();
                    if (!StringDecomposer.m_14346_((String)text, (Style)style, (FormattedCharSink)charSink)) {
                        Linebreaker breaker = charSink.lastBreaker();
                        if (force || breaker != null) {
                            String sTail;
                            String sHead;
                            if (breaker != null) {
                                int pos = charSink.lastBreakerPos();
                                sHead = text.substring(0, pos + (breaker.includeChar && breaker.head ? 1 : 0));
                                sTail = text.substring(pos + (breaker.includeChar && !breaker.head ? 0 : 1));
                            } else {
                                sHead = text.substring(0, charSink.getPosition());
                                sTail = text.substring(charSink.getPosition());
                            }
                            if (!sHead.isEmpty()) {
                                head.m_90675_(FormattedText.m_130762_((String)sHead, (Style)style));
                            }
                            if (!sTail.isEmpty()) {
                                tail.m_90675_(FormattedText.m_130762_((String)sTail, (Style)style));
                            }
                        } else {
                            tail.m_90675_(FormattedText.m_130762_((String)text, (Style)style));
                        }
                    } else if (!text.isEmpty()) {
                        head.m_90675_(FormattedText.m_130762_((String)text, (Style)style));
                    }
                    return Optional.empty();
                }
            }, style);
        } else {
            text.m_7451_((FormattedText.StyledContentConsumer)new FormattedText.StyledContentConsumer<FormattedText>(){

                public Optional<FormattedText> m_7164_(Style style, String text) {
                    charSink.resetPosition();
                    if (!StringDecomposer.m_14346_((String)text, (Style)style, (FormattedCharSink)charSink)) {
                        Linebreaker breaker = charSink.lastBreaker();
                        if (force || breaker != null) {
                            String sTail;
                            String sHead;
                            if (breaker != null) {
                                int pos = charSink.lastBreakerPos();
                                sHead = text.substring(0, pos + (breaker.includeChar && breaker.head ? 1 : 0));
                                sTail = text.substring(pos + (breaker.includeChar && !breaker.head ? 0 : 1));
                            } else {
                                sHead = text.substring(0, charSink.getPosition());
                                sTail = text.substring(charSink.getPosition());
                            }
                            if (!sHead.isEmpty()) {
                                head.m_90675_(FormattedText.m_130762_((String)sHead, (Style)style));
                            }
                            if (!sTail.isEmpty()) {
                                tail.m_90675_(FormattedText.m_130762_((String)sTail, (Style)style));
                            }
                        } else {
                            tail.m_90675_(FormattedText.m_130762_((String)text, (Style)style));
                        }
                    } else if (!text.isEmpty()) {
                        head.m_90675_(FormattedText.m_130762_((String)text, (Style)style));
                    }
                    return Optional.empty();
                }
            }, style);
        }
        FormattedText headText = head.m_90674_();
        FormattedText tailText = tail.m_90674_();
        if (headText == null && tailText == null) {
            return null;
        }
        return new FormattedTextSplit(headText, tailText);
    }

    @OnlyIn(value=Dist.CLIENT)
    public int getTotalWidth() {
        return this.calculateWidth(0, true, this.original);
    }

    @OnlyIn(value=Dist.CLIENT)
    private int calculateWidth(int width, boolean newLine, List<? extends FormattedText> components) {
        for (FormattedText formattedText : components) {
            int result = CompiledText.width(formattedText);
            if (newLine) {
                width = Math.max(width, result);
                continue;
            }
            width += result;
        }
        return width;
    }

    public CompiledText copy() {
        CompiledText copy = new CompiledText(this.maxWidth, this.maxHeight);
        copy.align = this.align;
        copy.valign = this.valign;
        copy.defaultColor = this.defaultColor;
        copy.lineSpacing = this.lineSpacing;
        copy.shadow = this.shadow;
        ArrayList<Component> components = new ArrayList<Component>();
        for (Component component : this.original) {
            components.add((Component)component.m_6881_());
        }
        copy.setText(components);
        return copy;
    }

    public static CompiledText createAnySize() {
        return new CompiledText(Integer.MAX_VALUE, Integer.MAX_VALUE);
    }

    public boolean contains(String search) {
        for (CompiledLine line : this.lines) {
            if (!line.contains(search)) continue;
            return true;
        }
        return false;
    }

    public int getUsedWidth() {
        return this.usedWidth;
    }

    public int getUsedHeight() {
        return this.usedHeight;
    }

    public class CompiledLine {
        private final List<FormattedText> components = new ArrayList<FormattedText>();
        private int height = 0;
        private int width = 0;

        public boolean contains(String search) {
            for (FormattedText text : this.components) {
                if (!text.getString().contains(search)) continue;
                return true;
            }
            return false;
        }

        @OnlyIn(value=Dist.CLIENT)
        public void render(PoseStack pose) {
            Font font = Minecraft.m_91087_().f_91062_;
            int xOffset = 0;
            MultiBufferSource.BufferSource renderType = MultiBufferSource.m_109898_((BufferBuilder)Tesselator.m_85913_().m_85915_());
            for (FormattedText text : this.components) {
                int height = CompiledText.lineHeight(text);
                int width = CompiledText.width(text);
                int yOffset = 0;
                if (height < this.height) {
                    yOffset = (this.height - height) / 2;
                }
                pose.m_85836_();
                pose.m_252880_((float)xOffset, (float)yOffset, 0.0f);
                if (text instanceof AdvancedFormattedText) {
                    AdvancedFormattedText adv = (AdvancedFormattedText)text;
                    adv.render(pose, CompiledText.this.defaultColor);
                } else {
                    font.m_272191_(Language.m_128107_().m_5536_(text), 0.0f, 0.0f, CompiledText.this.defaultColor, CompiledText.this.shadow, pose.m_85850_().m_252922_(), (MultiBufferSource)renderType, Font.DisplayMode.NORMAL, 0, 0xF000F0);
                    renderType.m_109911_();
                }
                pose.m_85849_();
                xOffset += width;
            }
        }

        @OnlyIn(value=Dist.CLIENT)
        public void updateDimension(int width, int height) {
            this.width = Math.max(width, this.width);
            this.height = Math.max(height, this.height);
        }

        public FormattedText add(FormattedText component) {
            int remainingWidth = CompiledText.this.maxWidth - this.width;
            int textWidth = CompiledText.width(component);
            if (remainingWidth >= textWidth) {
                Component comp;
                ComponentContents componentContents;
                if (component instanceof Component && (componentContents = (comp = (Component)component).m_214077_()) instanceof AdvancedContent) {
                    AdvancedContent adv = (AdvancedContent)componentContents;
                    this.components.add(adv.asText());
                } else {
                    this.components.add(component);
                }
                this.updateDimension(this.width + textWidth, CompiledText.lineHeight(component));
                return null;
            }
            FormattedTextSplit split = CompiledText.this.splitByWidth(component, remainingWidth, Style.f_131099_, this.width == 0);
            if (split != null && (split.head != null || this.width == 0)) {
                if (split.head != null) {
                    this.updateDimension(this.width + CompiledText.width(split.head), CompiledText.lineHeight(split.head));
                    this.components.add(split.head);
                    return split.tail;
                }
                this.updateDimension(this.width + CompiledText.width(split.tail), CompiledText.lineHeight(split.tail));
                this.components.add(split.tail);
                return null;
            }
            if (this.width == 0) {
                return null;
            }
            return component;
        }
    }

    public record FormattedTextSplit(FormattedText head, FormattedText tail) {
    }
}

