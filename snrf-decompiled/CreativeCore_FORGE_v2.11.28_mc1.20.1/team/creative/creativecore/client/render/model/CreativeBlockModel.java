/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.util.RandomSource
 *  net.minecraft.world.level.BlockAndTintGetter
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 *  net.minecraftforge.client.model.data.ModelData
 *  org.jetbrains.annotations.NotNull
 */
package team.creative.creativecore.client.render.model;

import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.client.model.data.ModelData;
import org.jetbrains.annotations.NotNull;
import team.creative.creativecore.client.render.box.RenderBox;

@OnlyIn(value=Dist.CLIENT)
public abstract class CreativeBlockModel {
    public abstract List<? extends RenderBox> getBoxes(BlockState var1, ModelData var2, RandomSource var3);

    @NotNull
    public abstract ModelData getModelData(@NotNull BlockAndTintGetter var1, @NotNull BlockPos var2, @NotNull BlockState var3, @NotNull ModelData var4);
}

