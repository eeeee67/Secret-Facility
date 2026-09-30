/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 */
package snownee.kiwi.customization.item.loader;

import com.mojang.serialization.Codec;
import java.util.function.Supplier;
import snownee.kiwi.AbstractModule;
import snownee.kiwi.KiwiGO;
import snownee.kiwi.KiwiModule;
import snownee.kiwi.customization.item.loader.BlockItemTemplate;
import snownee.kiwi.customization.item.loader.BuiltInItemTemplate;
import snownee.kiwi.customization.item.loader.KItemTemplate;
import snownee.kiwi.customization.item.loader.SimpleItemTemplate;

@KiwiModule(value="item_templates")
public class KItemTemplates
extends AbstractModule {
    @KiwiModule.Name(value="minecraft:simple")
    public static final KiwiGO<KItemTemplate.Type<SimpleItemTemplate>> SIMPLE = KItemTemplates.register(SimpleItemTemplate::directCodec);
    @KiwiModule.Name(value="minecraft:built_in")
    public static final KiwiGO<KItemTemplate.Type<BuiltInItemTemplate>> BUILT_IN = KItemTemplates.register(BuiltInItemTemplate::directCodec);
    @KiwiModule.Name(value="minecraft:block")
    public static final KiwiGO<KItemTemplate.Type<BlockItemTemplate>> BLOCK = KItemTemplates.register(BlockItemTemplate::directCodec);

    private static <T extends KItemTemplate> KiwiGO<KItemTemplate.Type<T>> register(Supplier<Codec<T>> codec) {
        return KItemTemplates.go(() -> new KItemTemplate.Type(codec));
    }
}

