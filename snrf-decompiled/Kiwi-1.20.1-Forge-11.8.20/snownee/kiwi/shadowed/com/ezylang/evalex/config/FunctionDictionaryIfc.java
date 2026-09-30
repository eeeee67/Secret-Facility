/*
 * Decompiled with CFR 0.152.
 */
package snownee.kiwi.shadowed.com.ezylang.evalex.config;

import snownee.kiwi.shadowed.com.ezylang.evalex.functions.FunctionIfc;

public interface FunctionDictionaryIfc {
    public void addFunction(String var1, FunctionIfc var2);

    default public boolean hasFunction(String functionName) {
        return this.getFunction(functionName) != null;
    }

    public FunctionIfc getFunction(String var1);
}

