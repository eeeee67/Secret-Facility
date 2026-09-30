/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.AllBogeyStyles
 *  com.simibubi.create.content.trains.bogey.BogeySizes
 *  com.simibubi.create.content.trains.bogey.BogeyStyle
 *  com.simibubi.create.foundation.utility.Pair
 *  org.jetbrains.annotations.Nullable
 */
package com.railwayteam.railways.content.bogey_menu.handler;

import com.simibubi.create.AllBogeyStyles;
import com.simibubi.create.content.trains.bogey.BogeySizes;
import com.simibubi.create.content.trains.bogey.BogeyStyle;
import com.simibubi.create.foundation.utility.Pair;
import java.util.HashMap;
import java.util.UUID;
import org.jetbrains.annotations.Nullable;

public class BogeyMenuHandlerServer {
    @Nullable
    private static UUID currentPlayer = null;
    private static final HashMap<UUID, Pair<BogeyStyle, // Could not load outer class - annotation placement on inner may be incorrect
    @Nullable BogeySizes.BogeySize>> selectedStyles = new HashMap();

    @Nullable
    public static UUID getCurrentPlayer() {
        return currentPlayer;
    }

    public static void setCurrentPlayer(@Nullable UUID uuid) {
        currentPlayer = uuid;
    }

    public static void addStyle(UUID uuid, Pair<BogeyStyle, // Could not load outer class - annotation placement on inner may be incorrect
    @Nullable BogeySizes.BogeySize> pair) {
        selectedStyles.put(uuid, pair);
    }

    public static Pair<BogeyStyle, // Could not load outer class - annotation placement on inner may be incorrect
    @Nullable BogeySizes.BogeySize> getStyle(UUID uuid) {
        if (selectedStyles.containsKey(uuid)) {
            return selectedStyles.get(uuid);
        }
        return Pair.of((Object)AllBogeyStyles.STANDARD, (Object)BogeySizes.SMALL);
    }
}

