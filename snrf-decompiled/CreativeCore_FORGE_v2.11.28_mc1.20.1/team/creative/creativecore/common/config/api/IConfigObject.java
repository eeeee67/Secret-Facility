/*
 * Decompiled with CFR 0.152.
 */
package team.creative.creativecore.common.config.api;

import team.creative.creativecore.Side;

public interface IConfigObject {
    public boolean isDefault(Side var1);

    public void restoreDefault(Side var1, boolean var2);
}

