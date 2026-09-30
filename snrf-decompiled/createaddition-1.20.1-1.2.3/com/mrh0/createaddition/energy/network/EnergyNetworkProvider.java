/*
 * Decompiled with CFR 0.152.
 */
package com.mrh0.createaddition.energy.network;

import com.mrh0.createaddition.energy.network.EnergyNetwork;
import java.util.Optional;

public interface EnergyNetworkProvider {
    public Optional<EnergyNetwork> getNetwork();
}

