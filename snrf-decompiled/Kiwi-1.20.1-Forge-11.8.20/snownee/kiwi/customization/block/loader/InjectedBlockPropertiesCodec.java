/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.util.Pair
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.DataResult
 *  com.mojang.serialization.DynamicOps
 *  net.minecraft.world.level.block.state.BlockBehaviour$Properties
 */
package snownee.kiwi.customization.block.loader;

import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.DynamicOps;
import net.minecraft.world.level.block.state.BlockBehaviour;

public record InjectedBlockPropertiesCodec(Codec<BlockBehaviour.Properties> delegate) implements Codec<BlockBehaviour.Properties>
{
    public static final ThreadLocal<BlockBehaviour.Properties> INJECTED = new ThreadLocal();

    public <T> DataResult<Pair<BlockBehaviour.Properties, T>> decode(DynamicOps<T> ops, T input) {
        DataResult result = this.delegate.decode(ops, input);
        BlockBehaviour.Properties properties = INJECTED.get();
        if (properties != null) {
            INJECTED.remove();
            return result.map(pair -> Pair.of((Object)properties, (Object)pair.getSecond()));
        }
        return result;
    }

    public <T> DataResult<T> encode(BlockBehaviour.Properties input, DynamicOps<T> ops, T prefix) {
        return this.delegate.encode((Object)input, ops, prefix);
    }
}

