/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.ChatFormatting
 *  net.minecraft.network.chat.Component
 */
package com.mrh0.createaddition.energy;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;

public enum WireConnectResult {
    LINKED((Component)Component.m_237115_((String)"statusbar.createaddition.wire.linked")),
    LINKED_IN((Component)Component.m_237115_((String)"statusbar.createaddition.wire.linked_in")),
    LINKED_OUT((Component)Component.m_237115_((String)"statusbar.createaddition.wire.linked_out")),
    CONNECT((Component)Component.m_237115_((String)"statusbar.createaddition.wire.connect")),
    CONNECT_IN((Component)Component.m_237115_((String)"statusbar.createaddition.wire.connect_in")),
    CONNECT_OUT((Component)Component.m_237115_((String)"statusbar.createaddition.wire.connect_out")),
    LONG((Component)Component.m_237115_((String)"statusbar.createaddition.wire.long").m_130940_(ChatFormatting.RED)),
    OBSTRUCTED((Component)Component.m_237115_((String)"statusbar.createaddition.wire.obstructed").m_130940_(ChatFormatting.RED)),
    COUNT((Component)Component.m_237115_((String)"statusbar.createaddition.wire.count").m_130940_(ChatFormatting.RED)),
    REMOVED((Component)Component.m_237115_((String)"statusbar.createaddition.wire.removed")),
    EXISTS((Component)Component.m_237115_((String)"statusbar.createaddition.wire.exists").m_130940_(ChatFormatting.RED)),
    NO_CONNECTION((Component)Component.m_237115_((String)"statusbar.createaddition.wire.no_connection").m_130940_(ChatFormatting.RED)),
    INVALID((Component)Component.m_237115_((String)"statusbar.createaddition.wire.invalid").m_130940_(ChatFormatting.RED)),
    REQUIRES_HIGH_CURRENT((Component)Component.m_237115_((String)"statusbar.createaddition.wire.requires_high_current").m_130940_(ChatFormatting.RED));

    private final Component message;

    private WireConnectResult(Component message) {
        this.message = message;
    }

    public Component getMessage() {
        return this.message;
    }

    public boolean isLinked() {
        return this == LINKED || this == LINKED_IN || this == LINKED_OUT;
    }

    public boolean isConnect() {
        return this == CONNECT || this == CONNECT_IN || this == CONNECT_OUT;
    }

    public static WireConnectResult getLink(boolean in, boolean out) {
        if (in && !out) {
            return LINKED_IN;
        }
        if (!in && out) {
            return LINKED_OUT;
        }
        return LINKED;
    }

    public static WireConnectResult getConnect(boolean in, boolean out) {
        if (in && !out) {
            return CONNECT_IN;
        }
        if (!in && out) {
            return CONNECT_OUT;
        }
        return CONNECT;
    }
}

