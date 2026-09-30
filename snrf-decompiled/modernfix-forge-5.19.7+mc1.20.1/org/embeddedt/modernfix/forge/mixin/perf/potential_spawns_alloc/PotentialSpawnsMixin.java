/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.util.random.WeightedRandomList
 *  net.minecraft.world.entity.MobCategory
 *  net.minecraft.world.level.LevelAccessor
 *  net.minecraft.world.level.biome.MobSpawnSettings$SpawnerData
 *  net.minecraftforge.event.level.LevelEvent$PotentialSpawns
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Mutable
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.Redirect
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package org.embeddedt.modernfix.forge.mixin.perf.potential_spawns_alloc;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.util.random.WeightedRandomList;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.biome.MobSpawnSettings;
import net.minecraftforge.event.level.LevelEvent;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={LevelEvent.PotentialSpawns.class})
public class PotentialSpawnsMixin {
    @Shadow(remap=false)
    @Final
    @Mutable
    private List<MobSpawnSettings.SpawnerData> view;
    @Shadow(remap=false)
    @Final
    @Mutable
    private List<MobSpawnSettings.SpawnerData> list;
    private static final ArrayList<MobSpawnSettings.SpawnerData> SENTINEL = new ArrayList();

    @Redirect(method={"<init>"}, at=@At(value="NEW", target="java/util/ArrayList", ordinal=1))
    private ArrayList<?> avoidListAlloc1() {
        return SENTINEL;
    }

    @Redirect(method={"<init>"}, at=@At(value="NEW", target="java/util/ArrayList", ordinal=0))
    private ArrayList<?> avoidListAlloc2(Collection c) {
        return SENTINEL;
    }

    @Redirect(method={"<init>"}, at=@At(value="INVOKE", target="Ljava/util/Collections;unmodifiableList(Ljava/util/List;)Ljava/util/List;"))
    private List<?> avoidListAlloc3(List<?> l) {
        return null;
    }

    @Inject(method={"<init>"}, at={@At(value="RETURN")})
    private void initializeSmartLists(LevelAccessor level, MobCategory category, BlockPos pos, WeightedRandomList<MobSpawnSettings.SpawnerData> oldList, CallbackInfo ci) {
        this.view = oldList.m_146338_();
        this.list = null;
    }

    private void mfix$populateList() {
        if (this.list == null) {
            this.list = new ArrayList<MobSpawnSettings.SpawnerData>(this.view);
            this.view = Collections.unmodifiableList(this.list);
        }
    }

    @Inject(method={"addSpawnerData"}, at={@At(value="HEAD")}, remap=false)
    private void populateList(MobSpawnSettings.SpawnerData data, CallbackInfo ci) {
        this.mfix$populateList();
    }

    @Inject(method={"removeSpawnerData"}, at={@At(value="HEAD")}, remap=false)
    private void populateList(MobSpawnSettings.SpawnerData data, CallbackInfoReturnable<Boolean> cir) {
        this.mfix$populateList();
    }
}

