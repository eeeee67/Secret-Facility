/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 *  com.google.common.collect.ImmutableMap$Builder
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.DynamicOps
 */
package snownee.kiwi.customization.block.loader;

import com.google.common.collect.ImmutableMap;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DynamicOps;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import snownee.kiwi.AbstractModule;
import snownee.kiwi.KiwiGO;
import snownee.kiwi.KiwiModule;
import snownee.kiwi.customization.CustomizationRegistries;
import snownee.kiwi.customization.block.component.ConsumableComponent;
import snownee.kiwi.customization.block.component.CycleVariantsComponent;
import snownee.kiwi.customization.block.component.DirectionalComponent;
import snownee.kiwi.customization.block.component.FrontAndTopComponent;
import snownee.kiwi.customization.block.component.HorizontalAxisComponent;
import snownee.kiwi.customization.block.component.HorizontalComponent;
import snownee.kiwi.customization.block.component.KBlockComponent;
import snownee.kiwi.customization.block.component.MouldingComponent;
import snownee.kiwi.customization.block.component.SimplePropertiesComponent;
import snownee.kiwi.customization.block.component.StackableComponent;
import snownee.kiwi.customization.block.component.WaterLoggableComponent;
import snownee.kiwi.util.codec.JavaOps;

@KiwiModule(value="block_components")
public class KBlockComponents
extends AbstractModule {
    @KiwiModule.Name(value="minecraft:directional")
    public static final KiwiGO<KBlockComponent.Type<DirectionalComponent>> DIRECTIONAL = KBlockComponents.register(DirectionalComponent.CODEC);
    @KiwiModule.Name(value="minecraft:horizontal")
    public static final KiwiGO<KBlockComponent.Type<HorizontalComponent>> HORIZONTAL = KBlockComponents.register(HorizontalComponent.CODEC);
    @KiwiModule.Name(value="minecraft:horizontal_axis")
    public static final KiwiGO<KBlockComponent.Type<HorizontalAxisComponent>> HORIZONTAL_AXIS = KBlockComponents.register(HorizontalAxisComponent.CODEC);
    @KiwiModule.Name(value="minecraft:front_and_top")
    public static final KiwiGO<KBlockComponent.Type<FrontAndTopComponent>> FRONT_AND_TOP = KBlockComponents.register(Codec.unit((Object)FrontAndTopComponent.getInstance()));
    @KiwiModule.Name(value="minecraft:moulding")
    public static final KiwiGO<KBlockComponent.Type<MouldingComponent>> MOULDING = KBlockComponents.register(Codec.unit((Object)MouldingComponent.getInstance()));
    @KiwiModule.Name(value="minecraft:water_loggable")
    public static final KiwiGO<KBlockComponent.Type<WaterLoggableComponent>> WATER_LOGGABLE = KBlockComponents.register(Codec.unit((Object)WaterLoggableComponent.getInstance()));
    @KiwiModule.Name(value="minecraft:consumable")
    public static final KiwiGO<KBlockComponent.Type<ConsumableComponent>> CONSUMABLE = KBlockComponents.register(ConsumableComponent.CODEC);
    @KiwiModule.Name(value="minecraft:stackable")
    public static final KiwiGO<KBlockComponent.Type<StackableComponent>> STACKABLE = KBlockComponents.register(StackableComponent.CODEC);
    @KiwiModule.Name(value="minecraft:cycle_variants")
    public static final KiwiGO<KBlockComponent.Type<CycleVariantsComponent>> CYCLE_VARIANTS = KBlockComponents.register(CycleVariantsComponent.CODEC);
    @KiwiModule.Name(value="minecraft:simple")
    public static final KiwiGO<KBlockComponent.Type<SimplePropertiesComponent>> SIMPLE_PROPERTIES = KBlockComponents.register(SimplePropertiesComponent.CODEC);
    private static Map<KBlockComponent.Type<?>, KBlockComponent> SIMPLE_INSTANCES;

    private static <T extends KBlockComponent> KiwiGO<KBlockComponent.Type<T>> register(Codec<T> codec) {
        return KBlockComponents.go(() -> new KBlockComponent.Type(codec));
    }

    public static KBlockComponent getSimpleInstance(KBlockComponent.Type<?> type) {
        if (SIMPLE_INSTANCES == null) {
            ImmutableMap.Builder builder = ImmutableMap.builder();
            for (KBlockComponent.Type type1 : CustomizationRegistries.BLOCK_COMPONENT) {
                Optional component = type1.codec().parse((DynamicOps)JavaOps.INSTANCE, Map.of()).result();
                component.ifPresent($ -> builder.put((Object)type1, $));
            }
            SIMPLE_INSTANCES = builder.build();
        }
        return Objects.requireNonNull(SIMPLE_INSTANCES.get(type), () -> "No simple instance for " + type);
    }
}

