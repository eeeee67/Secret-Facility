/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.renderer.block.model.BakedQuad
 *  net.minecraft.client.resources.model.SimpleBakedModel
 *  net.minecraft.core.Direction
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Mutable
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package malte0811.ferritecore.mixin.modelsides;

import java.util.List;
import java.util.Map;
import malte0811.ferritecore.impl.ModelSidesImpl;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.resources.model.SimpleBakedModel;
import net.minecraft.core.Direction;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={SimpleBakedModel.class})
public class SimpleBakedModelMixin {
    @Shadow
    @Final
    @Mutable
    protected Map<Direction, List<BakedQuad>> f_119481_;
    @Shadow
    @Final
    @Mutable
    protected List<BakedQuad> f_119480_;

    @Inject(method={"/<init>/"}, at={@At(value="TAIL")})
    private void minimizeFaceLists(CallbackInfo ci) {
        this.f_119480_ = ModelSidesImpl.minimizeUnculled(this.f_119480_);
        this.f_119481_ = ModelSidesImpl.minimizeCulled(this.f_119481_);
    }
}

