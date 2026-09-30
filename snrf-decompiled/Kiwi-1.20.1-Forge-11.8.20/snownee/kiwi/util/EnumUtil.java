/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableSet
 *  net.minecraft.client.renderer.RenderType
 *  net.minecraft.core.Direction
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 */
package snownee.kiwi.util;

import com.google.common.collect.ImmutableSet;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Set;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.Direction;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import snownee.kiwi.loader.Platform;

public class EnumUtil {
    public static final Direction[] DIRECTIONS = Direction.values();
    public static final Direction[] HORIZONTAL_DIRECTIONS = (Direction[])Arrays.stream(DIRECTIONS).filter($ -> $.m_122434_().m_122479_()).sorted(Comparator.comparingInt(Direction::m_122416_)).toArray(Direction[]::new);
    @OnlyIn(value=Dist.CLIENT)
    public static Set<RenderType> BLOCK_RENDER_TYPES;

    static {
        if (Platform.isPhysicalClient()) {
            BLOCK_RENDER_TYPES = ImmutableSet.of((Object)RenderType.m_110451_(), (Object)RenderType.m_110463_(), (Object)RenderType.m_110457_(), (Object)RenderType.m_110466_());
        }
    }
}

