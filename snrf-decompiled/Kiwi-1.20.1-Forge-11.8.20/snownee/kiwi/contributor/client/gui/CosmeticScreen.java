/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.Util
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.GuiGraphics
 *  net.minecraft.client.gui.components.AbstractSelectionList$Entry
 *  net.minecraft.client.gui.components.ObjectSelectionList
 *  net.minecraft.client.gui.components.ObjectSelectionList$Entry
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.client.resources.language.I18n
 *  net.minecraft.network.chat.Component
 *  net.minecraft.resources.ResourceLocation
 */
package snownee.kiwi.contributor.client.gui;

import java.util.Objects;
import javax.annotation.Nullable;
import net.minecraft.Util;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractSelectionList;
import net.minecraft.client.gui.components.ObjectSelectionList;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.resources.language.I18n;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import snownee.kiwi.KiwiClientConfig;
import snownee.kiwi.config.ConfigHandler;
import snownee.kiwi.config.KiwiConfigManager;
import snownee.kiwi.contributor.Contributors;

public class CosmeticScreen
extends Screen {
    private List list;
    @Nullable
    private ResourceLocation currentCosmetic;
    private Entry selectedEntry;

    public CosmeticScreen() {
        super((Component)Component.m_237115_((String)"gui.kiwi.cosmetic"));
    }

    protected void m_7856_() {
        this.currentCosmetic = Contributors.PLAYER_COSMETICS.get(CosmeticScreen.getPlayerName());
        this.list = new List(this.f_96541_, 150, this.f_96544_, 0, this.f_96544_, 20);
        this.list.m_93507_(20);
        this.selectedEntry = new Entry(this, null);
        this.list.addEntry(this.selectedEntry);
        String playerName = CosmeticScreen.getPlayerName();
        boolean added = false;
        for (ResourceLocation tier : Contributors.getRenderableTiers()) {
            if (!Contributors.isContributor(tier.m_135827_(), playerName, tier.m_135815_())) continue;
            Entry entry = new Entry(this, tier);
            this.list.addEntry(entry);
            added = true;
            if (!tier.equals((Object)this.currentCosmetic)) continue;
            this.selectedEntry = entry;
        }
        if (!added) {
            this.f_96541_.m_91152_(null);
        }
    }

    public void m_88315_(GuiGraphics guiGraphics, int mouseX, int mouseY, float pTicks) {
        this.m_280273_(guiGraphics);
        super.m_88315_(guiGraphics, mouseX, mouseY, pTicks);
        this.list.m_88315_(guiGraphics, mouseX, mouseY, pTicks);
    }

    public boolean m_6375_(double p_mouseClicked_1_, double p_mouseClicked_3_, int p_mouseClicked_5_) {
        this.list.m_6375_(p_mouseClicked_1_, p_mouseClicked_3_, p_mouseClicked_5_);
        return super.m_6375_(p_mouseClicked_1_, p_mouseClicked_3_, p_mouseClicked_5_);
    }

    public boolean m_7979_(double p_mouseDragged_1_, double p_mouseDragged_3_, int p_mouseDragged_5_, double p_mouseDragged_6_, double p_mouseDragged_8_) {
        this.list.m_7979_(p_mouseDragged_1_, p_mouseDragged_3_, p_mouseDragged_5_, p_mouseDragged_6_, p_mouseDragged_8_);
        return super.m_7979_(p_mouseDragged_1_, p_mouseDragged_3_, p_mouseDragged_5_, p_mouseDragged_6_, p_mouseDragged_8_);
    }

    public boolean m_6348_(double p_mouseReleased_1_, double p_mouseReleased_3_, int p_mouseReleased_5_) {
        this.list.m_6348_(p_mouseReleased_1_, p_mouseReleased_3_, p_mouseReleased_5_);
        return super.m_6348_(p_mouseReleased_1_, p_mouseReleased_3_, p_mouseReleased_5_);
    }

    public boolean m_6050_(double p_mouseScrolled_1_, double p_mouseScrolled_3_, double p_mouseScrolled_5_) {
        this.list.m_6050_(p_mouseScrolled_1_, p_mouseScrolled_3_, p_mouseScrolled_5_);
        return super.m_6050_(p_mouseScrolled_1_, p_mouseScrolled_3_, p_mouseScrolled_5_);
    }

    public boolean m_7933_(int p_keyPressed_1_, int p_keyPressed_2_, int p_keyPressed_3_) {
        this.list.m_7933_(p_keyPressed_1_, p_keyPressed_2_, p_keyPressed_3_);
        return super.m_7933_(p_keyPressed_1_, p_keyPressed_2_, p_keyPressed_3_);
    }

    public void m_7379_() {
        super.m_7379_();
        this.list = null;
        ConfigHandler cfg = KiwiConfigManager.getHandler(KiwiClientConfig.class);
        if (this.currentCosmetic != null && this.selectedEntry.id == null) {
            KiwiClientConfig.contributorCosmetic = "";
            cfg.save();
            Contributors.changeCosmetic();
        } else if (this.selectedEntry != null && !Objects.equals(this.selectedEntry.id, this.currentCosmetic)) {
            KiwiClientConfig.contributorCosmetic = this.selectedEntry.id.toString();
            cfg.save();
            Contributors.changeCosmetic();
        }
    }

    private static String getPlayerName() {
        return Minecraft.m_91087_().m_91094_().m_92546_();
    }

    private static class List
    extends ObjectSelectionList<Entry> {
        public List(Minecraft mcIn, int widthIn, int heightIn, int topIn, int bottomIn, int slotHeightIn) {
            super(mcIn, widthIn, heightIn, topIn, bottomIn, slotHeightIn);
        }

        public int addEntry(Entry p_93487_) {
            return super.m_7085_((AbstractSelectionList.Entry)p_93487_);
        }
    }

    private static class Entry
    extends ObjectSelectionList.Entry<Entry> {
        private final CosmeticScreen parent;
        @Nullable
        private final ResourceLocation id;
        private final String name;

        public Entry(CosmeticScreen parent, ResourceLocation id) {
            this.parent = parent;
            this.id = id;
            this.name = id == null ? "-" : I18n.m_118938_((String)Util.m_137492_((String)"cosmetic", (ResourceLocation)id), (Object[])new Object[0]);
        }

        public void m_6311_(GuiGraphics guiGraphics, int entryIdx, int top, int left, int entryWidth, int entryHeight, int mouseX, int mouseY, boolean hover, float partialTicks) {
            int color;
            int n = color = hover ? 0xFFFFAA : 0xFFFFFF;
            if (this == this.parent.selectedEntry) {
                color = 0xFFFF77;
            }
            guiGraphics.m_280488_(this.parent.f_96547_, this.name, left + 43, top + 2, color);
        }

        public boolean m_6375_(double p_mouseClicked_1_, double p_mouseClicked_3_, int p_mouseClicked_5_) {
            this.parent.selectedEntry = this;
            return false;
        }

        public Component m_142172_() {
            return Component.m_237113_((String)this.name);
        }
    }
}

