/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  com.jozufozu.flywheel.util.transform.TransformStack
 *  com.mojang.blaze3d.platform.Lighting
 *  com.mojang.blaze3d.platform.Window
 *  com.mojang.blaze3d.systems.RenderSystem
 *  com.mojang.blaze3d.vertex.PoseStack
 *  com.mojang.math.Axis
 *  com.simibubi.create.AllBlocks
 *  com.simibubi.create.AllSoundEvents
 *  com.simibubi.create.content.trains.bogey.AbstractBogeyBlock
 *  com.simibubi.create.content.trains.bogey.BogeySizes$BogeySize
 *  com.simibubi.create.content.trains.bogey.BogeyStyle
 *  com.simibubi.create.foundation.gui.AbstractSimiScreen
 *  com.simibubi.create.foundation.gui.AllGuiTextures
 *  com.simibubi.create.foundation.gui.AllIcons
 *  com.simibubi.create.foundation.gui.element.GuiGameElement
 *  com.simibubi.create.foundation.gui.element.ScreenElement
 *  com.simibubi.create.foundation.gui.widget.IconButton
 *  com.simibubi.create.foundation.gui.widget.Indicator$State
 *  com.simibubi.create.foundation.gui.widget.Label
 *  com.simibubi.create.foundation.gui.widget.ScrollInput
 *  com.simibubi.create.foundation.gui.widget.SelectionScrollInput
 *  com.simibubi.create.foundation.gui.widget.TooltipArea
 *  com.simibubi.create.foundation.utility.AnimationTickHolder
 *  com.simibubi.create.foundation.utility.Components
 *  com.simibubi.create.foundation.utility.Pair
 *  net.minecraft.ChatFormatting
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.GuiGraphics
 *  net.minecraft.client.gui.components.Button$OnPress
 *  net.minecraft.client.gui.components.Renderable
 *  net.minecraft.client.gui.components.events.GuiEventListener
 *  net.minecraft.client.renderer.MultiBufferSource
 *  net.minecraft.client.renderer.MultiBufferSource$BufferSource
 *  net.minecraft.client.renderer.texture.OverlayTexture
 *  net.minecraft.client.resources.sounds.SimpleSoundInstance
 *  net.minecraft.client.resources.sounds.SoundInstance
 *  net.minecraft.core.Direction$Axis
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.network.chat.Component
 *  net.minecraft.network.chat.FormattedText
 *  net.minecraft.network.chat.MutableComponent
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.sounds.SoundEvent
 *  net.minecraft.util.Mth
 *  net.minecraft.world.level.LevelAccessor
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.block.state.properties.Property
 *  org.joml.Quaternionf
 *  org.joml.Quaternionfc
 */
package com.railwayteam.railways.content.bogey_menu;

import com.google.common.collect.ImmutableList;
import com.jozufozu.flywheel.util.transform.TransformStack;
import com.mojang.blaze3d.platform.Lighting;
import com.mojang.blaze3d.platform.Window;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.railwayteam.railways.api.bogeymenu.v0.entry.BogeyEntry;
import com.railwayteam.railways.api.bogeymenu.v0.entry.CategoryEntry;
import com.railwayteam.railways.content.bogey_menu.components.BogeyMenuButton;
import com.railwayteam.railways.content.bogey_menu.handler.BogeyMenuHandlerClient;
import com.railwayteam.railways.impl.bogeymenu.v0.BogeyMenuManagerImpl;
import com.railwayteam.railways.registry.CRGuiTextures;
import com.railwayteam.railways.registry.CRIcons;
import com.railwayteam.railways.registry.CRPackets;
import com.railwayteam.railways.util.client.ClientTextUtils;
import com.railwayteam.railways.util.packet.BogeyStyleSelectionPacket;
import com.simibubi.create.AllBlocks;
import com.simibubi.create.AllSoundEvents;
import com.simibubi.create.content.trains.bogey.AbstractBogeyBlock;
import com.simibubi.create.content.trains.bogey.BogeySizes;
import com.simibubi.create.content.trains.bogey.BogeyStyle;
import com.simibubi.create.foundation.gui.AbstractSimiScreen;
import com.simibubi.create.foundation.gui.AllGuiTextures;
import com.simibubi.create.foundation.gui.AllIcons;
import com.simibubi.create.foundation.gui.element.GuiGameElement;
import com.simibubi.create.foundation.gui.element.ScreenElement;
import com.simibubi.create.foundation.gui.widget.IconButton;
import com.simibubi.create.foundation.gui.widget.Indicator;
import com.simibubi.create.foundation.gui.widget.Label;
import com.simibubi.create.foundation.gui.widget.ScrollInput;
import com.simibubi.create.foundation.gui.widget.SelectionScrollInput;
import com.simibubi.create.foundation.gui.widget.TooltipArea;
import com.simibubi.create.foundation.utility.AnimationTickHolder;
import com.simibubi.create.foundation.utility.Components;
import com.simibubi.create.foundation.utility.Pair;
import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Renderable;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.Mth;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import org.joml.Quaternionf;
import org.joml.Quaternionfc;

public class BogeyMenuScreen
extends AbstractSimiScreen {
    private final CRGuiTextures background = CRGuiTextures.BOGEY_MENU;
    private final List<Component> categoryComponentList = BogeyMenuManagerImpl.CATEGORIES.stream().map(CategoryEntry::getName).toList();
    private CategoryEntry selectedCategory = BogeyMenuManagerImpl.CATEGORIES.get(0);
    private int categoryIndex = 0;
    BogeyEntry[] bogeyList = new BogeyEntry[6];
    BogeyMenuButton[] bogeyMenuButtons = new BogeyMenuButton[6];
    BogeyEntry selectedBogey;
    private float scrollOffs;
    private boolean scrolling;
    private int ticksOpen;
    private boolean soundPlayed;
    private TooltipArea longBogeyTooltipArea;
    private IconButton favouriteButton;

    protected void m_7856_() {
        this.setWindowSize(this.background.width, this.background.height);
        super.m_7856_();
        this.m_169413_();
        int x = this.guiLeft;
        int y = this.guiTop;
        for (int i = 0; i < 6; ++i) {
            this.bogeyMenuButtons[i] = new BogeyMenuButton(x + 19, y + 41 + i * 18, 82, 17, this.bogeySelection(i));
            this.m_142416_((GuiEventListener)this.bogeyMenuButtons[i]);
        }
        this.setupList(this.selectedCategory);
        this.selectedBogey = this.selectedCategory.getBogeyEntryList().get(0);
        this.scrollOffs = 0.0f;
        this.scrollTo(0.0f);
        Label categoryLabel = new Label(x + 14, y + 25, Components.immutableEmpty()).withShadow();
        ScrollInput categoryScrollInput = new SelectionScrollInput(x + 9, y + 20, 77, 18).forOptions(this.categoryComponentList).writingTo(categoryLabel).setState(this.categoryIndex).calling(categoryIndex -> {
            this.scrollOffs = 0.0f;
            this.scrollTo(0.0f);
            this.categoryIndex = categoryIndex;
            this.selectedCategory = BogeyMenuManagerImpl.CATEGORIES.get((int)categoryIndex);
            this.setupList(this.selectedCategory);
            this.selectedBogey = !this.selectedCategory.getBogeyEntryList().isEmpty() ? this.selectedCategory.getBogeyEntryList().get(0) : null;
        });
        this.m_142416_((GuiEventListener)categoryLabel);
        this.m_142416_((GuiEventListener)categoryScrollInput);
        this.favouriteButton = new IconButton(x + this.background.width - 167, y + this.background.height - 49, (ScreenElement)CRIcons.I_FAVORITE);
        this.favouriteButton.withCallback(this::onFavorite);
        this.m_142416_((GuiEventListener)this.favouriteButton);
        IconButton closeButton = new IconButton(x + this.background.width - 33, y + this.background.height - 24, (ScreenElement)AllIcons.I_CONFIRM);
        closeButton.withCallback(this::onMenuClose);
        this.m_142416_((GuiEventListener)closeButton);
        String[] gaugeText = new String[]{"narrow", "standard", "wide"};
        for (int i = 0; i < 3; ++i) {
            this.m_169394_((Renderable)new TooltipArea(x + 163 + i * 18, y + 135, 18, 18).withTooltip((List)ImmutableList.of((Object)Component.m_237115_((String)"railways.gui.bogey_menu.gauge_description").m_130938_(s -> s.m_178520_(5476833)), (Object)Component.m_237115_((String)("railways.gui.bogey_menu." + gaugeText[i] + "_gauge")).m_130940_(ChatFormatting.GRAY))));
        }
        this.longBogeyTooltipArea = new TooltipArea(x + 122, y + 20, 136, 18);
        this.m_169394_((Renderable)this.longBogeyTooltipArea);
    }

    protected void renderWindow(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
        PoseStack ms = guiGraphics.m_280168_();
        int x = this.guiLeft;
        int y = this.guiTop;
        this.background.render(guiGraphics, x, y, 512, 512);
        MutableComponent header = Component.m_237115_((String)"railways.gui.bogey_menu.title");
        int halfWidth = this.background.width / 2;
        int halfHeaderWidth = this.f_96547_.m_92852_((FormattedText)header) / 2;
        guiGraphics.m_280614_(this.f_96547_, (Component)header, x + halfWidth - halfHeaderWidth, y + 4, 5776420, false);
        ms.m_85836_();
        TransformStack msr = TransformStack.cast((PoseStack)ms);
        ((TransformStack)((TransformStack)((TransformStack)((TransformStack)msr.pushPose()).translate((double)(x + this.background.width + 4), (double)(y + this.background.height + 4), 100.0)).scale(40.0f)).rotateX(-22.0)).rotateY(63.0);
        GuiGameElement.of((BlockState)AllBlocks.RAILWAY_CASING.getDefaultState()).render(guiGraphics);
        ms.m_85849_();
        int scrollBarPos = (int)(41.0f + 92.0f * this.scrollOffs);
        CRGuiTextures barTexture = this.canScroll() ? CRGuiTextures.BOGEY_MENU_SCROLL_BAR : CRGuiTextures.BOGEY_MENU_SCROLL_BAR_DISABLED;
        barTexture.render(guiGraphics, x + 11, y + scrollBarPos, 512, 512);
        for (int i = 0; i < 6; ++i) {
            BogeyEntry bogeyEntry = this.bogeyList[i];
            if (bogeyEntry == null) continue;
            ResourceLocation icon = bogeyEntry.iconLocation();
            if (icon != null) {
                this.renderIcon(guiGraphics, ms, icon, x + 20, y + 42 + i * 18);
            }
            Component bogeyName = ClientTextUtils.getComponentWithWidthCutoff(bogeyEntry.bogeyStyle().displayName, 55);
            guiGraphics.m_280430_(this.f_96547_, bogeyName, x + 40, y + 46 + i * 18, 0xFFFFFF);
        }
        if (this.selectedBogey != null) {
            Component displayName = this.selectedBogey.bogeyStyle().displayName;
            Component bogeyName = ClientTextUtils.getComponentWithWidthCutoff(displayName, 126);
            guiGraphics.m_280653_(this.f_96547_, bogeyName, x + 190, y + 25, 0xFFFFFF);
            if (this.f_96547_.m_92852_((FormattedText)displayName) > 126) {
                this.longBogeyTooltipArea.withTooltip((List)ImmutableList.of((Object)displayName));
                this.longBogeyTooltipArea.f_93624_ = true;
            } else {
                this.longBogeyTooltipArea.f_93624_ = false;
            }
            Indicator.State[] states = BogeyMenuHandlerClient.getTrackCompat(this.selectedBogey);
            for (int i = 0; i < 3; ++i) {
                AllGuiTextures indicator = switch (states[i]) {
                    default -> throw new IncompatibleClassChangeError();
                    case Indicator.State.ON -> AllGuiTextures.INDICATOR_WHITE;
                    case Indicator.State.OFF -> AllGuiTextures.INDICATOR;
                    case Indicator.State.RED -> AllGuiTextures.INDICATOR_RED;
                    case Indicator.State.YELLOW -> AllGuiTextures.INDICATOR_YELLOW;
                    case Indicator.State.GREEN -> AllGuiTextures.INDICATOR_GREEN;
                };
                indicator.render(guiGraphics, x + 163 + i * 18, y + 128);
            }
            BogeyStyle style = this.selectedBogey.bogeyStyle();
            float bogeyScale = this.selectedBogey.scale();
            List<Pair<BogeyStyle, BogeySizes.BogeySize>> renderCycle = BogeyMenuHandlerClient.getRenderCycle(style);
            Pair<BogeyStyle, BogeySizes.BogeySize> renderPair = renderCycle.get(this.ticksOpen / 40 % renderCycle.size());
            BogeyStyle renderStyle = (BogeyStyle)renderPair.getFirst();
            BogeySizes.BogeySize renderSize = (BogeySizes.BogeySize)renderPair.getSecond();
            if (BogeyMenuManagerImpl.SIZES_TO_SCALE.containsKey(renderPair)) {
                bogeyScale = BogeyMenuManagerImpl.SIZES_TO_SCALE.get(renderPair).floatValue();
            }
            Block renderBlock = style.getBlockOfSize(renderSize);
            BlockState bogeyState = (BlockState)renderBlock.m_49966_().m_61124_((Property)AbstractBogeyBlock.AXIS, (Comparable)Direction.Axis.Z);
            if (this.f_96541_ == null || !(renderBlock instanceof AbstractBogeyBlock)) {
                return;
            }
            AbstractBogeyBlock bogeyBlock = (AbstractBogeyBlock)renderBlock;
            float defaultScale = 23.0f;
            float scalePercentage = bogeyScale / defaultScale;
            ms.m_85836_();
            PoseStack modelViewStack = RenderSystem.getModelViewStack();
            modelViewStack.m_85836_();
            modelViewStack.m_252880_(18.0f * scalePercentage, 6.0f * scalePercentage, 0.0f);
            modelViewStack.m_85837_((double)x + 189.5, (double)(y + 86), 1500.0);
            modelViewStack.m_85841_(1.0f, 1.0f, -1.0f);
            RenderSystem.applyModelViewMatrix();
            ms.m_252880_(0.0f, 0.0f, 1000.0f);
            ms.m_85841_(bogeyScale, bogeyScale, bogeyScale);
            Quaternionf zRot = Axis.f_252403_.m_252977_(180.0f);
            Quaternionf xRot = Axis.f_252529_.m_252977_(-20.0f);
            Quaternionf yRot = Axis.f_252436_.m_252977_(45.0f);
            zRot.mul((Quaternionfc)xRot);
            zRot.mul((Quaternionfc)yRot);
            ms.m_252781_(zRot);
            Lighting.m_166384_();
            Minecraft mc = Minecraft.m_91087_();
            MultiBufferSource.BufferSource bufferSource = mc.m_91269_().m_110104_();
            int light = 0xF000F0;
            int overlay = OverlayTexture.f_118083_;
            float wheelAngle = -3.0f * AnimationTickHolder.getRenderTime((LevelAccessor)this.f_96541_.f_91073_);
            this.f_96541_.m_91289_().m_110912_(bogeyState, ms, (MultiBufferSource)bufferSource, light, overlay);
            bogeyBlock.render(bogeyState, wheelAngle, ms, partialTicks, (MultiBufferSource)bufferSource, light, overlay, renderStyle, new CompoundTag());
            bufferSource.m_109911_();
            modelViewStack.m_85849_();
            RenderSystem.applyModelViewMatrix();
            ms.m_85849_();
            double x0 = x + 120;
            double y0 = y + 48;
            double w = 140.0;
            double h = 77.0;
            double bottom = y0 + h;
            Window window = mc.m_91268_();
            double scale = window.m_85449_();
            RenderSystem.clearDepth((double)0.86);
            RenderSystem.enableScissor((int)((int)(x0 * scale)), (int)(window.m_85442_() - (int)(bottom * scale)), (int)((int)(w * scale)), (int)((int)(h * scale)));
            RenderSystem.clear((int)256, (boolean)false);
            RenderSystem.disableScissor();
            RenderSystem.clearDepth((double)1.0);
        }
    }

    private void renderIcon(GuiGraphics guiGraphics, PoseStack ms, ResourceLocation icon, int x, int y) {
        ms.m_85836_();
        guiGraphics.m_280398_(icon, x, y, 0, 0.0f, 0.0f, 16, 16, 16, 16);
        ms.m_85849_();
    }

    private void setupList(CategoryEntry categoryEntry) {
        this.setupList(categoryEntry, 0);
    }

    private void setupList(CategoryEntry categoryEntry, int offset) {
        List<BogeyEntry> bogies = categoryEntry.getBogeyEntryList();
        for (int i = 0; i < 6; ++i) {
            if (i < bogies.size()) {
                this.bogeyList[i] = bogies.get(i + offset);
                this.bogeyMenuButtons[i].f_93623_ = true;
                continue;
            }
            this.bogeyList[i] = null;
            this.bogeyMenuButtons[i].f_93623_ = false;
        }
    }

    public void m_86600_() {
        ++this.ticksOpen;
        this.soundPlayed = false;
        super.m_86600_();
    }

    public boolean m_6375_(double mouseX, double mouseY, int button) {
        if (button == 0 && this.insideScrollbar(mouseX, mouseY)) {
            this.scrolling = this.canScroll();
            return true;
        }
        return super.m_6375_(mouseX, mouseY, button);
    }

    public boolean m_6348_(double mouseX, double mouseY, int button) {
        if (button == 0) {
            this.scrolling = false;
        }
        return super.m_6348_(mouseX, mouseY, button);
    }

    public boolean m_7979_(double mouseX, double mouseY, int button, double dragX, double dragY) {
        if (!this.scrolling) {
            return super.m_7979_(mouseX, mouseY, button, dragX, dragY);
        }
        int scrollbarLeft = this.guiTop + 41;
        int scrollbarRight = scrollbarLeft + 108;
        float scrollFactor = (float)((mouseY - (double)scrollbarLeft - 7.5) / (double)((float)(scrollbarRight - scrollbarLeft) - 15.0f));
        this.scrollOffs = Mth.m_14036_((float)scrollFactor, (float)0.0f, (float)1.0f);
        this.scrollTo(this.scrollOffs);
        return true;
    }

    public boolean m_6050_(double mouseX, double mouseY, double delta) {
        super.m_6050_(mouseX, mouseY, delta);
        if (!this.canScroll()) {
            return false;
        }
        if (this.insideCategorySelector(mouseX, mouseY)) {
            return false;
        }
        if (this.selectedCategory.getBogeyEntryList().size() < 6) {
            return false;
        }
        double listSize = this.selectedCategory.getBogeyEntryList().size() - 6;
        float scrollFactor = (float)(delta / listSize);
        float oldScrollOffs = this.scrollOffs;
        this.scrollOffs = Mth.m_14036_((float)(this.scrollOffs - scrollFactor), (float)0.0f, (float)1.0f);
        this.scrollTo(this.scrollOffs);
        if (!this.soundPlayed && this.scrollOffs != oldScrollOffs) {
            Minecraft.m_91087_().m_91106_().m_120367_((SoundInstance)SimpleSoundInstance.m_119752_((SoundEvent)AllSoundEvents.SCROLL_VALUE.getMainEvent(), (float)(1.5f + 0.1f * this.scrollOffs)));
        }
        this.soundPlayed = true;
        return true;
    }

    private void scrollTo(float pos) {
        List<BogeyEntry> bogies = this.selectedCategory.getBogeyEntryList();
        float listSize = bogies.size() - 6;
        int index = (int)((double)(pos * listSize) + 0.5);
        this.setupList(this.selectedCategory, index);
    }

    private boolean canScroll() {
        return this.selectedCategory.getBogeyEntryList().size() > 6;
    }

    private boolean insideCategorySelector(double mouseX, double mouseY) {
        int scrollbarLeftX = this.guiLeft + 11;
        int scrollbarTopY = this.guiTop + 20;
        int scrollbarRightX = scrollbarLeftX + 90;
        int scrollbarBottomY = scrollbarTopY + 34;
        return mouseX >= (double)scrollbarLeftX && mouseY >= (double)scrollbarTopY && mouseX < (double)scrollbarRightX && mouseY < (double)scrollbarBottomY;
    }

    private boolean insideScrollbar(double mouseX, double mouseY) {
        int scrollbarLeftX = this.guiLeft + 11;
        int scrollbarTopY = this.guiTop + 41;
        int scrollbarRightX = scrollbarLeftX + 8;
        int scrollbarBottomY = scrollbarTopY + 108;
        return mouseX >= (double)scrollbarLeftX && mouseY >= (double)scrollbarTopY && mouseX < (double)scrollbarRightX && mouseY < (double)scrollbarBottomY;
    }

    private Button.OnPress bogeySelection(int index) {
        return b -> {
            this.selectedBogey = this.bogeyList[index];
            this.updateFavorites();
        };
    }

    private void onFavorite() {
        if (this.selectedBogey != null) {
            BogeyMenuHandlerClient.toggleFavorite(this.selectedBogey.bogeyStyle());
            this.updateFavorites();
        }
    }

    private void updateFavorites() {
        this.favouriteButton.setIcon((ScreenElement)(BogeyMenuHandlerClient.isFavorited(this.selectedBogey.bogeyStyle()) ? CRIcons.I_FAVORITED : CRIcons.I_FAVORITE));
        if (this.selectedCategory == CategoryEntry.FavoritesCategory.INSTANCE) {
            this.scrollTo(this.scrollOffs);
        }
    }

    private void onMenuClose() {
        if (this.selectedBogey == null) {
            return;
        }
        BogeyStyle style = this.selectedBogey.bogeyStyle();
        BogeySizes.BogeySize size = BogeyMenuHandlerClient.getSize(style);
        CRPackets.PACKETS.send(new BogeyStyleSelectionPacket(style, size));
        this.m_7379_();
    }
}

