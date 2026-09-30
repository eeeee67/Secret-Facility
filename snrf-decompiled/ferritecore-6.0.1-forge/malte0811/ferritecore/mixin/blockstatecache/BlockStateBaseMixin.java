/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.level.block.state.BlockBehaviour$BlockStateBase
 *  net.minecraft.world.level.block.state.BlockState
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package malte0811.ferritecore.mixin.blockstatecache;

import malte0811.ferritecore.impl.BlockStateCacheImpl;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={BlockBehaviour.BlockStateBase.class})
public abstract class BlockStateBaseMixin {
    @Shadow
    protected abstract BlockState m_7160_();

    @Inject(method={"initCache"}, at={@At(value="HEAD")})
    public void cacheStateHead(CallbackInfo ci) {
        BlockStateCacheImpl.deduplicateCachePre((BlockBehaviour.BlockStateBase)this.m_7160_());
    }

    @Inject(method={"initCache"}, at={@At(value="TAIL")})
    public void cacheStateTail(CallbackInfo ci) {
        BlockStateCacheImpl.deduplicateCachePost((BlockBehaviour.BlockStateBase)this.m_7160_());
    }
}

