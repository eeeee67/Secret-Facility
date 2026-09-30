/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.contraptions.behaviour.MovementBehaviour
 *  com.simibubi.create.content.contraptions.behaviour.MovementContext
 */
package com.mrh0.createaddition.energy;

import com.simibubi.create.content.contraptions.behaviour.MovementBehaviour;
import com.simibubi.create.content.contraptions.behaviour.MovementContext;

public class NodeMovementBehaviour
implements MovementBehaviour {
    public void startMoving(MovementContext context) {
        context.blockEntityData.m_128379_("contraption", true);
    }
}

