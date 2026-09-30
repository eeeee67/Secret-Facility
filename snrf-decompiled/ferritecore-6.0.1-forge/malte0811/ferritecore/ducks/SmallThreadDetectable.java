/*
 * Decompiled with CFR 0.152.
 */
package malte0811.ferritecore.ducks;

public interface SmallThreadDetectable {
    public static final byte UNLOCKED = 0;
    public static final byte LOCKED = 1;
    public static final byte CRASHING = 2;

    public byte ferritecore$getState();

    public void ferritecore$setState(byte var1);
}

