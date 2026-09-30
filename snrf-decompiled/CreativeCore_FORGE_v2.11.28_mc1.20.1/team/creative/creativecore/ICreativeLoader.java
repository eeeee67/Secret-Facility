/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.KeyMapping
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.LevelAccessor
 *  net.minecraft.world.level.material.Fluid
 *  net.minecraftforge.eventbus.api.Event
 */
package team.creative.creativecore;

import java.util.function.BiPredicate;
import java.util.function.Consumer;
import java.util.function.Supplier;
import net.minecraft.client.KeyMapping;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.material.Fluid;
import net.minecraftforge.eventbus.api.Event;
import team.creative.creativecore.CreativeCoreGuiRegistry;
import team.creative.creativecore.Side;
import team.creative.creativecore.client.ClientLoader;
import team.creative.creativecore.common.CommonLoader;
import team.creative.creativecore.common.gui.dialog.GuiDialogHandler;

public interface ICreativeLoader {
    default public void loadCommon() {
        CreativeCoreGuiRegistry.init();
        GuiDialogHandler.init();
    }

    public Side getOverallSide();

    public Side getEffectiveSide();

    public void registerDisplayTest(Supplier<String> var1, BiPredicate<String, Boolean> var2);

    public String ignoreServerNetworkConstant();

    public void register(CommonLoader var1);

    public void registerClient(ClientLoader var1);

    public void registerClientTick(Runnable var1);

    public void registerClientRenderStart(Runnable var1);

    public void registerClientRenderGui(Consumer var1);

    public void registerClientStarted(Runnable var1);

    public void registerKeybind(Supplier<KeyMapping> var1);

    public void registerLevelTick(Consumer<ServerLevel> var1);

    public void registerLevelTickStart(Consumer<ServerLevel> var1);

    public void registerLoadLevel(Consumer<LevelAccessor> var1);

    public void registerUnloadLevel(Consumer<LevelAccessor> var1);

    public <T> void registerListener(Consumer<T> var1);

    public float getFluidViscosityMultiplier(Fluid var1, Level var2);

    public void postForge(Event var1);

    public boolean isModLoaded(String var1);
}

