/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.registries.Registries
 *  net.minecraft.network.chat.Component
 *  net.minecraft.resources.ResourceKey
 *  net.minecraft.world.item.ArmorItem$Type
 *  net.minecraft.world.item.ArmorMaterial
 *  net.minecraft.world.item.ArmorMaterials
 *  net.minecraft.world.item.BlockItem
 *  net.minecraft.world.item.CreativeModeTab
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.Item$Properties
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.ItemLike
 *  net.minecraft.world.level.block.Block
 *  net.minecraftforge.common.ForgeSpawnEggItem
 *  net.minecraftforge.registries.DeferredRegister
 *  net.minecraftforge.registries.ForgeRegistries
 *  net.minecraftforge.registries.IForgeRegistry
 *  net.minecraftforge.registries.RegistryObject
 */
package software.bernie.example.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.ArmorMaterials;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.registries.RegistryObject;
import software.bernie.example.item.GeckoArmorItem;
import software.bernie.example.item.GeckoHabitatItem;
import software.bernie.example.item.JackInTheBoxItem;
import software.bernie.example.item.WolfArmorItem;
import software.bernie.example.registry.BlockRegistry;
import software.bernie.example.registry.EntityRegistry;

public final class ItemRegistry {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create((IForgeRegistry)ForgeRegistries.ITEMS, (String)"geckolib");
    public static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create((ResourceKey)Registries.f_279569_, (String)"geckolib");
    public static final RegistryObject<BlockItem> GECKO_HABITAT = ITEMS.register("gecko_habitat", () -> new GeckoHabitatItem((Block)BlockRegistry.GECKO_HABITAT.get(), new Item.Properties()));
    public static final RegistryObject<BlockItem> FERTILIZER = ITEMS.register("fertilizer", () -> new BlockItem((Block)BlockRegistry.FERTILIZER.get(), new Item.Properties()));
    public static final RegistryObject<JackInTheBoxItem> JACK_IN_THE_BOX = ITEMS.register("jack_in_the_box", () -> new JackInTheBoxItem(new Item.Properties()));
    public static final RegistryObject<WolfArmorItem> WOLF_ARMOR_HELMET = ITEMS.register("wolf_armor_helmet", () -> new WolfArmorItem((ArmorMaterial)ArmorMaterials.DIAMOND, ArmorItem.Type.HELMET, new Item.Properties()));
    public static final RegistryObject<WolfArmorItem> WOLF_ARMOR_CHESTPLATE = ITEMS.register("wolf_armor_chestplate", () -> new WolfArmorItem((ArmorMaterial)ArmorMaterials.DIAMOND, ArmorItem.Type.CHESTPLATE, new Item.Properties()));
    public static final RegistryObject<WolfArmorItem> WOLF_ARMOR_LEGGINGS = ITEMS.register("wolf_armor_leggings", () -> new WolfArmorItem((ArmorMaterial)ArmorMaterials.DIAMOND, ArmorItem.Type.LEGGINGS, new Item.Properties()));
    public static final RegistryObject<WolfArmorItem> WOLF_ARMOR_BOOTS = ITEMS.register("wolf_armor_boots", () -> new WolfArmorItem((ArmorMaterial)ArmorMaterials.DIAMOND, ArmorItem.Type.BOOTS, new Item.Properties()));
    public static final RegistryObject<GeckoArmorItem> GECKO_ARMOR_HELMET = ITEMS.register("gecko_armor_helmet", () -> new GeckoArmorItem((ArmorMaterial)ArmorMaterials.DIAMOND, ArmorItem.Type.HELMET, new Item.Properties()));
    public static final RegistryObject<GeckoArmorItem> GECKO_ARMOR_CHESTPLATE = ITEMS.register("gecko_armor_chestplate", () -> new GeckoArmorItem((ArmorMaterial)ArmorMaterials.DIAMOND, ArmorItem.Type.CHESTPLATE, new Item.Properties()));
    public static final RegistryObject<GeckoArmorItem> GECKO_ARMOR_LEGGINGS = ITEMS.register("gecko_armor_leggings", () -> new GeckoArmorItem((ArmorMaterial)ArmorMaterials.DIAMOND, ArmorItem.Type.LEGGINGS, new Item.Properties()));
    public static final RegistryObject<GeckoArmorItem> GECKO_ARMOR_BOOTS = ITEMS.register("gecko_armor_boots", () -> new GeckoArmorItem((ArmorMaterial)ArmorMaterials.DIAMOND, ArmorItem.Type.BOOTS, new Item.Properties()));
    public static final RegistryObject<ForgeSpawnEggItem> BAT_SPAWN_EGG = ITEMS.register("bat_spawn_egg", () -> new ForgeSpawnEggItem(EntityRegistry.BAT, 0x1F1F1F, 855309, new Item.Properties()));
    public static final RegistryObject<ForgeSpawnEggItem> BIKE_SPAWN_EGG = ITEMS.register("bike_spawn_egg", () -> new ForgeSpawnEggItem(EntityRegistry.BIKE, 13886438, 15331829, new Item.Properties()));
    public static final RegistryObject<ForgeSpawnEggItem> RACE_CAR_SPAWN_EGG = ITEMS.register("race_car_spawn_egg", () -> new ForgeSpawnEggItem(EntityRegistry.RACE_CAR, 10360342, 0x595959, new Item.Properties()));
    public static final RegistryObject<ForgeSpawnEggItem> PARASITE_SPAWN_EGG = ITEMS.register("parasite_spawn_egg", () -> new ForgeSpawnEggItem(EntityRegistry.PARASITE, 3154457, 0xACACAC, new Item.Properties()));
    public static final RegistryObject<ForgeSpawnEggItem> MUTANT_ZOMBIE_SPAWN_EGG = ITEMS.register("mutant_zombie_spawn_egg", () -> new ForgeSpawnEggItem(EntityRegistry.MUTANT_ZOMBIE, 3957302, 5740937, new Item.Properties()));
    public static final RegistryObject<ForgeSpawnEggItem> FAKE_GLASS_SPAWN_EGG = ITEMS.register("fake_glass_spawn_egg", () -> new ForgeSpawnEggItem(EntityRegistry.FAKE_GLASS, 0xDD0000, 14221303, new Item.Properties()));
    public static final RegistryObject<ForgeSpawnEggItem> COOL_KID_SPAWN_EGG = ITEMS.register("cool_kid_spawn_egg", () -> new ForgeSpawnEggItem(EntityRegistry.COOL_KID, 6236721, 7288382, new Item.Properties()));
    public static final RegistryObject<ForgeSpawnEggItem> GREMLIN_SPAWN_EGG = ITEMS.register("gremlin_spawn_egg", () -> new ForgeSpawnEggItem(EntityRegistry.GREMLIN, 0x505050, 0x606060, new Item.Properties()));
    public static final RegistryObject<CreativeModeTab> GECKOLIB_TAB = TABS.register("geckolib_examples", () -> CreativeModeTab.builder().m_257941_((Component)Component.m_237115_((String)"itemGroup.geckolib.geckolib_examples")).m_257737_(() -> new ItemStack((ItemLike)JACK_IN_THE_BOX.get())).m_257501_((enabledFeatures, entries) -> {
        entries.m_246326_((ItemLike)JACK_IN_THE_BOX.get());
        entries.m_246326_((ItemLike)GECKO_ARMOR_HELMET.get());
        entries.m_246326_((ItemLike)GECKO_ARMOR_CHESTPLATE.get());
        entries.m_246326_((ItemLike)GECKO_ARMOR_LEGGINGS.get());
        entries.m_246326_((ItemLike)GECKO_ARMOR_BOOTS.get());
        entries.m_246326_((ItemLike)WOLF_ARMOR_HELMET.get());
        entries.m_246326_((ItemLike)WOLF_ARMOR_CHESTPLATE.get());
        entries.m_246326_((ItemLike)WOLF_ARMOR_LEGGINGS.get());
        entries.m_246326_((ItemLike)WOLF_ARMOR_BOOTS.get());
        entries.m_246326_((ItemLike)GECKO_HABITAT.get());
        entries.m_246326_((ItemLike)FERTILIZER.get());
        entries.m_246326_((ItemLike)BAT_SPAWN_EGG.get());
        entries.m_246326_((ItemLike)BIKE_SPAWN_EGG.get());
        entries.m_246326_((ItemLike)RACE_CAR_SPAWN_EGG.get());
        entries.m_246326_((ItemLike)PARASITE_SPAWN_EGG.get());
        entries.m_246326_((ItemLike)MUTANT_ZOMBIE_SPAWN_EGG.get());
        entries.m_246326_((ItemLike)GREMLIN_SPAWN_EGG.get());
        entries.m_246326_((ItemLike)FAKE_GLASS_SPAWN_EGG.get());
        entries.m_246326_((ItemLike)COOL_KID_SPAWN_EGG.get());
    }).m_257652_());
}

