/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.DSL
 *  com.mojang.datafixers.DataFix
 *  com.mojang.datafixers.TypeRewriteRule
 *  com.mojang.datafixers.schemas.Schema
 *  com.mojang.serialization.Dynamic
 *  net.minecraft.util.datafix.fixes.References
 */
package com.railwayteam.railways.base.datafixers;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import java.util.Optional;
import net.minecraft.util.datafix.fixes.References;

public class UpsideDownMonoBogeyFix
extends DataFix {
    private final String name;

    public UpsideDownMonoBogeyFix(Schema outputSchema, String name) {
        super(outputSchema, false);
        this.name = name;
    }

    public TypeRewriteRule makeRule() {
        return this.fixTypeEverywhereTyped(this.name + " for block_state", this.getInputSchema().getType(References.f_16783_), typed -> typed.update(DSL.remainderFinder(), dynamic -> {
            Optional optional = dynamic.get("Name").asString().result();
            if (optional.isPresent() && ((String)optional.get()).equals("railways:mono_bogey_upside_down")) {
                dynamic = dynamic.set("Name", dynamic.createString("railways:mono_bogey"));
                Dynamic properties = dynamic.get("Properties").orElseEmptyMap().set("upside_down", dynamic.createString("true"));
                dynamic = dynamic.set("Properties", properties);
                return dynamic;
            }
            return dynamic;
        }));
    }
}

