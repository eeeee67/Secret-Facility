/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.nbt.Tag
 */
package team.creative.creativecore.common.gui.sync;

import java.util.function.Function;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import team.creative.creativecore.common.gui.GuiLayer;
import team.creative.creativecore.common.gui.integration.IGuiIntegratedParent;
import team.creative.creativecore.common.gui.packet.SyncPacket;
import team.creative.creativecore.common.gui.sync.GuiSync;
import team.creative.creativecore.common.gui.sync.GuiSyncHolder;

public class GuiSyncGlobalLayer<T extends GuiLayer>
extends GuiSync<CompoundTag> {
    private final Function<CompoundTag, T> creator;

    GuiSyncGlobalLayer(GuiSyncHolder holder, String name, Function<CompoundTag, T> creator) {
        super(holder, name);
        this.creator = creator;
    }

    @Override
    public void receive(IGuiIntegratedParent parent, CompoundTag tag) {
        parent.openLayer((GuiLayer)this.creator.apply(tag));
    }

    public T open(IGuiIntegratedParent parent, CompoundTag tag) {
        GuiLayer layer = (GuiLayer)this.creator.apply(tag);
        parent.openLayer(layer);
        parent.send(new SyncPacket(this, (Tag)tag));
        return (T)layer;
    }
}

