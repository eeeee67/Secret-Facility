/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Sets
 *  com.llamalad7.mixinextras.injector.wrapoperation.Operation
 *  com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.entity.BlockEntityType
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.Unique
 *  org.spongepowered.asm.mixin.injection.At
 */
package snownee.kiwi.mixin.customization;

import com.google.common.collect.Sets;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import java.util.Set;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import snownee.kiwi.customization.CustomizationHooks;

@Mixin(value={BlockEntityType.class})
public class BlockEntityTypeMixin {
    @Shadow
    @Final
    private Set<Block> f_58915_;
    @Unique
    private volatile Set<Block> lenientValidBlocks;

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @WrapOperation(method={"isValid"}, at={@At(value="INVOKE", target="Ljava/util/Set;contains(Ljava/lang/Object;)Z")})
    public boolean isValid(Set<Block> instance, Object object, Operation<Boolean> original) {
        if (!CustomizationHooks.isEnabled()) {
            return (Boolean)original.call(new Object[]{instance, object});
        }
        if (object == null) {
            return false;
        }
        if (this.lenientValidBlocks != null && this.lenientValidBlocks.contains(object)) {
            return true;
        }
        if (((Boolean)original.call(new Object[]{instance, object})).booleanValue()) {
            return true;
        }
        for (Block validBlock : this.f_58915_) {
            if (validBlock.getClass() != object.getClass()) continue;
            if (this.lenientValidBlocks == null) {
                Set<Block> set = this.f_58915_;
                synchronized (set) {
                    if (this.lenientValidBlocks == null) {
                        this.lenientValidBlocks = Sets.newHashSet(this.f_58915_);
                    }
                }
            }
            this.lenientValidBlocks.add((Block)object);
            return true;
        }
        return false;
    }
}

