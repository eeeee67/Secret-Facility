/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.InteractionResult
 *  net.minecraft.world.MenuProvider
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.monster.piglin.PiglinAi
 *  net.minecraft.world.entity.player.Inventory
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.entity.vehicle.AbstractMinecart$Type
 *  net.minecraft.world.inventory.AbstractContainerMenu
 *  net.minecraft.world.inventory.ContainerLevelAccess
 *  net.minecraft.world.inventory.CraftingMenu
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraft.world.level.entity.EntityTypeTest
 *  net.minecraft.world.level.gameevent.GameEvent
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.railwayteam.railways.content.minecarts;

import com.railwayteam.railways.content.minecarts.MinecartBlock;
import com.railwayteam.railways.registry.CREntities;
import com.railwayteam.railways.registry.CRItems;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.monster.piglin.PiglinAi;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.vehicle.AbstractMinecart;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.CraftingMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.entity.EntityTypeTest;
import net.minecraft.world.level.gameevent.GameEvent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class MinecartWorkbench
extends MinecartBlock
implements MenuProvider {
    public static final AbstractMinecart.Type TYPE = AbstractMinecart.Type.valueOf((String)"RAILWAY_WORKBENCH");
    private final double VALID_RANGE = 32.0;
    private static final EntityTypeTest<Entity, MinecartWorkbench> test = EntityTypeTest.m_156916_(MinecartWorkbench.class);

    public MinecartWorkbench(EntityType<?> type, Level level) {
        super(type, level, Blocks.f_50091_);
    }

    public MinecartWorkbench(Level level, double x, double y, double z) {
        super((EntityType)CREntities.CART_BLOCK.get(), level, x, y, z, Blocks.f_50091_);
    }

    public AbstractMinecart.Type m_6064_() {
        return TYPE;
    }

    @NotNull
    public InteractionResult m_6096_(@NotNull Player player, @NotNull InteractionHand hand) {
        InteractionResult ret = super.m_6096_(player, hand);
        if (ret.m_19077_()) {
            return ret;
        }
        player.m_5893_((MenuProvider)this);
        if (!player.f_19853_.f_46443_) {
            this.m_146852_(GameEvent.f_157803_, (Entity)player);
            PiglinAi.m_34873_((Player)player, (boolean)true);
            return InteractionResult.CONSUME;
        }
        return InteractionResult.SUCCESS;
    }

    @Nullable
    public AbstractContainerMenu m_7208_(int p_39954_, @NotNull Inventory inv, @NotNull Player player) {
        return new CraftingMenu(p_39954_, inv, ContainerLevelAccess.m_39289_((Level)this.f_19853_, (BlockPos)this.m_20183_())){

            public boolean m_6875_(@NotNull Player player) {
                return player.f_19853_.m_142425_(test, player.m_20191_().m_82400_(32.0), Entity::m_6084_).stream().anyMatch(e -> player.m_20280_((Entity)e) < 32.0);
            }
        };
    }

    public ItemStack m_142340_() {
        return CRItems.ITEM_BENCHCART.asStack();
    }
}

