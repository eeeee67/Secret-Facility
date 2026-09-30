/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraftforge.fml.event.lifecycle.ParallelDispatchEvent
 */
package snownee.kiwi.loader.event;

import net.minecraftforge.fml.event.lifecycle.ParallelDispatchEvent;
import snownee.kiwi.loader.event.ParallelEvent;

public class ClientInitEvent
extends ParallelEvent {
    public ClientInitEvent(ParallelDispatchEvent delegate) {
        super(delegate);
    }
}

