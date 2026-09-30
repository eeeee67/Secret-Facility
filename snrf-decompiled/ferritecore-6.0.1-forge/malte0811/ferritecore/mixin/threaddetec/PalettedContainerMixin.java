/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.util.ThreadingDetector
 *  net.minecraft.world.level.chunk.PalettedContainer
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Mutable
 *  org.spongepowered.asm.mixin.Overwrite
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package malte0811.ferritecore.mixin.threaddetec;

import malte0811.ferritecore.ducks.SmallThreadDetectable;
import malte0811.ferritecore.util.SmallThreadingDetector;
import net.minecraft.util.ThreadingDetector;
import net.minecraft.world.level.chunk.PalettedContainer;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={PalettedContainer.class})
public class PalettedContainerMixin
implements SmallThreadDetectable {
    @Shadow
    @Final
    @Mutable
    private ThreadingDetector f_199441_;
    private byte ferritecore$threadingState = 0;

    @Inject(method={"<init>(Lnet/minecraft/core/IdMap;Ljava/lang/Object;Lnet/minecraft/world/level/chunk/PalettedContainer$Strategy;)V", "<init>(Lnet/minecraft/core/IdMap;Lnet/minecraft/world/level/chunk/PalettedContainer$Strategy;Lnet/minecraft/world/level/chunk/PalettedContainer$Data;)V", "<init>(Lnet/minecraft/core/IdMap;Lnet/minecraft/world/level/chunk/PalettedContainer$Strategy;Lnet/minecraft/world/level/chunk/PalettedContainer$Configuration;Lnet/minecraft/util/BitStorage;Ljava/util/List;)V"}, at={@At(value="TAIL")})
    public void redirectBuildThreadingDetector(CallbackInfo ci) {
        this.f_199441_ = null;
    }

    @Overwrite
    public void m_63084_() {
        SmallThreadingDetector.acquire(this, "PalettedContainer");
    }

    @Overwrite
    public void m_63120_() {
        SmallThreadingDetector.release(this);
    }

    @Override
    public byte ferritecore$getState() {
        return this.ferritecore$threadingState;
    }

    @Override
    public void ferritecore$setState(byte newState) {
        this.ferritecore$threadingState = newState;
    }
}

