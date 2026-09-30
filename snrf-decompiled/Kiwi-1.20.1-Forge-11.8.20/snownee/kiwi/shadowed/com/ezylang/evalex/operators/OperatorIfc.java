/*
 * Decompiled with CFR 0.152.
 */
package snownee.kiwi.shadowed.com.ezylang.evalex.operators;

import snownee.kiwi.shadowed.com.ezylang.evalex.EvaluationException;
import snownee.kiwi.shadowed.com.ezylang.evalex.Expression;
import snownee.kiwi.shadowed.com.ezylang.evalex.config.ExpressionConfiguration;
import snownee.kiwi.shadowed.com.ezylang.evalex.data.EvaluationValue;
import snownee.kiwi.shadowed.com.ezylang.evalex.parser.Token;

public interface OperatorIfc {
    public static final int OPERATOR_PRECEDENCE_OR = 2;
    public static final int OPERATOR_PRECEDENCE_AND = 4;
    public static final int OPERATOR_PRECEDENCE_EQUALITY = 7;
    public static final int OPERATOR_PRECEDENCE_COMPARISON = 10;
    public static final int OPERATOR_PRECEDENCE_ADDITIVE = 20;
    public static final int OPERATOR_PRECEDENCE_MULTIPLICATIVE = 30;
    public static final int OPERATOR_PRECEDENCE_POWER = 40;
    public static final int OPERATOR_PRECEDENCE_UNARY = 60;
    public static final int OPERATOR_PRECEDENCE_POWER_HIGHER = 80;

    public int getPrecedence();

    public boolean isLeftAssociative();

    public boolean isPrefix();

    public boolean isPostfix();

    public boolean isInfix();

    public int getPrecedence(ExpressionConfiguration var1);

    public boolean isOperandLazy();

    public EvaluationValue evaluate(Expression var1, Token var2, EvaluationValue ... var3) throws EvaluationException;

    public static enum OperatorType {
        PREFIX_OPERATOR,
        POSTFIX_OPERATOR,
        INFIX_OPERATOR;

    }
}

