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

public class StreamlinedSmokeStackFacingFix
extends DataFix {
    private final String name;

    public StreamlinedSmokeStackFacingFix(Schema outputSchema, String name) {
        super(outputSchema, false);
        this.name = name;
    }

    public TypeRewriteRule makeRule() {
        return this.fixTypeEverywhereTyped(this.name + " for block_state", this.getInputSchema().getType(References.f_16783_), typed -> typed.update(DSL.remainderFinder(), dynamic -> {
            Optional optional = dynamic.get("Name").asString().result();
            if (optional.isPresent() && ((String)optional.get()).equals("railways:smokestack_streamlined")) {
                Dynamic axis = dynamic.get("Properties").orElseEmptyMap().get("axis").orElseEmptyMap();
                Dynamic properties = dynamic.get("Properties").orElseEmptyMap();
                String axisString = axis.getValue().toString();
                if (axisString.equals("\"z\"")) {
                    properties = properties.set("facing", dynamic.createString("north"));
                } else if (axisString.equals("\"x\"")) {
                    properties = properties.set("facing", dynamic.createString("east"));
                }
                dynamic = dynamic.set("Properties", properties);
                return dynamic;
            }
            return dynamic;
        }));
    }
}

