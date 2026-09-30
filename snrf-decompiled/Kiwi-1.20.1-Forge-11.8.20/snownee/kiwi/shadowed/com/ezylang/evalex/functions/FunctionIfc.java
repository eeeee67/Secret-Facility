/*
 * Decompiled with CFR 0.152.
 */
package snownee.kiwi.shadowed.com.ezylang.evalex.functions;

import java.util.List;
import snownee.kiwi.shadowed.com.ezylang.evalex.EvaluationException;
import snownee.kiwi.shadowed.com.ezylang.evalex.Expression;
import snownee.kiwi.shadowed.com.ezylang.evalex.data.EvaluationValue;
import snownee.kiwi.shadowed.com.ezylang.evalex.functions.FunctionParameterDefinition;
import snownee.kiwi.shadowed.com.ezylang.evalex.parser.Token;

public interface FunctionIfc {
    public List<FunctionParameterDefinition> getFunctionParameterDefinitions();

    public EvaluationValue evaluate(Expression var1, Token var2, EvaluationValue ... var3) throws EvaluationException;

    public void validatePreEvaluation(Token var1, EvaluationValue ... var2) throws EvaluationException;

    public boolean hasVarArgs();

    default public boolean isParameterLazy(int parameterIndex) {
        if (parameterIndex >= this.getFunctionParameterDefinitions().size()) {
            parameterIndex = this.getFunctionParameterDefinitions().size() - 1;
        }
        return this.getFunctionParameterDefinitions().get(parameterIndex).isLazy();
    }

    default public int getCountOfNonVarArgParameters() {
        int numOfParameters = this.getFunctionParameterDefinitions().size();
        return this.hasVarArgs() ? numOfParameters - 1 : numOfParameters;
    }
}

