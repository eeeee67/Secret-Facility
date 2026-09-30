/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.BufferBuilder
 *  it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap
 *  net.minecraft.Util
 *  net.minecraft.client.renderer.ChunkBufferBuilderPack
 *  net.minecraft.client.renderer.MultiBufferSource$BufferSource
 *  net.minecraft.client.renderer.RenderType
 *  net.minecraft.client.renderer.Sheets
 *  net.minecraft.client.resources.model.ModelBakery
 */
package com.lowdragmc.shimmer.client.postprocessing;

import com.mojang.blaze3d.vertex.BufferBuilder;
import it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap;
import java.util.Map;
import net.minecraft.Util;
import net.minecraft.client.renderer.ChunkBufferBuilderPack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.resources.model.ModelBakery;

public class PostMultiBufferSource
extends MultiBufferSource.BufferSource {
    private static final ChunkBufferBuilderPack fixedBufferPack = new ChunkBufferBuilderPack();
    public static final PostMultiBufferSource BUFFER_SOURCE = new PostMultiBufferSource();

    private static void put(Object2ObjectLinkedOpenHashMap<RenderType, BufferBuilder> pMapBuilders, RenderType pRenderType) {
        pMapBuilders.put((Object)pRenderType, (Object)new BufferBuilder(pRenderType.m_110507_()));
    }

    protected PostMultiBufferSource() {
        super(new BufferBuilder(256), (Map)Util.m_137469_((Object)new Object2ObjectLinkedOpenHashMap(), map -> {
            map.put((Object)Sheets.m_110789_(), (Object)fixedBufferPack.m_108839_(RenderType.m_110451_()));
            map.put((Object)Sheets.m_110790_(), (Object)fixedBufferPack.m_108839_(RenderType.m_110463_()));
            map.put((Object)Sheets.m_110762_(), (Object)fixedBufferPack.m_108839_(RenderType.m_110457_()));
            map.put((Object)Sheets.m_110792_(), (Object)fixedBufferPack.m_108839_(RenderType.m_110466_()));
            PostMultiBufferSource.put((Object2ObjectLinkedOpenHashMap<RenderType, BufferBuilder>)map, Sheets.m_110782_());
            PostMultiBufferSource.put((Object2ObjectLinkedOpenHashMap<RenderType, BufferBuilder>)map, Sheets.m_110785_());
            PostMultiBufferSource.put((Object2ObjectLinkedOpenHashMap<RenderType, BufferBuilder>)map, Sheets.m_110786_());
            PostMultiBufferSource.put((Object2ObjectLinkedOpenHashMap<RenderType, BufferBuilder>)map, Sheets.m_110787_());
            PostMultiBufferSource.put((Object2ObjectLinkedOpenHashMap<RenderType, BufferBuilder>)map, Sheets.m_110788_());
            PostMultiBufferSource.put((Object2ObjectLinkedOpenHashMap<RenderType, BufferBuilder>)map, RenderType.m_110472_());
            PostMultiBufferSource.put((Object2ObjectLinkedOpenHashMap<RenderType, BufferBuilder>)map, RenderType.m_110481_());
            PostMultiBufferSource.put((Object2ObjectLinkedOpenHashMap<RenderType, BufferBuilder>)map, RenderType.m_110484_());
            PostMultiBufferSource.put((Object2ObjectLinkedOpenHashMap<RenderType, BufferBuilder>)map, RenderType.m_110490_());
            PostMultiBufferSource.put((Object2ObjectLinkedOpenHashMap<RenderType, BufferBuilder>)map, RenderType.m_110493_());
            PostMultiBufferSource.put((Object2ObjectLinkedOpenHashMap<RenderType, BufferBuilder>)map, RenderType.m_110487_());
            PostMultiBufferSource.put((Object2ObjectLinkedOpenHashMap<RenderType, BufferBuilder>)map, RenderType.m_110496_());
            PostMultiBufferSource.put((Object2ObjectLinkedOpenHashMap<RenderType, BufferBuilder>)map, RenderType.m_110499_());
            PostMultiBufferSource.put((Object2ObjectLinkedOpenHashMap<RenderType, BufferBuilder>)map, RenderType.m_110478_());
            ModelBakery.f_119229_.forEach(renderType -> PostMultiBufferSource.put((Object2ObjectLinkedOpenHashMap<RenderType, BufferBuilder>)map, renderType));
        }));
    }

    public void m_109911_() {
        this.m_109912_(RenderType.m_110451_());
        this.m_109912_(RenderType.m_173239_());
        this.m_109912_(RenderType.m_173242_());
        this.m_109912_(Sheets.m_110789_());
        this.m_109912_(Sheets.m_110790_());
        this.m_109912_(Sheets.m_110785_());
        this.m_109912_(Sheets.m_110786_());
        this.m_109912_(Sheets.m_110787_());
        this.m_109912_(Sheets.m_110788_());
        this.m_109912_(Sheets.m_110792_());
        this.m_109912_(Sheets.m_110762_());
        this.m_109912_(Sheets.m_110782_());
        this.m_109912_(RenderType.m_110481_());
        this.m_109912_(RenderType.m_110484_());
        this.m_109912_(RenderType.m_110490_());
        this.m_109912_(RenderType.m_110493_());
        this.m_109912_(RenderType.m_110487_());
        this.m_109912_(RenderType.m_110496_());
        this.m_109912_(RenderType.m_110499_());
        this.m_109912_(RenderType.m_110478_());
        super.m_109911_();
    }
}

