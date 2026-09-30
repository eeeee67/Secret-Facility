/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.BiMap
 *  com.google.common.collect.HashBiMap
 *  com.mojang.serialization.Codec
 *  net.minecraft.core.Direction
 */
package snownee.kiwi.customization.placement;

import com.google.common.collect.BiMap;
import com.google.common.collect.HashBiMap;
import com.mojang.serialization.Codec;
import java.util.Map;
import java.util.Objects;
import java.util.function.BiPredicate;
import java.util.stream.Collectors;
import net.minecraft.core.Direction;
import snownee.kiwi.util.codec.CustomizationCodecs;

public record TagTestOperator(String name, BiPredicate<String, String> test) {
    private static final Map<String, String> OPPOSITE_LOOKUP = Direction.m_235666_().collect(Collectors.toUnmodifiableMap(Direction::m_7912_, $ -> $.m_122424_().m_7912_()));
    public static final BiMap<String, TagTestOperator> VALUES = HashBiMap.create((int)4);
    public static final TagTestOperator EQUAL = new TagTestOperator("==", Objects::equals);
    public static final Codec<TagTestOperator> CODEC = CustomizationCodecs.simpleByNameCodec(VALUES);

    public static void register(TagTestOperator operator) {
        VALUES.put((Object)operator.name, (Object)operator);
    }

    static {
        TagTestOperator.register(EQUAL);
        TagTestOperator.register(new TagTestOperator("!=", (a, b) -> !Objects.equals(a, b)));
        TagTestOperator.register(new TagTestOperator("true", (a, b) -> true));
        TagTestOperator.register(new TagTestOperator("is_opposite", (a, b) -> Objects.equals(OPPOSITE_LOOKUP.get(a), b)));
    }
}

