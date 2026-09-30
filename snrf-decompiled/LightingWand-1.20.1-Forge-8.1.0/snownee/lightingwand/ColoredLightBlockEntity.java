/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.world.level.block.entity.BlockEntityType
 *  net.minecraft.world.level.block.state.BlockState
 *  snownee.kiwi.block.entity.ModBlockEntity
 */
package snownee.lightingwand;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import snownee.kiwi.block.entity.ModBlockEntity;
import snownee.lightingwand.CommonConfig;
import snownee.lightingwand.CoreModule;
import snownee.lightingwand.compat.ShimmerCompat;
import snownee.lightingwand.util.CommonProxy;

public class ColoredLightBlockEntity
extends ModBlockEntity {
    public Object shimmerLight;
    private int color = CommonConfig.defaultLightColor;

    public ColoredLightBlockEntity(BlockPos pos, BlockState state) {
        super((BlockEntityType)CoreModule.LIGHT_TILE.get(), pos, state);
    }

    protected void readPacketData(CompoundTag data) {
        this.color = data.m_128451_("Color");
        if (CommonProxy.shimmerCompat && this.f_58857_ != null && this.f_58857_.f_46443_) {
            ShimmerCompat.addLight(this);
        }
    }

    protected CompoundTag writePacketData(CompoundTag data) {
        data.m_128405_("Color", this.color);
        return data;
    }

    public void m_142466_(CompoundTag data) {
        this.readPacketData(data);
        super.m_142466_(data);
    }

    public void m_183515_(CompoundTag data) {
        this.writePacketData(data);
        super.m_183515_(data);
    }

    public int getColor() {
        return this.color;
    }

    public void setColor(int color) {
        this.color = color;
        this.refresh();
    }

    public void m_155250_(BlockState newState) {
        super.m_155250_(newState);
        if (CommonProxy.shimmerCompat && this.f_58857_ != null && this.f_58857_.f_46443_) {
            ShimmerCompat.addLight(this);
        }
    }

    public void m_7651_() {
        super.m_7651_();
        if (this.f_58857_.f_46443_ && this.shimmerLight != null) {
            ShimmerCompat.removeLight(this);
        }
    }
}

