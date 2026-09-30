/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.foundation.utility.VoxelShaper
 *  javax.annotation.ParametersAreNonnullByDefault
 *  net.minecraft.MethodsReturnNonnullByDefault
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.util.StringRepresentable
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.state.BlockBehaviour$Properties
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.block.state.StateDefinition$Builder
 *  net.minecraft.world.level.block.state.properties.EnumProperty
 *  net.minecraft.world.level.block.state.properties.Property
 *  net.minecraft.world.phys.shapes.CollisionContext
 */
package com.railwayteam.railways.content.buffer.single_deco;

import com.railwayteam.railways.Railways;
import com.railwayteam.railways.content.buffer.BlockStateBlockItemGroup;
import com.railwayteam.railways.content.buffer.single_deco.AbstractDyeableSingleBufferBlock;
import com.railwayteam.railways.registry.CRBlocks;
import com.railwayteam.railways.registry.CRShapes;
import com.simibubi.create.foundation.utility.VoxelShaper;
import java.util.Locale;
import javax.annotation.ParametersAreNonnullByDefault;
import net.minecraft.MethodsReturnNonnullByDefault;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.phys.shapes.CollisionContext;

@ParametersAreNonnullByDefault
@MethodsReturnNonnullByDefault
public class LinkPinBlock
extends AbstractDyeableSingleBufferBlock
implements BlockStateBlockItemGroup.GroupedBlock {
    public static final EnumProperty<Style> STYLE = EnumProperty.m_61587_((String)"style", Style.class);

    public LinkPinBlock(BlockBehaviour.Properties properties) {
        super(properties);
        this.m_49959_((BlockState)this.m_49966_().m_61124_(STYLE, (Comparable)((Object)Style.LINK)));
    }

    @Override
    protected void m_7926_(StateDefinition.Builder<Block, BlockState> builder) {
        super.m_7926_((StateDefinition.Builder<Block, BlockState>)builder.m_61104_(new Property[]{STYLE}));
    }

    @Override
    protected BlockState cycleStyle(BlockState originalState, Direction targetedFace) {
        return (BlockState)originalState.m_61122_(STYLE);
    }

    @Override
    protected VoxelShaper getShaper(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return switch ((Style)((Object)state.m_61143_(STYLE))) {
            default -> throw new IncompatibleClassChangeError();
            case Style.LINK, Style.LINKLESS -> CRShapes.LINK_PIN;
            case Style.KNUCKLE, Style.KNUCKLE_SPLIT -> CRShapes.KNUCKLE;
            case Style.SCREWLINK -> CRShapes.SCREWLINK;
        };
    }

    public ItemStack m_7397_(BlockGetter level, BlockPos pos, BlockState state) {
        return CRBlocks.LINK_AND_PIN_GROUP.get((Style)((Object)state.m_61143_(STYLE))).asStack();
    }

    public static enum Style implements StringRepresentable,
    BlockStateBlockItemGroup.IStyle<Void>
    {
        LINK("link_and_pin", "Link 'n Pin"),
        LINKLESS("link_and_pin_linkless", "Linkless Link 'n Pin"),
        KNUCKLE("knuckle_coupler", "Knuckle Coupler"),
        KNUCKLE_SPLIT("split_knuckle_coupler", "Split Knuckle Coupler"),
        SCREWLINK("screwlink_coupler", "Screwlink Coupler");

        private final String model;
        private final String langName;

        private Style(String model, String langName) {
            this.model = model;
            this.langName = langName;
        }

        public ResourceLocation getModel() {
            return Railways.asResource("block/buffer/single_deco/" + this.model);
        }

        @Override
        public ResourceLocation getModel(Void context) {
            return this.getModel();
        }

        @Override
        public String getBlockId(Void context) {
            return this.model;
        }

        @Override
        public String getLangName(Void context) {
            return this.langName;
        }

        public String m_7912_() {
            return this.name().toLowerCase(Locale.ROOT);
        }
    }
}

