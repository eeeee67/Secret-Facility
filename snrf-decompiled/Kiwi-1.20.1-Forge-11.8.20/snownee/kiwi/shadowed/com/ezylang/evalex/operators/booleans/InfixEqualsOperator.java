/*
 * Decompiled with CFR 0.152.
 */
package snownee.kiwi.shadowed.com.ezylang.evalex.operators.booleans;

import snownee.kiwi.shadowed.com.ezylang.evalex.Expression;
import snownee.kiwi.shadowed.com.ezylang.evalex.data.EvaluationValue;
import snownee.kiwi.shadowed.com.ezylang.evalex.operators.AbstractOperator;
import snownee.kiwi.shadowed.com.ezylang.evalex.operators.InfixOperator;
import snownee.kiwi.shadowed.com.ezylang.evalex.parser.Token;

@InfixOperator(precedence=7)
public class InfixEqualsOperator
extends AbstractOperator {
    @Override
    public EvaluationValue evaluate(Expression expression, Token operatorToken, EvaluationValue ... operands) {
        if (operands[0].getDataType() != operands[1].getDataType()) {
            return EvaluationValue.booleanValue(false);
        }
        if (operands[0].isNullValue() && operands[1].isNullValue()) {
            return EvaluationValue.booleanValue(true);
        }
        return expression.convertValue(operands[0].compareTo(operands[1]) == 0);
    }
}

