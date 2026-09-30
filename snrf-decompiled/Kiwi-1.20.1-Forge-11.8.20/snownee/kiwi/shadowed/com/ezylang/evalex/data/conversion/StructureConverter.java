/*
 * Decompiled with CFR 0.152.
 */
package snownee.kiwi.shadowed.com.ezylang.evalex.data.conversion;

import java.util.HashMap;
import java.util.Map;
import snownee.kiwi.shadowed.com.ezylang.evalex.config.ExpressionConfiguration;
import snownee.kiwi.shadowed.com.ezylang.evalex.data.EvaluationValue;
import snownee.kiwi.shadowed.com.ezylang.evalex.data.conversion.ConverterIfc;

public class StructureConverter
implements ConverterIfc {
    @Override
    public EvaluationValue convert(Object object, ExpressionConfiguration configuration) {
        HashMap<String, EvaluationValue> structure = new HashMap<String, EvaluationValue>();
        for (Map.Entry entry : ((Map)object).entrySet()) {
            String name = entry.getKey().toString();
            structure.put(name, new EvaluationValue(entry.getValue(), configuration));
        }
        return EvaluationValue.structureValue(structure);
    }

    @Override
    public boolean canConvert(Object object) {
        return object instanceof Map;
    }
}

