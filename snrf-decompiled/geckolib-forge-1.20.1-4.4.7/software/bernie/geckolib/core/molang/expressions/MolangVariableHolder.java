/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.eliotlash.mclib.math.IValue
 *  com.eliotlash.mclib.math.Variable
 */
package software.bernie.geckolib.core.molang.expressions;

import com.eliotlash.mclib.math.IValue;
import com.eliotlash.mclib.math.Variable;
import software.bernie.geckolib.core.molang.expressions.MolangValue;

public class MolangVariableHolder
extends MolangValue {
    public Variable variable;

    public MolangVariableHolder(Variable variable, IValue value) {
        super(value);
        this.variable = variable;
    }

    @Override
    public double get() {
        double value = super.get();
        this.variable.set(value);
        return value;
    }

    @Override
    public String toString() {
        return this.variable.getName() + " = " + super.toString();
    }
}

