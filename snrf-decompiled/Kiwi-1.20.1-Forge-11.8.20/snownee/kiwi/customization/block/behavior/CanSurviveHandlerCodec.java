/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.util.Pair
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.DataResult
 *  com.mojang.serialization.DynamicOps
 *  net.minecraft.world.level.block.state.properties.BlockStateProperties
 */
package snownee.kiwi.customization.block.behavior;

import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.DynamicOps;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import snownee.kiwi.customization.block.behavior.CanSurviveHandler;

public class CanSurviveHandlerCodec
implements Codec<CanSurviveHandler> {
    public <T> DataResult<Pair<CanSurviveHandler, T>> decode(DynamicOps<T> ops, T input) {
        DataResult stringValue = ops.getStringValue(input);
        if (stringValue.result().isPresent()) {
            CanSurviveHandler handler;
            String s;
            switch (s = (String)stringValue.result().get()) {
                case "check_floor": {
                    CanSurviveHandler canSurviveHandler = CanSurviveHandler.checkFloor();
                    break;
                }
                case "check_ceiling": {
                    CanSurviveHandler canSurviveHandler = CanSurviveHandler.checkCeiling();
                    break;
                }
                case "check_facing": {
                    CanSurviveHandler canSurviveHandler = CanSurviveHandler.checkFace(BlockStateProperties.f_61372_);
                    break;
                }
                case "check_horizontal_facing": {
                    CanSurviveHandler canSurviveHandler = CanSurviveHandler.checkFace(BlockStateProperties.f_61374_);
                    break;
                }
                case "check_vertical_facing": {
                    CanSurviveHandler canSurviveHandler = CanSurviveHandler.checkFace(BlockStateProperties.f_155997_);
                    break;
                }
                case "check_facing_hopper": {
                    CanSurviveHandler canSurviveHandler = CanSurviveHandler.checkFace(BlockStateProperties.f_61373_);
                    break;
                }
                default: {
                    CanSurviveHandler canSurviveHandler = handler = null;
                }
            }
            if (handler != null) {
                return DataResult.success((Object)Pair.of((Object)handler, (Object)ops.empty()));
            }
            return DataResult.error(() -> "Unknown CanSurviveHandler: " + s);
        }
        return DataResult.error(() -> "Failed to decode CanSurviveHandler: " + input);
    }

    public <T> DataResult<T> encode(CanSurviveHandler input, DynamicOps<T> ops, T prefix) {
        return DataResult.error(() -> "CanSurviveHandler is not serializable");
    }
}

