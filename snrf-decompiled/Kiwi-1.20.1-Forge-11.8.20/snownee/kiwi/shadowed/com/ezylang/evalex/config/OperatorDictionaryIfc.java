/*
 * Decompiled with CFR 0.152.
 */
package snownee.kiwi.shadowed.com.ezylang.evalex.config;

import snownee.kiwi.shadowed.com.ezylang.evalex.operators.OperatorIfc;

public interface OperatorDictionaryIfc {
    public void addOperator(String var1, OperatorIfc var2);

    default public boolean hasPrefixOperator(String operatorString) {
        return this.getPrefixOperator(operatorString) != null;
    }

    default public boolean hasPostfixOperator(String operatorString) {
        return this.getPostfixOperator(operatorString) != null;
    }

    default public boolean hasInfixOperator(String operatorString) {
        return this.getInfixOperator(operatorString) != null;
    }

    public OperatorIfc getPrefixOperator(String var1);

    public OperatorIfc getPostfixOperator(String var1);

    public OperatorIfc getInfixOperator(String var1);
}

