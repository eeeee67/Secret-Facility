/*
 * Decompiled with CFR 0.152.
 */
package snownee.kiwi.shadowed.com.ezylang.evalex.functions;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import snownee.kiwi.shadowed.com.ezylang.evalex.functions.FunctionParameters;

@Documented
@Target(value={ElementType.TYPE})
@Repeatable(value=FunctionParameters.class)
@Retention(value=RetentionPolicy.RUNTIME)
public @interface FunctionParameter {
    public String name();

    public boolean isLazy() default false;

    public boolean isVarArg() default false;

    public boolean nonZero() default false;

    public boolean nonNegative() default false;
}

