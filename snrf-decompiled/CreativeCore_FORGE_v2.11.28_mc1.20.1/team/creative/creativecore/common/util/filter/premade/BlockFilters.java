/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.registries.BuiltInRegistries
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.nbt.ListTag
 *  net.minecraft.nbt.StringTag
 *  net.minecraft.nbt.Tag
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.tags.TagKey
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.state.properties.Property
 *  org.apache.commons.lang3.ArrayUtils
 */
package team.creative.creativecore.common.util.filter.premade;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.Property;
import org.apache.commons.lang3.ArrayUtils;
import team.creative.creativecore.common.util.CompoundSerializer;
import team.creative.creativecore.common.util.filter.Filter;

public class BlockFilters {
    public static Filter<Block> block(Block block) {
        return new BlockFilter(block);
    }

    public static Filter<Block> blocks(Block ... blocks) {
        return new BlocksFilter(blocks);
    }

    public static Filter<Block> instance(Class<? extends Block> clazz) {
        return new BlockClassFilter(clazz);
    }

    public static Filter<Block> and(Filter<Block> ... filters) {
        return Filter.and(filters);
    }

    public static Filter<Block> or(Filter<Block> ... filters) {
        return Filter.or(filters);
    }

    public static Filter<Block> not(Filter<Block> filter) {
        return Filter.not(filter);
    }

    public static Filter<Block> property(Property<?> property) {
        return new BlockPropertyFilter(property);
    }

    public static Filter<Block> tag(TagKey<Block> tag) {
        return new BlockTagFilter(tag);
    }

    static {
        Filter.SERIALIZER.register("block", BlockFilter.class);
        Filter.SERIALIZER.register("blocks", BlocksFilter.class);
        Filter.SERIALIZER.register("bclass", BlockClassFilter.class);
    }

    private static class BlockFilter
    implements Filter<Block>,
    CompoundSerializer {
        public final Block block;

        public BlockFilter(Block block) {
            this.block = block;
        }

        public BlockFilter(CompoundTag nbt) {
            this.block = (Block)BuiltInRegistries.f_256975_.m_7745_(new ResourceLocation(nbt.m_128461_("b")));
        }

        @Override
        public boolean is(Block t) {
            return t == this.block;
        }

        @Override
        public CompoundTag write() {
            CompoundTag nbt = new CompoundTag();
            nbt.m_128359_("b", BuiltInRegistries.f_256975_.m_7981_((Object)this.block).toString());
            return nbt;
        }
    }

    private static class BlocksFilter
    implements Filter<Block>,
    CompoundSerializer {
        public final Block[] blocks;

        public BlocksFilter(Block ... blocks) {
            this.blocks = blocks;
        }

        public BlocksFilter(CompoundTag nbt) {
            ListTag list = nbt.m_128437_("b", 8);
            this.blocks = new Block[list.size()];
            for (int i = 0; i < this.blocks.length; ++i) {
                this.blocks[i] = (Block)BuiltInRegistries.f_256975_.m_7745_(new ResourceLocation(list.m_128778_(i)));
            }
        }

        @Override
        public boolean is(Block t) {
            return ArrayUtils.contains((Object[])this.blocks, (Object)t);
        }

        @Override
        public CompoundTag write() {
            CompoundTag nbt = new CompoundTag();
            ListTag list = new ListTag();
            for (int i = 0; i < this.blocks.length; ++i) {
                list.add((Object)StringTag.m_129297_((String)BuiltInRegistries.f_256975_.m_7981_((Object)this.blocks[i]).toString()));
            }
            nbt.m_128365_("b", (Tag)list);
            return nbt;
        }
    }

    private static class BlockClassFilter
    implements Filter<Block>,
    CompoundSerializer {
        public final Class<? extends Block> clazz;

        public BlockClassFilter(Class<? extends Block> clazz) {
            this.clazz = clazz;
        }

        public BlockClassFilter(CompoundTag nbt) {
            Class<?> temp = null;
            try {
                temp = Class.forName(nbt.m_128461_("c"));
            }
            catch (Exception exception) {
                // empty catch block
            }
            this.clazz = temp;
        }

        @Override
        public boolean is(Block t) {
            return this.clazz != null && this.clazz.isInstance(t);
        }

        @Override
        public CompoundTag write() {
            CompoundTag nbt = new CompoundTag();
            nbt.m_128359_("c", this.clazz.getName());
            return nbt;
        }
    }

    private record BlockPropertyFilter(Property<?> property) implements Filter<Block>
    {
        @Override
        public boolean is(Block t) {
            return t.m_49966_().m_61138_(this.property);
        }
    }

    private record BlockTagFilter(TagKey<Block> tag) implements Filter<Block>
    {
        @Override
        public boolean is(Block t) {
            return t.m_204297_().m_203656_(this.tag);
        }
    }
}

