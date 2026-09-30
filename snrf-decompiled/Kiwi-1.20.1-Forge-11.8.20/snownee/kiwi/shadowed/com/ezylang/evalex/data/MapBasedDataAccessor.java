/*
 * Decompiled with CFR 0.152.
 */
package snownee.kiwi.shadowed.com.ezylang.evalex.data;

import java.util.Map;
import java.util.TreeMap;
import snownee.kiwi.shadowed.com.ezylang.evalex.data.DataAccessorIfc;
import snownee.kiwi.shadowed.com.ezylang.evalex.data.EvaluationValue;

public class MapBasedDataAccessor
implements DataAccessorIfc {
    private final Map<String, EvaluationValue> variables = new TreeMap<String, EvaluationValue>(String.CASE_INSENSITIVE_ORDER);

    @Override
    public EvaluationValue getData(String variable) {
        return this.variables.get(variable);
    }

    @Override
    public void setData(String variable, EvaluationValue value) {
        this.variables.put(variable, value);
    }
}

