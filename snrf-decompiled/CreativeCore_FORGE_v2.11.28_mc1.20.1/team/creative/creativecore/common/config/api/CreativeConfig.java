/*
 * Decompiled with CFR 0.152.
 */
package team.creative.creativecore.common.config.api;

import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import team.creative.creativecore.common.config.sync.ConfigSynchronization;

@Inherited
@Retention(value=RetentionPolicy.RUNTIME)
@Target(value={ElementType.FIELD, ElementType.TYPE})
public @interface CreativeConfig {
    public String name() default "";

    public ConfigSynchronization type() default ConfigSynchronization.UNIVERSAL;

    public boolean requiresRestart() default false;

    @Retention(value=RetentionPolicy.RUNTIME)
    @Target(value={ElementType.FIELD})
    public static @interface DecimalRange {
        public double min();

        public double max();

        public boolean slider() default true;
    }

    @Retention(value=RetentionPolicy.RUNTIME)
    @Target(value={ElementType.FIELD})
    public static @interface IntRange {
        public int min();

        public int max();

        public boolean slider() default true;
    }
}

