/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.foundation.utility.Lang
 *  dev.architectury.injectables.annotations.ExpectPlatform
 *  dev.architectury.injectables.annotations.ExpectPlatform$Transformed
 *  org.jetbrains.annotations.Nullable
 */
package com.railwayteam.railways.compat;

import com.railwayteam.railways.compat.forge.ModsImpl;
import com.simibubi.create.foundation.utility.Lang;
import dev.architectury.injectables.annotations.ExpectPlatform;
import java.util.Optional;
import java.util.function.Supplier;
import org.jetbrains.annotations.Nullable;

public final class Mods
extends Enum<Mods> {
    public static final /* enum */ Mods JOURNEYMAP = new Mods("journeymap-fabric");
    public static final /* enum */ Mods BIOMESOPLENTY = new Mods("biomesoplenty");
    public static final /* enum */ Mods BLUE_SKIES = new Mods("blue_skies");
    public static final /* enum */ Mods BYG = new Mods("byg");
    public static final /* enum */ Mods HEXCASTING = new Mods("hexcasting", true);
    public static final /* enum */ Mods TWILIGHTFOREST = new Mods("twilightforest");
    public static final /* enum */ Mods SODIUM = new Mods("sodium");
    public static final /* enum */ Mods VOICECHAT = new Mods("voicechat");
    public static final /* enum */ Mods FIGURA = new Mods("figura");
    public static final /* enum */ Mods NATURES_SPIRIT = new Mods("natures_spirit");
    public static final /* enum */ Mods CREATE_DD = new Mods("create_dd");
    public static final /* enum */ Mods QUARK = new Mods("quark");
    public static final /* enum */ Mods TFC = new Mods("tfc");
    public static final /* enum */ Mods MALILIB = new Mods("malilib");
    public static final /* enum */ Mods TWEAKEROO = new Mods("tweakeroo");
    public static final /* enum */ Mods EXTENDEDFLYWHEELS = new Mods("extendedflywheels");
    public final boolean isLoaded;
    public final boolean requiredForDataGen;
    @Nullable
    public final String fabricId;
    private static final /* synthetic */ Mods[] $VALUES;

    public static Mods[] values() {
        return (Mods[])$VALUES.clone();
    }

    public static Mods valueOf(String name) {
        return Enum.valueOf(Mods.class, name);
    }

    private Mods(String fabricId) {
        this(fabricId, false);
    }

    private Mods(String fabricId, boolean requiredForDataGen) {
        this.fabricId = fabricId;
        this.isLoaded = Mods.isModLoaded(this.asId(), fabricId);
        this.requiredForDataGen = requiredForDataGen;
    }

    public String asId() {
        return Lang.asId((String)this.name());
    }

    public String asFabricId() {
        return this.fabricId != null ? this.fabricId : this.asId();
    }

    public <T> Optional<T> runIfInstalled(Supplier<Supplier<T>> toRun) {
        if (this.isLoaded) {
            return Optional.of(toRun.get().get());
        }
        return Optional.empty();
    }

    public void executeIfInstalled(Supplier<Runnable> toExecute) {
        if (this.isLoaded) {
            toExecute.get().run();
        }
    }

    public void assertForDataGen() {
        assert (!this.requiredForDataGen || this.isLoaded);
    }

    /*
     * WARNING - void declaration
     */
    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static boolean isModLoaded(String id, @Nullable String fabricId) {
        void var1_1;
        return ModsImpl.isModLoaded(id, (String)var1_1);
    }

    private static /* synthetic */ Mods[] $values() {
        return new Mods[]{JOURNEYMAP, BIOMESOPLENTY, BLUE_SKIES, BYG, HEXCASTING, TWILIGHTFOREST, SODIUM, VOICECHAT, FIGURA, NATURES_SPIRIT, CREATE_DD, QUARK, TFC, MALILIB, TWEAKEROO, EXTENDEDFLYWHEELS};
    }

    static {
        $VALUES = Mods.$values();
    }
}

