/*
 * Decompiled with CFR 0.152.
 */
package snownee.kiwi.shadowed.com.ezylang.evalex.data.conversion;

import snownee.kiwi.shadowed.com.ezylang.evalex.config.ExpressionConfiguration;
import snownee.kiwi.shadowed.com.ezylang.evalex.data.EvaluationValue;

public interface ConverterIfc {
    public EvaluationValue convert(Object var1, ExpressionConfiguration var2);

    public boolean canConvert(Object var1);

    default public IllegalArgumentException illegalArgument(Object object) {
        return new IllegalArgumentException("Unsupported data type '" + object.getClass().getName() + "'");
    }
}

