/*
 * Decompiled with CFR 0.152.
 */
package snownee.kiwi.customization.duck;

public interface KPlayer {
    public void kiwi$setPlaceCount(int var1);

    public int kiwi$getPlaceCount();

    default public void kiwi$incrementPlaceCount() {
        this.kiwi$setPlaceCount(this.kiwi$getPlaceCount() + 1);
    }
}

