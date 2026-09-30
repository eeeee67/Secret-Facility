/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.resources.model.BakedModel
 *  net.minecraft.client.resources.model.MultiPartBakedModel
 *  net.minecraft.client.resources.model.MultiPartBakedModel$Builder
 *  net.minecraft.world.level.block.state.BlockState
 *  org.apache.commons.lang3.tuple.Pair
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Redirect
 */
package malte0811.ferritecore.mixin.dedupmultipart;

import java.util.List;
import java.util.function.Predicate;
import malte0811.ferritecore.impl.Deduplicator;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.client.resources.model.MultiPartBakedModel;
import net.minecraft.world.level.block.state.BlockState;
import org.apache.commons.lang3.tuple.Pair;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(value={MultiPartBakedModel.Builder.class})
public class MixinMultipartBuilder {
    @Redirect(method={"build"}, at=@At(value="NEW", target="(Ljava/util/List;)Lnet/minecraft/client/resources/model/MultiPartBakedModel;"))
    public MultiPartBakedModel build(List<Pair<Predicate<BlockState>, BakedModel>> selectors) {
        return Deduplicator.makeMultipartModel(selectors);
    }
}

