/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraftforge.client.model.lighting.QuadLighter
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.Unique
 *  org.spongepowered.asm.mixin.gen.Accessor
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package team.creative.creativecore.mixin;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.client.model.lighting.QuadLighter;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import team.creative.creativecore.client.render.model.CreativeQuadLighter;

@Mixin(value={QuadLighter.class}, remap=false)
public abstract class QuadLighterMixin
implements CreativeQuadLighter {
    @Unique
    public int customTint = -1;
    @Shadow
    public int cachedTintIndex;
    @Shadow
    @Final
    public float[] cachedTintColor;

    @Override
    @Accessor
    public abstract void setState(BlockState var1);

    @Inject(at={@At(value="HEAD")}, method={"getColorFast(I)[F"}, cancellable=true, remap=false)
    public void getColorMultiplierHook(int tint, CallbackInfoReturnable info) {
        if (this.customTint != -1) {
            this.cachedTintIndex = tint;
            this.cachedTintColor[0] = (float)(this.customTint >> 16 & 0xFF) / 255.0f;
            this.cachedTintColor[1] = (float)(this.customTint >> 8 & 0xFF) / 255.0f;
            this.cachedTintColor[2] = (float)(this.customTint & 0xFF) / 255.0f;
            info.setReturnValue((Object)this.cachedTintColor);
        }
    }

    @Override
    public void setCustomTint(int tint) {
        this.customTint = tint;
    }
}

