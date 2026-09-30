/*
 * Decompiled with CFR 0.152.
 */
package com.railwayteam.railways.annotation.mixin;

import com.railwayteam.railways.compat.Mods;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(value={ElementType.TYPE})
@Retention(value=RetentionPolicy.RUNTIME)
public @interface ConditionalMixin {
    public Mods[] mods();

    public boolean applyIfPresent() default true;
}

