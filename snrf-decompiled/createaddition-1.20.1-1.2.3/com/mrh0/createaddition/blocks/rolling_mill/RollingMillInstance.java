/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.jozufozu.flywheel.api.Instancer
 *  com.jozufozu.flywheel.api.MaterialManager
 *  com.jozufozu.flywheel.core.materials.FlatLit
 *  com.simibubi.create.AllBlocks
 *  com.simibubi.create.content.kinetics.base.KineticBlockEntity
 *  com.simibubi.create.content.kinetics.base.KineticBlockEntityInstance
 *  com.simibubi.create.content.kinetics.base.flwdata.RotatingData
 *  com.simibubi.create.content.kinetics.simpleRelays.ShaftBlock
 *  net.minecraft.core.Direction
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.block.state.properties.Property
 */
package com.mrh0.createaddition.blocks.rolling_mill;

import com.jozufozu.flywheel.api.Instancer;
import com.jozufozu.flywheel.api.MaterialManager;
import com.jozufozu.flywheel.core.materials.FlatLit;
import com.mrh0.createaddition.blocks.rolling_mill.RollingMillBlock;
import com.mrh0.createaddition.blocks.rolling_mill.RollingMillBlockEntity;
import com.simibubi.create.AllBlocks;
import com.simibubi.create.content.kinetics.base.KineticBlockEntity;
import com.simibubi.create.content.kinetics.base.KineticBlockEntityInstance;
import com.simibubi.create.content.kinetics.base.flwdata.RotatingData;
import com.simibubi.create.content.kinetics.simpleRelays.ShaftBlock;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;

public class RollingMillInstance
extends KineticBlockEntityInstance<RollingMillBlockEntity> {
    protected RotatingData rotatingModel1;
    protected RotatingData rotatingModel2;

    public RollingMillInstance(MaterialManager materialManager, RollingMillBlockEntity blockEntity) {
        super(materialManager, (KineticBlockEntity)blockEntity);
    }

    public void init() {
        this.rotatingModel1 = this.setup((RotatingData)this.getModel().createInstance());
        this.rotatingModel2 = this.setup((RotatingData)this.getModel().createInstance());
        this.rotatingModel1.setRotationAxis(this.axis).setRotationalSpeed(this.getBlockEntitySpeed()).setRotationOffset(-this.getRotationOffset(this.axis)).setColor((KineticBlockEntity)this.blockEntity).setPosition(this.getInstancePosition());
        this.rotatingModel2.setRotationAxis(this.axis).setRotationalSpeed(this.getBlockEntitySpeed()).setRotationOffset(-this.getRotationOffset(this.axis)).setColor((KineticBlockEntity)this.blockEntity).setPosition(this.getInstancePosition()).nudge(0.0f, 0.25f, 0.0f).setRotationalSpeed(-this.getBlockEntitySpeed());
    }

    public void update() {
        this.updateRotation(this.rotatingModel1);
        this.updateRotation(this.rotatingModel2);
        this.rotatingModel2.setRotationalSpeed(-this.getBlockEntitySpeed());
    }

    public void updateLight() {
        this.relight(this.pos, new FlatLit[]{this.rotatingModel1, this.rotatingModel2});
    }

    public void remove() {
        this.rotatingModel1.delete();
        this.rotatingModel2.delete();
    }

    protected BlockState getRenderedBlockState() {
        return (BlockState)AllBlocks.SHAFT.getDefaultState().m_61124_((Property)ShaftBlock.AXIS, (Comparable)((Direction)this.blockState.m_61143_(RollingMillBlock.HORIZONTAL_FACING)).m_122434_());
    }

    protected Instancer<RotatingData> getModel() {
        return this.getRotatingMaterial().getModel(this.getRenderedBlockState());
    }
}

