/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.Direction
 */
package com.railwayteam.railways.mixin_interfaces;

import net.minecraft.core.Direction;

public interface IStandardBogeyTEVirtualCoupling {
    public void setCouplingDistance(double var1);

    public double getCouplingDistance();

    public void setCouplingDirection(Direction var1);

    public Direction getCouplingDirection();

    public void setFront(boolean var1);

    public boolean getFront();
}

