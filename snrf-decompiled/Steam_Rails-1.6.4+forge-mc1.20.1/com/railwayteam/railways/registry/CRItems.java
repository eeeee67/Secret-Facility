/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.processing.sequenced.SequencedAssemblyItem
 *  com.simibubi.create.content.trains.track.TrackMaterial
 *  com.simibubi.create.foundation.data.CreateRegistrate
 *  com.tterrag.registrate.builders.ItemBuilder
 *  com.tterrag.registrate.providers.RegistrateRecipeProvider
 *  com.tterrag.registrate.util.entry.ItemEntry
 *  com.tterrag.registrate.util.nullness.NonNullSupplier
 *  io.github.fabricators_of_create.porting_lib.models.generators.item.ItemModelBuilder
 *  net.minecraft.advancements.CriterionTriggerInstance
 *  net.minecraft.advancements.critereon.InventoryChangeTrigger$TriggerInstance
 *  net.minecraft.core.registries.Registries
 *  net.minecraft.data.recipes.RecipeCategory
 *  net.minecraft.data.recipes.ShapelessRecipeBuilder
 *  net.minecraft.resources.ResourceKey
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.tags.TagKey
 *  net.minecraft.world.entity.vehicle.AbstractMinecart$Type
 *  net.minecraft.world.item.DyeColor
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.Items
 *  net.minecraft.world.item.MinecartItem
 *  net.minecraft.world.level.ItemLike
 */
package com.railwayteam.railways.registry;

import com.railwayteam.railways.Railways;
import com.railwayteam.railways.base.data.recipe.RailwaysRecipeProvider;
import com.railwayteam.railways.content.conductor.ConductorCapItem;
import com.railwayteam.railways.content.conductor.remote_lens.RemoteLensItem;
import com.railwayteam.railways.content.minecarts.MinecartJukebox;
import com.railwayteam.railways.content.minecarts.MinecartWorkbench;
import com.railwayteam.railways.multiloader.CommonTags;
import com.railwayteam.railways.registry.CRTags;
import com.railwayteam.railways.util.TextUtils;
import com.simibubi.create.content.processing.sequenced.SequencedAssemblyItem;
import com.simibubi.create.content.trains.track.TrackMaterial;
import com.simibubi.create.foundation.data.CreateRegistrate;
import com.tterrag.registrate.builders.ItemBuilder;
import com.tterrag.registrate.providers.RegistrateRecipeProvider;
import com.tterrag.registrate.util.entry.ItemEntry;
import com.tterrag.registrate.util.nullness.NonNullSupplier;
import io.github.fabricators_of_create.porting_lib.models.generators.item.ItemModelBuilder;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.function.Consumer;
import net.minecraft.advancements.CriterionTriggerInstance;
import net.minecraft.advancements.critereon.InventoryChangeTrigger;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.vehicle.AbstractMinecart;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.MinecartItem;
import net.minecraft.world.level.ItemLike;

public class CRItems {
    private static final CreateRegistrate REGISTRATE = Railways.registrate();
    public static final TagKey<Item> CONDUCTOR_CAPS = CRTags.AllItemTags.CONDUCTOR_CAPS.tag;
    public static final ItemEntry<? extends Item> ITEM_BENCHCART = CRItems.makeMinecart("benchcart", MinecartWorkbench.TYPE).recipe((ctx, prov) -> ShapelessRecipeBuilder.m_245498_((RecipeCategory)RecipeCategory.TRANSPORTATION, (ItemLike)((ItemLike)ctx.get())).m_126209_((ItemLike)Items.f_42449_).m_206419_(CommonTags.WORKBENCH.tag).m_126132_("hasitem", (CriterionTriggerInstance)InventoryChangeTrigger.TriggerInstance.m_43199_((ItemLike[])new ItemLike[]{Items.f_42449_})).m_176498_((Consumer)prov)).lang("Minecart with Workbench").register();
    public static final ItemEntry<? extends Item> ITEM_JUKEBOXCART = CRItems.makeMinecart("jukeboxcart", MinecartJukebox.TYPE).recipe((ctx, prov) -> ShapelessRecipeBuilder.m_245498_((RecipeCategory)RecipeCategory.TRANSPORTATION, (ItemLike)((ItemLike)ctx.get())).m_126209_((ItemLike)Items.f_42449_).m_126209_((ItemLike)Items.f_41984_).m_126132_("hasitem", (CriterionTriggerInstance)InventoryChangeTrigger.TriggerInstance.m_43199_((ItemLike[])new ItemLike[]{Items.f_42449_})).m_176498_((Consumer)prov)).lang("Minecart with Jukebox").register();
    public static final ItemEntry<? extends RemoteLensItem> REMOTE_LENS = REGISTRATE.item("remote_lens", RemoteLensItem::new).lang("Remote Lens").register();
    public static final EnumMap<DyeColor, ItemEntry<ConductorCapItem>> ITEM_CONDUCTOR_CAP = new EnumMap(DyeColor.class);
    public static final EnumMap<DyeColor, ItemEntry<SequencedAssemblyItem>> ITEM_INCOMPLETE_CONDUCTOR_CAP = new EnumMap(DyeColor.class);
    public static final Map<TrackMaterial, ItemEntry<SequencedAssemblyItem>> ITEM_INCOMPLETE_TRACK = new HashMap<TrackMaterial, ItemEntry<SequencedAssemblyItem>>();

    public static TagKey<Item> makeItemTag(String mod, String path) {
        return TagKey.m_203882_((ResourceKey)Registries.f_256913_, (ResourceLocation)new ResourceLocation(mod, path));
    }

    private static ItemBuilder<? extends Item, ?> makeMinecart(String name, AbstractMinecart.Type type) {
        return REGISTRATE.item(name, props -> new MinecartItem(type, props)).model((ctx, prov) -> ((ItemModelBuilder)prov.withExistingParent(name, prov.mcLoc("item/minecart"))).texture("layer0", prov.modLoc("item/" + name)));
    }

    public static Item woolByColor(DyeColor color) {
        return switch (color) {
            default -> throw new IncompatibleClassChangeError();
            case DyeColor.WHITE -> Items.f_41870_;
            case DyeColor.ORANGE -> Items.f_41871_;
            case DyeColor.MAGENTA -> Items.f_41872_;
            case DyeColor.LIGHT_BLUE -> Items.f_41873_;
            case DyeColor.YELLOW -> Items.f_41874_;
            case DyeColor.LIME -> Items.f_41875_;
            case DyeColor.PINK -> Items.f_41876_;
            case DyeColor.GRAY -> Items.f_41877_;
            case DyeColor.LIGHT_GRAY -> Items.f_41878_;
            case DyeColor.CYAN -> Items.f_41932_;
            case DyeColor.PURPLE -> Items.f_41933_;
            case DyeColor.BLUE -> Items.f_41934_;
            case DyeColor.BROWN -> Items.f_41935_;
            case DyeColor.GREEN -> Items.f_41936_;
            case DyeColor.RED -> Items.f_41937_;
            case DyeColor.BLACK -> Items.f_41938_;
        };
    }

    private static ItemEntry<SequencedAssemblyItem> sequencedIngredient(String name) {
        return REGISTRATE.item(name, SequencedAssemblyItem::new).register();
    }

    public static void register() {
    }

    static {
        for (DyeColor color : DyeColor.values()) {
            String colorName = TextUtils.titleCaseConversion(color.m_41065_().replace("_", " "));
            String colorReg = color.m_41065_().toLowerCase(Locale.ROOT);
            ITEM_INCOMPLETE_CONDUCTOR_CAP.put(color, (ItemEntry<SequencedAssemblyItem>)REGISTRATE.item(colorReg + "_incomplete_conductor_cap", SequencedAssemblyItem::new).model((dataGenContext, itemModelProvider) -> ((ItemModelBuilder)itemModelProvider.withExistingParent(colorReg + "_incomplete_conductor_cap", itemModelProvider.modLoc("item/incomplete_conductor_cap"))).texture("cap", itemModelProvider.modLoc("entity/caps/" + colorReg + "_conductor_cap"))).lang("Incomplete " + colorName + " Conductor's Cap").register());
            ITEM_CONDUCTOR_CAP.put(color, (ItemEntry<ConductorCapItem>)REGISTRATE.item(colorReg + "_conductor_cap", p -> ConductorCapItem.create(p, color)).model((dataGenContext, itemModelProvider) -> ((ItemModelBuilder)itemModelProvider.withExistingParent(colorReg + "_conductor_cap", itemModelProvider.modLoc("item/conductor_cap"))).texture("cap", itemModelProvider.modLoc("entity/caps/" + colorReg + "_conductor_cap"))).lang(colorName + " Conductor's Cap").tag(new TagKey[]{CONDUCTOR_CAPS}).properties(p -> p.m_41487_(1)).recipe((ctx, prov) -> ShapelessRecipeBuilder.m_245498_((RecipeCategory)RecipeCategory.COMBAT, (ItemLike)((ItemLike)ctx.get())).m_206419_(CONDUCTOR_CAPS).m_206419_(RailwaysRecipeProvider.Ingredients.dye(color)).m_126132_("hasitem", (CriterionTriggerInstance)RegistrateRecipeProvider.has(CONDUCTOR_CAPS)).m_126140_((Consumer)prov, new ResourceLocation("railways", "dying_existing_cap_" + colorReg))).register());
        }
        for (TrackMaterial material : TrackMaterial.allFromMod((String)"railways")) {
            ITEM_INCOMPLETE_TRACK.put(material, (ItemEntry<SequencedAssemblyItem>)REGISTRATE.item("track_incomplete_" + material.resourceName(), SequencedAssemblyItem::new).model((c, p) -> p.generated((NonNullSupplier)c, new ResourceLocation[]{Railways.asResource("item/track_incomplete/" + c.getName())})).lang("Incomplete " + material.langName + " Track").register());
        }
    }
}

