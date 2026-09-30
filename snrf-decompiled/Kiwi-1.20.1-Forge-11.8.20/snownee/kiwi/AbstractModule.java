/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 *  com.mojang.datafixers.types.Type
 *  net.minecraft.core.Registry
 *  net.minecraft.core.registries.Registries
 *  net.minecraft.resources.ResourceKey
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.tags.TagKey
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.item.CreativeModeTab$Builder
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.Item$Properties
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.entity.BlockEntity
 *  net.minecraft.world.level.block.entity.BlockEntityType
 *  net.minecraft.world.level.block.entity.BlockEntityType$BlockEntitySupplier
 *  net.minecraft.world.level.block.entity.BlockEntityType$Builder
 *  net.minecraft.world.level.block.state.BlockBehaviour
 *  net.minecraft.world.level.block.state.BlockBehaviour$Properties
 *  net.minecraft.world.level.material.Fluid
 *  net.minecraftforge.data.event.GatherDataEvent
 */
package snownee.kiwi;

import com.google.common.collect.Maps;
import com.mojang.datafixers.types.Type;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Supplier;
import java.util.stream.Stream;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.Fluid;
import net.minecraftforge.data.event.GatherDataEvent;
import snownee.kiwi.KiwiGO;
import snownee.kiwi.KiwiTabBuilder;
import snownee.kiwi.ModuleInfo;
import snownee.kiwi.block.entity.InheritanceBlockEntityType;
import snownee.kiwi.block.entity.TagBasedBlockEntityType;
import snownee.kiwi.loader.event.ClientInitEvent;
import snownee.kiwi.loader.event.InitEvent;
import snownee.kiwi.loader.event.PostInitEvent;
import snownee.kiwi.loader.event.ServerInitEvent;

public abstract class AbstractModule {
    protected final Map<Object, BiConsumer<ModuleInfo, ?>> decorators = Maps.newHashMap();
    public ResourceLocation uid;

    protected static <T> KiwiGO<T> go(Supplier<? extends T> factory) {
        return new KiwiGO<T>(factory);
    }

    protected static <T> KiwiGO<T> go(Supplier<? extends T> factory, Supplier<Object> registry) {
        return new KiwiGO.RegistrySpecified<T>(factory, registry);
    }

    protected static Item.Properties itemProp() {
        return new Item.Properties();
    }

    protected static BlockBehaviour.Properties blockProp() {
        return BlockBehaviour.Properties.m_284310_();
    }

    protected static BlockBehaviour.Properties blockProp(BlockBehaviour block) {
        return BlockBehaviour.Properties.m_60926_((BlockBehaviour)block);
    }

    public static <T extends BlockEntity> KiwiGO<BlockEntityType<T>> blockEntity(BlockEntityType.BlockEntitySupplier<? extends T> factory, Type<?> datafixer, Supplier<? extends Block> ... blocks) {
        return AbstractModule.go(() -> BlockEntityType.Builder.m_155273_((BlockEntityType.BlockEntitySupplier)factory, (Block[])((Block[])Stream.of(blocks).map(Supplier::get).toArray(Block[]::new))).m_58966_(datafixer));
    }

    @Deprecated
    public static <T extends BlockEntity> KiwiGO<BlockEntityType<T>> blockEntity(BlockEntityType.BlockEntitySupplier<? extends T> factory, Type<?> datafixer, TagKey<Block> blockTag) {
        return AbstractModule.go(() -> new TagBasedBlockEntityType(factory, blockTag, datafixer));
    }

    public static <T extends BlockEntity> KiwiGO<BlockEntityType<T>> blockEntity(BlockEntityType.BlockEntitySupplier<? extends T> factory, Type<?> datafixer, Class<? extends Block> blockClass) {
        return AbstractModule.go(() -> new InheritanceBlockEntityType(factory, blockClass, datafixer));
    }

    public static CreativeModeTab.Builder itemCategory(String namespace, String path, Supplier<ItemStack> icon) {
        return new KiwiTabBuilder(new ResourceLocation(namespace, path)).m_257737_(icon);
    }

    public static TagKey<Item> itemTag(String namespace, String path) {
        return AbstractModule.tag(Registries.f_256913_, namespace, path);
    }

    public static TagKey<EntityType<?>> entityTag(String namespace, String path) {
        return AbstractModule.tag(Registries.f_256939_, namespace, path);
    }

    public static TagKey<Block> blockTag(String namespace, String path) {
        return AbstractModule.tag(Registries.f_256747_, namespace, path);
    }

    public static TagKey<Fluid> fluidTag(String namespace, String path) {
        return AbstractModule.tag(Registries.f_256808_, namespace, path);
    }

    public static <T> TagKey<T> tag(ResourceKey<? extends Registry<T>> registryKey, String namespace, String path) {
        return TagKey.m_203882_(registryKey, (ResourceLocation)new ResourceLocation(namespace, path));
    }

    protected void preInit() {
    }

    protected void init(InitEvent event) {
    }

    protected void clientInit(ClientInitEvent event) {
    }

    protected void serverInit(ServerInitEvent event) {
    }

    protected void postInit(PostInitEvent event) {
    }

    @Deprecated
    protected void gatherData(GatherDataEvent event) {
    }

    public ResourceLocation RL(String path) {
        return new ResourceLocation(this.uid.m_135827_(), path);
    }
}

