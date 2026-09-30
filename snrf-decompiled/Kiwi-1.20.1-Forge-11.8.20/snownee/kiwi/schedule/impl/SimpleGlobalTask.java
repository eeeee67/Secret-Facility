/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraftforge.common.util.INBTSerializable
 *  net.minecraftforge.event.TickEvent$Phase
 *  net.minecraftforge.fml.LogicalSide
 */
package snownee.kiwi.schedule.impl;

import java.util.function.IntPredicate;
import net.minecraft.nbt.CompoundTag;
import net.minecraftforge.common.util.INBTSerializable;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.fml.LogicalSide;
import snownee.kiwi.schedule.Task;
import snownee.kiwi.schedule.impl.GlobalTicker;

public class SimpleGlobalTask
extends Task<GlobalTicker>
implements INBTSerializable<CompoundTag> {
    protected int tick = 0;
    protected LogicalSide side;
    protected TickEvent.Phase phase;
    protected IntPredicate function;

    public SimpleGlobalTask() {
    }

    public SimpleGlobalTask(LogicalSide side, TickEvent.Phase phase, IntPredicate function) {
        this.side = side;
        this.phase = phase;
        this.function = function;
    }

    @Override
    public boolean tick(GlobalTicker ticker) {
        return this.function.test(++this.tick);
    }

    @Override
    public GlobalTicker ticker() {
        return GlobalTicker.get(this.side, this.phase);
    }

    @Override
    public boolean shouldSave() {
        return this.getClass() != SimpleGlobalTask.class;
    }

    public CompoundTag serializeNBT() {
        CompoundTag data = new CompoundTag();
        data.m_128405_("tick", this.tick);
        data.m_128379_("client", this.side.isClient());
        data.m_128379_("start", this.phase == TickEvent.Phase.START);
        return data;
    }

    public void deserializeNBT(CompoundTag nbt) {
        this.tick = nbt.m_128451_("tick");
        this.side = nbt.m_128471_("client") ? LogicalSide.CLIENT : LogicalSide.SERVER;
        this.phase = nbt.m_128471_("start") ? TickEvent.Phase.START : TickEvent.Phase.END;
    }
}

