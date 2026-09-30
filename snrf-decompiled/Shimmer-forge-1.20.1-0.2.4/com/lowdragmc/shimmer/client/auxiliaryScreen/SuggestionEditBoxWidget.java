/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.Font
 *  net.minecraft.client.gui.GuiGraphics
 *  net.minecraft.client.gui.components.EditBox
 *  net.minecraft.core.registries.BuiltInRegistries
 *  net.minecraft.network.chat.Component
 *  net.minecraft.resources.ResourceLocation
 */
package com.lowdragmc.shimmer.client.auxiliaryScreen;

import com.lowdragmc.shimmer.client.auxiliaryScreen.KeyType;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

public class SuggestionEditBoxWidget
extends EditBox {
    private final int showNumbers = 10;
    public List<String> suggestions;
    private Set<ResourceLocation> allSuggestion;
    private static Map<KeyType, Set<ResourceLocation>> cache;
    String lastContent;
    String candidate;
    String lastCandidate;
    boolean isComplete = false;
    List<BiConsumer<KeyType, ResourceLocation>> completeListeners = new ArrayList<BiConsumer<KeyType, ResourceLocation>>();
    List<BiConsumer<KeyType, ResourceLocation>> candidateListeners = new ArrayList<BiConsumer<KeyType, ResourceLocation>>();
    KeyType type = KeyType.DEFAULT;

    public SuggestionEditBoxWidget(Font font, int x, int y, int width, int height, Component message) {
        super(font, x, y, width, height, message);
        this.tryInitCache();
        this.allSuggestion = cache.get((Object)KeyType.DEFAULT);
        this.m_94199_(50);
    }

    public void addCompleteListener(BiConsumer<KeyType, ResourceLocation> consumer) {
        this.completeListeners.add(consumer);
    }

    public void addCandidateListener(BiConsumer<KeyType, ResourceLocation> consumer) {
        this.candidateListeners.add(consumer);
    }

    public void m_94120_() {
        ResourceLocation resourceLocation;
        super.m_94120_();
        boolean last = this.isComplete;
        if (ResourceLocation.m_135830_((String)this.m_94155_())) {
            resourceLocation = new ResourceLocation(this.m_94155_());
            this.isComplete = this.allSuggestion.contains(resourceLocation);
            if (!last && this.isComplete) {
                this.completeListeners.forEach(item -> item.accept(this.type, resourceLocation));
            }
        } else {
            this.isComplete = false;
        }
        if (!Objects.equals(this.candidate, this.lastCandidate)) {
            this.lastCandidate = this.candidate;
            if (this.lastCandidate != null && ResourceLocation.m_135830_((String)this.lastCandidate) && this.allSuggestion.contains(resourceLocation = new ResourceLocation(this.lastCandidate))) {
                this.candidateListeners.forEach(item -> item.accept(this.type, resourceLocation));
            }
        }
    }

    public void m_88315_(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        super.m_88315_(guiGraphics, mouseX, mouseY, partialTick);
        if (this.suggestions != null && this.suggestions.contains(this.m_94155_())) {
            return;
        }
        if (this.m_93696_() && !this.isComplete) {
            String currentContent = this.m_94155_();
            if (!Objects.equals(currentContent, this.lastContent)) {
                this.lastContent = currentContent;
                if (!currentContent.contains(":")) {
                    this.suggestions = ((Stream)this.allSuggestion.stream().parallel()).map(ResourceLocation::m_135827_).collect(Collectors.toSet()).stream().toList();
                } else {
                    this.lastContent = currentContent;
                    this.suggestions = ((Stream)this.allSuggestion.stream().parallel()).map(ResourceLocation::toString).filter(res -> res.startsWith(currentContent)).toList();
                }
            }
            if (this.suggestions.isEmpty()) {
                return;
            }
            int begin = this.suggestions.contains(this.lastCandidate) ? Math.max(0, this.suggestions.indexOf(this.lastCandidate) - 3) : 0;
            int max = Math.min(begin + 10, this.suggestions.size());
            Objects.requireNonNull(Minecraft.m_91087_().f_91062_);
            int gap = 9 + 8;
            this.fillSuggestionBackground(guiGraphics, this.f_93619_, gap * (max - begin + 1), 0x7F000000);
            if (this.candidate == null || !this.suggestions.contains(this.lastContent) && !this.suggestions.contains(this.candidate)) {
                this.candidate = this.suggestions.get(0);
            }
            Font font = Minecraft.m_91087_().f_91062_;
            int currentHeight = 0;
            for (int i = begin; i < max; ++i) {
                String str = this.suggestions.get(i);
                int color = Objects.equals(str, this.candidate) ? -3223705 : -1;
                guiGraphics.m_280488_(font, font.m_92834_(str, 200), this.m_252754_() + 5, this.m_252907_() + this.f_93619_ + currentHeight, color);
                currentHeight += gap;
            }
        }
    }

    public boolean m_7933_(int keyCode, int scanCode, int modifiers) {
        if (super.m_7933_(keyCode, scanCode, modifiers)) {
            return true;
        }
        switch (keyCode) {
            case 265: {
                this.candidate = this.suggestions.get(Math.max(0, this.suggestions.indexOf(this.candidate) - 1));
                break;
            }
            case 264: {
                this.candidate = this.suggestions.get(Math.min(this.suggestions.indexOf(this.candidate) + 1, this.suggestions.size() - 1));
                break;
            }
            case 258: {
                this.m_94144_((String)(this.m_94155_().isEmpty() || !this.m_94155_().contains(":") ? this.candidate + ":" : this.candidate));
                break;
            }
            default: {
                return false;
            }
        }
        return true;
    }

    private void fillSuggestionBackground(GuiGraphics guiGraphics, int minY, int height, int color) {
        guiGraphics.m_280509_(this.m_252754_(), minY, this.m_252754_() + this.f_93618_, minY + height, color);
    }

    public void onModeChange(KeyType type) {
        this.m_94144_("");
        this.allSuggestion = cache.get((Object)type);
        this.type = type;
    }

    private void tryInitCache() {
        if (cache == null) {
            Set blocks = BuiltInRegistries.f_256975_.m_6566_();
            cache = Map.of(KeyType.LIGHT_ITEM, Set.copyOf(BuiltInRegistries.f_257033_.m_6566_()), KeyType.BLOOM_PARTICLE, Set.copyOf(BuiltInRegistries.f_257034_.m_6566_()), KeyType.BLOOM_FLUID, Set.copyOf(BuiltInRegistries.f_257020_.m_6566_()), KeyType.COLORED_BLOCK, Set.copyOf(blocks), KeyType.BLOOM_BLOCK, Set.copyOf(blocks));
        }
    }
}

