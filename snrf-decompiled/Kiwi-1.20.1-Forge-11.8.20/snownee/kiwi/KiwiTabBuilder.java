/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  net.minecraft.network.chat.Component
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.item.CreativeModeTab
 *  net.minecraft.world.item.CreativeModeTab$Builder
 *  net.minecraft.world.item.CreativeModeTab$Row
 */
package snownee.kiwi;

import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;

public class KiwiTabBuilder
extends CreativeModeTab.Builder {
    public static final List<KiwiTabBuilder> BUILDERS = Lists.newArrayList();
    public final ResourceLocation id;
    private CreativeModeTab tab;

    public KiwiTabBuilder(ResourceLocation id) {
        super(CreativeModeTab.Row.TOP, 0);
        this.id = id;
        this.m_257941_((Component)Component.m_237115_((String)"itemGroup.%s.%s".formatted(id.m_135827_(), id.m_135815_())));
        BUILDERS.add(this);
    }

    public CreativeModeTab m_257652_() {
        if (this.tab == null) {
            this.tab = super.m_257652_();
        }
        return this.tab;
    }
}

