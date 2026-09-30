/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.Registry
 *  net.minecraft.core.registries.BuiltInRegistries
 *  net.minecraft.resources.ResourceKey
 *  net.minecraft.resources.ResourceLocation
 */
package snownee.kiwi.datagen;

import java.util.function.Consumer;
import java.util.stream.Stream;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import snownee.kiwi.KiwiModule;
import snownee.kiwi.KiwiModules;

public interface GameObjectLookup {
    public static <T> Stream<T> all(ResourceKey<Registry<T>> type, String modId) {
        Registry registry = (Registry)BuiltInRegistries.f_257047_.m_7745_(type.m_135782_());
        return registry.m_123024_().filter($ -> registry.m_7981_($).m_135827_().equals(modId));
    }

    public static <T> Stream<OptionalEntry<T>> fromModules(ResourceKey<Registry<T>> type, String ... ids) {
        Registry registry = (Registry)BuiltInRegistries.f_257047_.m_7745_(type.m_135782_());
        return Stream.of(ids).map(ResourceLocation::new).map(KiwiModules::get).mapMulti(($, consumer) -> {
            boolean optional = $.module.getClass().getDeclaredAnnotation(KiwiModule.Optional.class) != null;
            $.getRegistries(registry).stream().map($$ -> $$).map($$ -> new OptionalEntry<Object>($$, optional)).forEach((Consumer<OptionalEntry>)consumer);
        });
    }

    public record OptionalEntry<T>(T object, boolean optional) {
    }
}

