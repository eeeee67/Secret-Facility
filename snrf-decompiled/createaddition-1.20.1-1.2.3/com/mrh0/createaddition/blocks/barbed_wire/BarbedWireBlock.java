/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.core.Direction$Axis
 *  net.minecraft.sounds.SoundEvents
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.item.context.BlockPlaceContext
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.state.BlockBehaviour$Properties
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.block.state.StateDefinition$Builder
 *  net.minecraft.world.level.block.state.properties.BlockStateProperties
 *  net.minecraft.world.level.block.state.properties.BooleanProperty
 *  net.minecraft.world.level.block.state.properties.DirectionProperty
 *  net.minecraft.world.level.block.state.properties.Property
 *  net.minecraft.world.phys.Vec3
 *  net.minecraftforge.common.IForgeShearable
 */
package com.mrh0.createaddition.blocks.barbed_wire;

import com.mrh0.createaddition.config.Config;
import com.mrh0.createaddition.index.CADamageTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.IForgeShearable;

public class BarbedWireBlock
extends Block
implements IForgeShearable {
    public static final BooleanProperty VERTICAL = BooleanProperty.m_61465_((String)"vertical");
    public static final DirectionProperty HORIZONTAL_FACING = BlockStateProperties.f_61374_;

    public BarbedWireBlock(BlockBehaviour.Properties props) {
        super(props);
        this.m_49959_((BlockState)((BlockState)this.m_49966_().m_61124_((Property)VERTICAL, (Comparable)Boolean.valueOf(false))).m_61124_((Property)HORIZONTAL_FACING, (Comparable)Direction.NORTH));
    }

    public void m_7892_(BlockState state, Level level, BlockPos pos, Entity entity) {
        double delta = Math.abs(entity.m_20185_() - entity.f_19790_) + Math.abs(entity.m_20186_() - entity.f_19791_) + Math.abs(entity.m_20189_() - entity.f_19792_);
        if (entity instanceof LivingEntity && delta > 0.0 && entity.m_6469_(CADamageTypes.barbedWire(level), ((Double)Config.BARBED_WIRE_DAMAGE.get()).floatValue())) {
            entity.m_5496_(SoundEvents.f_12274_, 1.0f, 1.0f);
        }
        entity.m_7601_(state, new Vec3(0.25, (double)0.05f, 0.25));
    }

    protected void m_7926_(StateDefinition.Builder<Block, BlockState> builder) {
        builder.m_61104_(new Property[]{VERTICAL, HORIZONTAL_FACING});
    }

    public BlockState m_5573_(BlockPlaceContext c) {
        if (c.m_43723_() == null) {
            return this.m_49966_();
        }
        if (c.m_43719_().m_122434_() == Direction.Axis.Y) {
            return (BlockState)((BlockState)this.m_49966_().m_61124_((Property)HORIZONTAL_FACING, (Comparable)(c.m_43723_().m_6144_() ? c.m_8125_().m_122427_() : c.m_8125_()))).m_61124_((Property)VERTICAL, (Comparable)Boolean.valueOf(false));
        }
        return (BlockState)((BlockState)this.m_49966_().m_61124_((Property)HORIZONTAL_FACING, (Comparable)c.m_43719_().m_122424_())).m_61124_((Property)VERTICAL, (Comparable)Boolean.valueOf(true));
    }
}

