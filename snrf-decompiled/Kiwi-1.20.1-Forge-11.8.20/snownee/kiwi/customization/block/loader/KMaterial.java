/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  net.minecraft.util.ExtraCodecs
 *  net.minecraft.world.level.block.SoundType
 *  net.minecraft.world.level.block.state.properties.NoteBlockInstrument
 *  net.minecraft.world.level.material.MapColor
 */
package snownee.kiwi.customization.block.loader;

import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import snownee.kiwi.util.codec.CustomizationCodecs;

public record KMaterial(float destroyTime, float explosionResistance, SoundType soundType, MapColor defaultMapColor, NoteBlockInstrument instrument, boolean requiresCorrectToolForDrops, boolean ignitedByLava, int igniteOdds, int burnOdds) {
    public static final Codec<KMaterial> DIRECT_CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codec.FLOAT.optionalFieldOf("destroy_time", (Object)Float.valueOf(1.5f)).forGetter(KMaterial::destroyTime), (App)Codec.FLOAT.optionalFieldOf("explosion_resistance", (Object)Float.valueOf(6.0f)).forGetter(KMaterial::explosionResistance), (App)CustomizationCodecs.SOUND_TYPE_CODEC.optionalFieldOf("sound_type", (Object)SoundType.f_56742_).forGetter(KMaterial::soundType), (App)CustomizationCodecs.MAP_COLOR_CODEC.optionalFieldOf("map_color", (Object)MapColor.f_283947_).forGetter(KMaterial::defaultMapColor), (App)CustomizationCodecs.INSTRUMENT_CODEC.optionalFieldOf("instrument", (Object)NoteBlockInstrument.HARP).forGetter(KMaterial::instrument), (App)Codec.BOOL.optionalFieldOf("requires_correct_tool", (Object)false).forGetter(KMaterial::requiresCorrectToolForDrops), (App)Codec.BOOL.optionalFieldOf("ignited_by_lava", (Object)false).forGetter(KMaterial::ignitedByLava), (App)ExtraCodecs.f_144628_.optionalFieldOf("ignite_odds", (Object)0).forGetter(KMaterial::igniteOdds), (App)ExtraCodecs.f_144628_.optionalFieldOf("burn_odds", (Object)0).forGetter(KMaterial::burnOdds)).apply((Applicative)instance, KMaterial::new));
}

