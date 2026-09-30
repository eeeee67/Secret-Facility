/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Pseudo
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.Unique
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Coerce
 *  org.spongepowered.asm.mixin.injection.Redirect
 */
package org.embeddedt.modernfix.forge.mixin.bugfix.cofh_core_crash;

import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Method;
import org.embeddedt.modernfix.annotation.RequiresMod;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Coerce;
import org.spongepowered.asm.mixin.injection.Redirect;

@Pseudo
@Mixin(targets={"cofh/lib/util/flags/FlagManager"}, remap=false)
@RequiresMod(value="cofh_core")
public class FlagManagerMixin {
    @Shadow
    @Final
    private static Object2ObjectOpenHashMap<String, ?> FLAGS;
    @Unique
    private static final MethodHandle mfix$getOrCreateFlag;

    @Redirect(method={"*"}, at=@At(value="INVOKE", target="getOrCreateFlag"), require=0)
    @Coerce
    private Object getFlag(@Coerce Object flagHandler, String flag) {
        if (flagHandler != this) {
            throw new AssertionError((Object)"Redirect targeted bad getOrCreateFlag invocation");
        }
        Object2ObjectOpenHashMap<String, ?> object2ObjectOpenHashMap = FLAGS;
        synchronized (object2ObjectOpenHashMap) {
            try {
                return mfix$getOrCreateFlag.invoke(this, flag);
            }
            catch (Throwable e) {
                if (e instanceof RuntimeException) {
                    throw (RuntimeException)e;
                }
                throw new RuntimeException(e);
            }
        }
    }

    static {
        try {
            Method m = MethodHandles.lookup().lookupClass().getDeclaredMethod("getOrCreateFlag", String.class);
            m.setAccessible(true);
            mfix$getOrCreateFlag = MethodHandles.lookup().unreflect(m);
        }
        catch (ReflectiveOperationException e) {
            throw new AssertionError((Object)e);
        }
    }
}

