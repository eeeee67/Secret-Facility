/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.jozufozu.flywheel.api.InstanceData
 *  com.jozufozu.flywheel.api.MaterialManager
 *  com.jozufozu.flywheel.api.instance.DynamicInstance
 *  com.jozufozu.flywheel.api.instance.TickableInstance
 *  com.jozufozu.flywheel.backend.instancing.blockentity.BlockEntityInstance
 *  com.jozufozu.flywheel.core.Materials
 *  com.jozufozu.flywheel.core.PartialModel
 *  com.jozufozu.flywheel.core.materials.FlatLit
 *  com.jozufozu.flywheel.core.materials.model.ModelData
 *  com.jozufozu.flywheel.util.AnimationTickHolder
 *  com.simibubi.create.foundation.utility.AngleHelper
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.core.Vec3i
 *  net.minecraft.world.level.block.entity.BlockEntity
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.block.state.properties.Property
 */
package com.mrh0.createaddition.blocks.portable_energy_interface;

import com.jozufozu.flywheel.api.InstanceData;
import com.jozufozu.flywheel.api.MaterialManager;
import com.jozufozu.flywheel.api.instance.DynamicInstance;
import com.jozufozu.flywheel.api.instance.TickableInstance;
import com.jozufozu.flywheel.backend.instancing.blockentity.BlockEntityInstance;
import com.jozufozu.flywheel.core.Materials;
import com.jozufozu.flywheel.core.PartialModel;
import com.jozufozu.flywheel.core.materials.FlatLit;
import com.jozufozu.flywheel.core.materials.model.ModelData;
import com.jozufozu.flywheel.util.AnimationTickHolder;
import com.mrh0.createaddition.blocks.portable_energy_interface.PortableEnergyInterfaceBlock;
import com.mrh0.createaddition.blocks.portable_energy_interface.PortableEnergyInterfaceBlockEntity;
import com.mrh0.createaddition.index.CAPartials;
import com.simibubi.create.foundation.utility.AngleHelper;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;

public class PortableEnergyInterfaceInstance
extends BlockEntityInstance<PortableEnergyInterfaceBlockEntity>
implements DynamicInstance,
TickableInstance {
    private final PIInstance instance;

    public PortableEnergyInterfaceInstance(MaterialManager materialManager, PortableEnergyInterfaceBlockEntity tile) {
        super(materialManager, (BlockEntity)tile);
        this.instance = new PIInstance(materialManager, this.blockState, this.getInstancePosition());
    }

    public void init() {
        this.instance.init(this.isLit());
    }

    public void tick() {
        this.instance.tick(this.isLit());
    }

    public void beginFrame() {
        this.instance.beginFrame(((PortableEnergyInterfaceBlockEntity)this.blockEntity).getExtensionDistance(AnimationTickHolder.getPartialTicks()));
    }

    public void updateLight() {
        this.relight(this.pos, new FlatLit[]{this.instance.middle, this.instance.top});
    }

    public void remove() {
        this.instance.remove();
    }

    private boolean isLit() {
        return ((PortableEnergyInterfaceBlockEntity)this.blockEntity).isConnected();
    }

    public static class PIInstance {
        private final MaterialManager materialManager;
        private final BlockState blockState;
        private final BlockPos instancePos;
        private final float angleX;
        private final float angleY;
        private boolean lit;
        ModelData middle;
        ModelData top;

        public PIInstance(MaterialManager materialManager, BlockState blockState, BlockPos instancePos) {
            this.materialManager = materialManager;
            this.blockState = blockState;
            this.instancePos = instancePos;
            Direction facing = (Direction)blockState.m_61143_((Property)PortableEnergyInterfaceBlock.f_52588_);
            this.angleX = facing == Direction.UP ? 0.0f : (facing == Direction.DOWN ? 180.0f : 90.0f);
            this.angleY = AngleHelper.horizontalAngle((Direction)facing);
        }

        public void init(boolean lit) {
            this.lit = lit;
            PartialModel middleForState = lit ? CAPartials.PORTABLE_ENERGY_INTERFACE_MIDDLE_POWERED : CAPartials.PORTABLE_ENERGY_INTERFACE_MIDDLE;
            this.middle = (ModelData)this.materialManager.defaultSolid().material(Materials.TRANSFORMED).getModel(middleForState, this.blockState).createInstance();
            this.top = (ModelData)this.materialManager.defaultSolid().material(Materials.TRANSFORMED).getModel(CAPartials.PORTABLE_ENERGY_INTERFACE_TOP, this.blockState).createInstance();
        }

        public void beginFrame(float progress) {
            ((ModelData)((ModelData)((ModelData)((ModelData)this.middle.loadIdentity().translate((Vec3i)this.instancePos)).centre()).rotateY((double)this.angleY)).rotateX((double)this.angleX)).unCentre();
            ((ModelData)((ModelData)((ModelData)((ModelData)this.top.loadIdentity().translate((Vec3i)this.instancePos)).centre()).rotateY((double)this.angleY)).rotateX((double)this.angleX)).unCentre();
            this.middle.translate(0.0, (double)(progress * 0.5f + 0.375f), 0.0);
            this.top.translate(0.0, (double)progress, 0.0);
        }

        public void tick(boolean lit) {
            if (this.lit != lit) {
                this.lit = lit;
                PartialModel middleForState = lit ? CAPartials.PORTABLE_ENERGY_INTERFACE_MIDDLE_POWERED : CAPartials.PORTABLE_ENERGY_INTERFACE_MIDDLE;
                this.materialManager.defaultSolid().material(Materials.TRANSFORMED).getModel(middleForState, this.blockState).stealInstance((InstanceData)this.middle);
            }
        }

        public void remove() {
            this.middle.delete();
            this.top.delete();
        }
    }
}

