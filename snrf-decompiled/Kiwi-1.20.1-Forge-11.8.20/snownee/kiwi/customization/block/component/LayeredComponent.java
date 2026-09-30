/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.level.block.state.properties.IntegerProperty
 */
package snownee.kiwi.customization.block.component;

import net.minecraft.world.level.block.state.properties.IntegerProperty;

public interface LayeredComponent {
    public IntegerProperty getLayerProperty();

    public int getDefaultLayer();
}

