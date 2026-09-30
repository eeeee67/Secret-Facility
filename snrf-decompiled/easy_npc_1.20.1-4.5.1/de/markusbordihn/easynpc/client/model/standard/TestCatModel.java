/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.CatModel
 *  net.minecraft.client.model.geom.ModelPart
 *  net.minecraft.world.entity.animal.Cat
 */
package de.markusbordihn.easynpc.client.model.standard;

import net.minecraft.client.model.CatModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.world.entity.animal.Cat;

public class TestCatModel<T extends Cat>
extends CatModel<T> {
    public TestCatModel(ModelPart modelPart) {
        super(modelPart);
    }
}

