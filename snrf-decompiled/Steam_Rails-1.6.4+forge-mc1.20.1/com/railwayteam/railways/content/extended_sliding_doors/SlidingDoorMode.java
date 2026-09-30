/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.decoration.slidingDoor.SlidingDoorBlock
 *  com.simibubi.create.foundation.blockEntity.behaviour.CenteredSideValueBoxTransform
 *  com.simibubi.create.foundation.blockEntity.behaviour.scrollValue.INamedIconOptions
 *  com.simibubi.create.foundation.gui.AllIcons
 *  com.simibubi.create.foundation.utility.AngleHelper
 *  com.simibubi.create.foundation.utility.Lang
 *  com.simibubi.create.foundation.utility.VecHelper
 *  net.minecraft.core.Direction
 *  net.minecraft.core.Direction$Axis
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.block.state.properties.Property
 *  net.minecraft.world.phys.Vec3
 */
package com.railwayteam.railways.content.extended_sliding_doors;

import com.railwayteam.railways.registry.CRIcons;
import com.simibubi.create.content.decoration.slidingDoor.SlidingDoorBlock;
import com.simibubi.create.foundation.blockEntity.behaviour.CenteredSideValueBoxTransform;
import com.simibubi.create.foundation.blockEntity.behaviour.scrollValue.INamedIconOptions;
import com.simibubi.create.foundation.gui.AllIcons;
import com.simibubi.create.foundation.utility.AngleHelper;
import com.simibubi.create.foundation.utility.Lang;
import com.simibubi.create.foundation.utility.VecHelper;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.phys.Vec3;

/*
 * Uses 'sealed' constructs - enablewith --sealed true
 */
public enum SlidingDoorMode implements INamedIconOptions
{
    NORMAL(CRIcons.I_DOOR_NORMAL),
    MANUAL(CRIcons.I_DOOR_MANUAL){

        @Override
        public boolean canOpenSpecially() {
            return false;
        }
    }
    ,
    SPECIAL(CRIcons.I_DOOR_SPECIAL){

        @Override
        public boolean canOpenManually() {
            return false;
        }
    }
    ,
    SPECIAL_INVERTED(CRIcons.I_DOOR_SPECIAL_INVERTED){

        @Override
        public boolean canOpenManually() {
            return false;
        }
    };

    private final String translationKey;
    private final AllIcons icon;

    private SlidingDoorMode(AllIcons icon) {
        this(icon, false);
    }

    private SlidingDoorMode(AllIcons icon, boolean stationBased) {
        this.icon = icon;
        this.translationKey = "sliding_door.mode." + Lang.asId((String)this.name());
    }

    public boolean canOpenManually() {
        return true;
    }

    public boolean canOpenSpecially() {
        return true;
    }

    public AllIcons getIcon() {
        return this.icon;
    }

    public String getTranslationKey() {
        return this.translationKey;
    }

    public static SlidingDoorMode fromNbt(CompoundTag nbt) {
        if (nbt == null) {
            return NORMAL;
        }
        return SlidingDoorMode.values()[Math.min(2, Math.max(0, nbt.m_128451_("ScrollValue")))];
    }

    public static interface IHasDoorMode {
        public SlidingDoorMode railways$getSlidingDoorMode();
    }

    public static class SlidingDoorValueBoxTransform
    extends CenteredSideValueBoxTransform {
        public SlidingDoorValueBoxTransform() {
            super((state, d) -> {
                Direction facing = (Direction)state.m_61143_((Property)SlidingDoorBlock.f_52726_);
                boolean showAtAll = (Boolean)state.m_61143_((Property)SlidingDoorBlock.VISIBLE) != false && (Boolean)state.m_61143_((Property)SlidingDoorBlock.f_52727_) == false;
                return showAtAll && (d == facing || d == facing.m_122424_());
            });
        }

        protected Vec3 getSouthLocation() {
            return VecHelper.voxelSpace((double)8.0, (double)8.0, (double)16.0);
        }

        public Vec3 getLocalOffset(BlockState state) {
            Vec3 location = VecHelper.voxelSpace((double)8.0, (double)8.0, (double)(state.m_61143_((Property)SlidingDoorBlock.f_52726_) == this.direction ? 3.0 : 16.0));
            location = VecHelper.rotateCentered((Vec3)location, (double)AngleHelper.horizontalAngle((Direction)this.getSide()), (Direction.Axis)Direction.Axis.Y);
            location = VecHelper.rotateCentered((Vec3)location, (double)AngleHelper.verticalAngle((Direction)this.getSide()), (Direction.Axis)Direction.Axis.X);
            return location;
        }
    }
}

