/*
 * Decompiled with CFR 0.152.
 */
package team.creative.creativecore.common.gui;

public interface IScaleableGuiScreen {
    public int getWidth();

    public int getHeight();

    default public int getMaxScale(int displayWidth, int displayHeight) {
        int scaleFactor;
        int width = this.getWidth();
        int height = this.getHeight();
        for (scaleFactor = 1; scaleFactor < 100 && width * (scaleFactor + 1) <= displayWidth && height * (scaleFactor + 1) <= displayHeight; ++scaleFactor) {
        }
        return scaleFactor;
    }

    public void clientTick();
}

