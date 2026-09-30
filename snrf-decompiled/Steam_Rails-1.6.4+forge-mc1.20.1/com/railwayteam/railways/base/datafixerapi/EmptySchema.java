/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.DSL$TypeReference
 *  com.mojang.datafixers.types.Type
 *  com.mojang.datafixers.types.templates.TypeTemplate
 *  it.unimi.dsi.fastutil.objects.Object2ObjectMaps
 *  org.jetbrains.annotations.Range
 */
package com.railwayteam.railways.base.datafixerapi;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.types.Type;
import com.mojang.datafixers.types.templates.TypeTemplate;
import com.railwayteam.railways.base.datafixerapi.FirstSchema;
import it.unimi.dsi.fastutil.objects.Object2ObjectMaps;
import java.util.Map;
import java.util.function.Supplier;
import org.jetbrains.annotations.Range;

public final class EmptySchema
extends FirstSchema {
    public EmptySchema(@Range(from=0L, to=0x7FFFFFFFL) int versionKey) {
        super(versionKey);
    }

    public void registerType(boolean recursive, DSL.TypeReference type, Supplier<TypeTemplate> template) {
        throw new UnsupportedOperationException();
    }

    protected Map<String, Type<?>> buildTypes() {
        return Object2ObjectMaps.emptyMap();
    }
}

