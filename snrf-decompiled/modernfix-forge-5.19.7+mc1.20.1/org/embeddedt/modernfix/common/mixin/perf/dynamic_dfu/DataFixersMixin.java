/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.DSL$TypeReference
 *  com.mojang.datafixers.DataFixer
 *  net.minecraft.util.datafix.DataFixers
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package org.embeddedt.modernfix.common.mixin.perf.dynamic_dfu;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFixer;
import java.util.Set;
import net.minecraft.util.datafix.DataFixers;
import org.embeddedt.modernfix.dfu.LazyDataFixer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={DataFixers.class})
public abstract class DataFixersMixin {
    private static LazyDataFixer lazyDataFixer;

    @Shadow
    protected static DataFixer m_274588_(Set<DSL.TypeReference> set) {
        throw new AssertionError();
    }

    @Inject(method={"createFixerUpper"}, at={@At(value="HEAD")}, cancellable=true)
    private static void createLazyFixerUpper(Set<DSL.TypeReference> set, CallbackInfoReturnable<DataFixer> cir) {
        if (lazyDataFixer == null) {
            lazyDataFixer = new LazyDataFixer(() -> DataFixersMixin.m_274588_(set));
            cir.setReturnValue((Object)lazyDataFixer);
        }
    }
}

