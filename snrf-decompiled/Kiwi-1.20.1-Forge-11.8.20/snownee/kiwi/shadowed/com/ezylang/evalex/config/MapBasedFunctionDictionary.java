/*
 * Decompiled with CFR 0.152.
 */
package snownee.kiwi.shadowed.com.ezylang.evalex.config;

import java.util.Arrays;
import java.util.Map;
import java.util.TreeMap;
import snownee.kiwi.shadowed.com.ezylang.evalex.config.FunctionDictionaryIfc;
import snownee.kiwi.shadowed.com.ezylang.evalex.functions.FunctionIfc;

public class MapBasedFunctionDictionary
implements FunctionDictionaryIfc {
    private final Map<String, FunctionIfc> functions = new TreeMap<String, FunctionIfc>(String.CASE_INSENSITIVE_ORDER);

    public static FunctionDictionaryIfc ofFunctions(Map.Entry<String, FunctionIfc> ... functions) {
        MapBasedFunctionDictionary dictionary = new MapBasedFunctionDictionary();
        Arrays.stream(functions).forEach(entry -> dictionary.addFunction((String)entry.getKey(), (FunctionIfc)entry.getValue()));
        return dictionary;
    }

    @Override
    public FunctionIfc getFunction(String functionName) {
        return this.functions.get(functionName);
    }

    @Override
    public void addFunction(String functionName, FunctionIfc function) {
        this.functions.put(functionName, function);
    }
}

