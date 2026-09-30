/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.core.Holder
 *  net.minecraft.core.RegistryAccess
 *  net.minecraft.core.particles.ParticleOptions
 *  net.minecraft.server.MinecraftServer
 *  net.minecraft.sounds.SoundEvent
 *  net.minecraft.sounds.SoundSource
 *  net.minecraft.util.RandomSource
 *  net.minecraft.world.DifficultyInstance
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.flag.FeatureFlagSet
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.LevelAccessor
 *  net.minecraft.world.level.biome.Biome
 *  net.minecraft.world.level.biome.BiomeManager
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.entity.BlockEntity
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.border.WorldBorder
 *  net.minecraft.world.level.chunk.ChunkAccess
 *  net.minecraft.world.level.chunk.ChunkSource
 *  net.minecraft.world.level.chunk.ChunkStatus
 *  net.minecraft.world.level.dimension.DimensionType
 *  net.minecraft.world.level.entity.EntityTypeTest
 *  net.minecraft.world.level.gameevent.GameEvent
 *  net.minecraft.world.level.gameevent.GameEvent$Context
 *  net.minecraft.world.level.levelgen.Heightmap$Types
 *  net.minecraft.world.level.lighting.LevelLightEngine
 *  net.minecraft.world.level.material.Fluid
 *  net.minecraft.world.level.material.FluidState
 *  net.minecraft.world.level.material.Fluids
 *  net.minecraft.world.level.storage.LevelData
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.Vec3
 *  net.minecraft.world.ticks.LevelTickAccess
 */
package team.creative.creativecore.common.level;

import java.util.List;
import java.util.function.Predicate;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.server.MinecraftServer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeManager;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.border.WorldBorder;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.ChunkSource;
import net.minecraft.world.level.chunk.ChunkStatus;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.entity.EntityTypeTest;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.lighting.LevelLightEngine;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.level.storage.LevelData;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.ticks.LevelTickAccess;

public class LevelAccesorFake
implements LevelAccessor {
    protected Level level;
    protected BlockPos pos;
    protected BlockState state;

    public void set(Level level, BlockPos pos, BlockState state) {
        this.level = level;
        this.pos = pos;
        this.state = state;
    }

    public RegistryAccess m_9598_() {
        return this.level.m_9598_();
    }

    public List<Entity> m_6249_(Entity p_45936_, AABB p_45937_, Predicate<? super Entity> p_45938_) {
        return this.level.m_6249_(p_45936_, p_45937_, p_45938_);
    }

    public <T extends Entity> List<T> m_142425_(EntityTypeTest<Entity, T> p_151464_, AABB p_151465_, Predicate<? super T> p_151466_) {
        return this.level.m_142425_(p_151464_, p_151465_, p_151466_);
    }

    public List<? extends Player> m_6907_() {
        return this.level.m_6907_();
    }

    public ChunkAccess m_6522_(int p_46823_, int p_46824_, ChunkStatus p_46825_, boolean p_46826_) {
        return this.level.m_6522_(p_46823_, p_46824_, p_46825_, p_46826_);
    }

    public int m_6924_(Heightmap.Types p_46827_, int p_46828_, int p_46829_) {
        return this.level.m_6924_(p_46827_, p_46828_, p_46829_);
    }

    public int m_7445_() {
        return this.level.m_7445_();
    }

    public BiomeManager m_7062_() {
        return this.level.m_7062_();
    }

    public Holder<Biome> m_203675_(int p_46809_, int p_46810_, int p_46811_) {
        return this.level.m_203675_(p_46809_, p_46810_, p_46811_);
    }

    public boolean m_5776_() {
        return this.level.f_46443_;
    }

    public int m_5736_() {
        return this.level.m_5736_();
    }

    public DimensionType m_6042_() {
        return this.level.m_6042_();
    }

    public float m_7717_(Direction p_45522_, boolean p_45523_) {
        return this.level.m_7717_(p_45522_, p_45523_);
    }

    public LevelLightEngine m_5518_() {
        return this.level.m_5518_();
    }

    public BlockEntity m_7702_(BlockPos pos) {
        if (pos.equals((Object)this.pos)) {
            return null;
        }
        return this.level.m_7702_(pos);
    }

    public BlockState m_8055_(BlockPos pos) {
        if (pos.equals((Object)this.pos)) {
            return this.state;
        }
        return this.level.m_8055_(pos);
    }

    public FluidState m_6425_(BlockPos pos) {
        if (pos.equals((Object)this.pos)) {
            return Fluids.f_76191_.m_76145_();
        }
        return this.level.m_6425_(pos);
    }

    public WorldBorder m_6857_() {
        return this.level.m_6857_();
    }

    public boolean m_7433_(BlockPos p_46938_, Predicate<BlockState> p_46939_) {
        return this.level.m_7433_(p_46938_, p_46939_);
    }

    public boolean m_142433_(BlockPos p_151584_, Predicate<FluidState> p_151585_) {
        return this.level.m_142433_(p_151584_, p_151585_);
    }

    public boolean m_6933_(BlockPos p_46947_, BlockState p_46948_, int p_46949_, int p_46950_) {
        return this.level.m_7731_(p_46947_, p_46948_, p_46950_);
    }

    public boolean m_7471_(BlockPos p_46951_, boolean p_46952_) {
        return this.level.m_7471_(p_46951_, p_46952_);
    }

    public boolean m_7740_(BlockPos p_46957_, boolean p_46958_, Entity p_46959_, int p_46960_) {
        return this.level.m_7740_(p_46957_, p_46958_, p_46959_, p_46960_);
    }

    public long m_183596_() {
        return this.level.m_183596_();
    }

    public LevelTickAccess<Block> m_183326_() {
        return this.level.m_183326_();
    }

    public LevelTickAccess<Fluid> m_183324_() {
        return this.level.m_183324_();
    }

    public LevelData m_6106_() {
        return this.level.m_6106_();
    }

    public DifficultyInstance m_6436_(BlockPos p_46800_) {
        return this.level.m_6436_(p_46800_);
    }

    public MinecraftServer m_7654_() {
        return this.level.m_7654_();
    }

    public ChunkSource m_7726_() {
        return this.level.m_7726_();
    }

    public RandomSource m_213780_() {
        return this.level.m_213780_();
    }

    public void m_5594_(Player p_46775_, BlockPos p_46776_, SoundEvent p_46777_, SoundSource p_46778_, float p_46779_, float p_46780_) {
        this.level.m_5594_(p_46775_, p_46776_, p_46777_, p_46778_, p_46779_, p_46780_);
    }

    public void m_7106_(ParticleOptions p_46783_, double p_46784_, double p_46785_, double p_46786_, double p_46787_, double p_46788_, double p_46789_) {
        this.level.m_7106_(p_46783_, p_46784_, p_46785_, p_46786_, p_46787_, p_46788_, p_46789_);
    }

    public void m_5898_(Player p_46771_, int p_46772_, BlockPos p_46773_, int p_46774_) {
        this.level.m_5898_(p_46771_, p_46772_, p_46773_, p_46774_);
    }

    public void m_142346_(Entity p_151549_, GameEvent p_151550_, BlockPos p_151551_) {
        this.level.m_142346_(p_151549_, p_151550_, p_151551_);
    }

    public void m_214171_(GameEvent p_220404_, Vec3 p_220405_, GameEvent.Context p_220406_) {
        this.level.m_220407_(p_220404_, this.pos, p_220406_);
    }

    public FeatureFlagSet m_246046_() {
        return this.level.m_246046_();
    }
}

