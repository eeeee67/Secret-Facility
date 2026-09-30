/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.phys.Vec3
 */
package software.bernie.geckolib.cache.object;

import net.minecraft.world.phys.Vec3;
import software.bernie.geckolib.cache.object.GeoQuad;

public record GeoCube(GeoQuad[] quads, Vec3 pivot, Vec3 rotation, Vec3 size, double inflate, boolean mirror) {
}

