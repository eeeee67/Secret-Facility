/*
 * Decompiled with CFR 0.152.
 */
package snownee.kiwi.shadowed.com.ezylang.evalex.data.conversion;

import java.util.Arrays;
import java.util.List;
import snownee.kiwi.shadowed.com.ezylang.evalex.config.ExpressionConfiguration;
import snownee.kiwi.shadowed.com.ezylang.evalex.data.EvaluationValue;
import snownee.kiwi.shadowed.com.ezylang.evalex.data.conversion.ArrayConverter;
import snownee.kiwi.shadowed.com.ezylang.evalex.data.conversion.BooleanConverter;
import snownee.kiwi.shadowed.com.ezylang.evalex.data.conversion.ConverterIfc;
import snownee.kiwi.shadowed.com.ezylang.evalex.data.conversion.DateTimeConverter;
import snownee.kiwi.shadowed.com.ezylang.evalex.data.conversion.DurationConverter;
import snownee.kiwi.shadowed.com.ezylang.evalex.data.conversion.EvaluationValueConverterIfc;
import snownee.kiwi.shadowed.com.ezylang.evalex.data.conversion.ExpressionNodeConverter;
import snownee.kiwi.shadowed.com.ezylang.evalex.data.conversion.NumberConverter;
import snownee.kiwi.shadowed.com.ezylang.evalex.data.conversion.StringConverter;
import snownee.kiwi.shadowed.com.ezylang.evalex.data.conversion.StructureConverter;

public class DefaultEvaluationValueConverter
implements EvaluationValueConverterIfc {
    static List<ConverterIfc> converters = Arrays.asList(new NumberConverter(), new StringConverter(), new BooleanConverter(), new DateTimeConverter(), new DurationConverter(), new ExpressionNodeConverter(), new ArrayConverter(), new StructureConverter());

    @Override
    public EvaluationValue convertObject(Object object, ExpressionConfiguration configuration) {
        if (object == null) {
            return EvaluationValue.nullValue();
        }
        if (object instanceof EvaluationValue) {
            return (EvaluationValue)object;
        }
        for (ConverterIfc converter : converters) {
            if (!converter.canConvert(object)) continue;
            return converter.convert(object, configuration);
        }
        throw new IllegalArgumentException("Unsupported data type '" + object.getClass().getName() + "'");
    }
}

