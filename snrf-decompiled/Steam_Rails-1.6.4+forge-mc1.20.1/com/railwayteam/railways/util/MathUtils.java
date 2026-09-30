/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Matrix4f
 *  org.joml.Matrix4fc
 */
package com.railwayteam.railways.util;

import org.joml.Matrix4f;
import org.joml.Matrix4fc;

public class MathUtils {
    public static Matrix4f copy(Matrix4f matrix) {
        try {
            return (Matrix4f)matrix.clone();
        }
        catch (CloneNotSupportedException e) {
            return new Matrix4f((Matrix4fc)matrix);
        }
    }
}

