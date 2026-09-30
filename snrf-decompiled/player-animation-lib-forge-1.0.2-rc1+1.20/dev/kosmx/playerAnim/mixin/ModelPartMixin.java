/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.geom.ModelPart
 *  org.spongepowered.asm.mixin.Mixin
 */
package dev.kosmx.playerAnim.mixin;

import dev.kosmx.playerAnim.impl.IUpperPartHelper;
import net.minecraft.client.model.geom.ModelPart;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(value={ModelPart.class})
public class ModelPartMixin
implements IUpperPartHelper {
    private boolean Emotecraft_upper = false;

    @Override
    public boolean isUpperPart() {
        return this.Emotecraft_upper;
    }

    @Override
    public void setUpperPart(boolean bl) {
        this.Emotecraft_upper = bl;
    }
}

