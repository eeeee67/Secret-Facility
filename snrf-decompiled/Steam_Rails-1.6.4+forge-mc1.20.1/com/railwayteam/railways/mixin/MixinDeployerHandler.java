/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.injector.wrapoperation.Operation
 *  com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation
 *  com.simibubi.create.content.kinetics.deployer.DeployerHandler
 *  net.minecraft.world.item.BlockItem
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.Constant
 */
package com.railwayteam.railways.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.railwayteam.railways.mixin_interfaces.IDeployAnywayBlockItem;
import com.simibubi.create.content.kinetics.deployer.DeployerHandler;
import net.minecraft.world.item.BlockItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;

@Mixin(value={DeployerHandler.class})
public class MixinDeployerHandler {
    @WrapOperation(method={"activateInner"}, constant={@Constant(classValue=BlockItem.class, ordinal=0)})
    private static boolean handcarsAreDeployable(Object object, Operation<Boolean> original) {
        if (object instanceof IDeployAnywayBlockItem) {
            return false;
        }
        return (Boolean)original.call(new Object[]{object});
    }
}

