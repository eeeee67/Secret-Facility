/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.nbt.Tag
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.ModifyVariable
 */
package org.embeddedt.modernfix.common.mixin.perf.nbt_memory_usage;

import java.util.Map;
import net.minecraft.nbt.Tag;
import org.embeddedt.modernfix.util.CanonizingStringMap;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(targets={"net/minecraft/nbt/CompoundTag$1"})
public class CompoundTag1Mixin {
    @ModifyVariable(method={"load(Ljava/io/DataInput;ILnet/minecraft/nbt/NbtAccounter;)Lnet/minecraft/nbt/CompoundTag;"}, at=@At(value="INVOKE_ASSIGN", target="Lcom/google/common/collect/Maps;newHashMap()Ljava/util/HashMap;", remap=false))
    private Map<String, Tag> modifyMap(Map<String, Tag> map) {
        CanonizingStringMap<Tag> newMap = new CanonizingStringMap<Tag>();
        if (map != null) {
            newMap.putAll(map);
        }
        return newMap;
    }
}

