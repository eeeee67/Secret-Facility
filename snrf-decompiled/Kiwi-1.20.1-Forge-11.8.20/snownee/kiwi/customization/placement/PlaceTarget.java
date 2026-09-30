/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.util.ExtraCodecs
 */
package snownee.kiwi.customization.placement;

import com.mojang.serialization.Codec;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.ExtraCodecs;

public record PlaceTarget(Type type, ResourceLocation id) {
    public static final Codec<PlaceTarget> CODEC = ExtraCodecs.f_263723_.xmap(PlaceTarget::of, PlaceTarget::toString);

    public static PlaceTarget of(String s) {
        Type type = s.startsWith("@") ? Type.TEMPLATE : Type.BLOCK;
        ResourceLocation id = new ResourceLocation(s.substring(type.prefix.length()));
        return new PlaceTarget(type, id);
    }

    @Override
    public String toString() {
        return this.type.prefix + this.id;
    }

    public static enum Type {
        TEMPLATE("@"),
        BLOCK("");

        public final String prefix;

        private Type(String prefix) {
            this.prefix = prefix;
        }
    }
}

