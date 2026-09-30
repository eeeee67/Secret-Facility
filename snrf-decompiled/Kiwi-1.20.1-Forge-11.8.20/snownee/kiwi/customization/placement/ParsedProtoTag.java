/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 *  net.minecraft.core.Direction
 *  net.minecraft.util.ExtraCodecs
 *  net.minecraft.world.level.block.Rotation
 *  net.minecraft.world.level.block.state.BlockState
 */
package snownee.kiwi.customization.placement;

import com.mojang.serialization.Codec;
import java.util.Locale;
import net.minecraft.core.Direction;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import snownee.kiwi.customization.block.KBlockUtils;

public record ParsedProtoTag(String prefix, String key, String value) {
    public static final Codec<ParsedProtoTag> CODEC = ExtraCodecs.f_263723_.xmap(ParsedProtoTag::of, ParsedProtoTag::toString);

    public static ParsedProtoTag of(String s) {
        String prefix;
        if (s.startsWith("*") || s.startsWith("@")) {
            prefix = s.substring(0, 1);
            s = s.substring(1);
        } else {
            prefix = "";
        }
        int i = s.indexOf(58);
        String key = i == -1 ? s : s.substring(0, i);
        String value = i == -1 ? "" : s.substring(i + 1);
        return new ParsedProtoTag(prefix, key, value);
    }

    public String prefixedKey() {
        return this.prefix + this.key;
    }

    public ParsedProtoTag resolve(BlockState blockState) {
        return this.resolve(blockState, Rotation.NONE);
    }

    public ParsedProtoTag resolve(BlockState blockState, Rotation rotation) {
        String newValue;
        if (this.isResolved()) {
            return this;
        }
        if (this.value.isEmpty()) {
            newValue = KBlockUtils.getValueString(blockState, this.key);
        } else {
            Direction direction = Direction.valueOf((String)this.value.toUpperCase(Locale.ENGLISH));
            newValue = rotation.m_55954_(direction).m_7912_();
        }
        return new ParsedProtoTag("", this.key, newValue);
    }

    public boolean isResolved() {
        return !this.prefix.equals("@");
    }

    @Override
    public String toString() {
        return this.prefix + this.key + (String)(this.value.isEmpty() ? "" : ":" + this.value);
    }
}

