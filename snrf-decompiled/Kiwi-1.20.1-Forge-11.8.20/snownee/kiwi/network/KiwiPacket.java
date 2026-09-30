/*
 * Decompiled with CFR 0.152.
 */
package snownee.kiwi.network;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(value=RetentionPolicy.RUNTIME)
@Target(value={ElementType.TYPE})
public @interface KiwiPacket {
    public String value();

    public Direction dir() default Direction.PLAY_TO_SERVER;

    public static enum Direction {
        PLAY_TO_SERVER,
        PLAY_TO_CLIENT,
        LOGIN_TO_SERVER,
        LOGIN_TO_CLIENT;

    }
}

