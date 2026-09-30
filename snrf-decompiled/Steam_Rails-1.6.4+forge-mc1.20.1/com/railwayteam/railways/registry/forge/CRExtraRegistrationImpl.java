/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.Create
 *  net.minecraft.core.registries.Registries
 */
package com.railwayteam.railways.registry.forge;

import com.railwayteam.railways.registry.CRExtraRegistration;
import com.simibubi.create.Create;
import net.minecraft.core.registries.Registries;

public class CRExtraRegistrationImpl {
    public static void platformSpecificRegistration() {
        Create.REGISTRATE.addRegisterCallback("copycat", Registries.f_256922_, CRExtraRegistration::addVentAsCopycat);
    }
}

