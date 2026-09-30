/*
 * Decompiled with CFR 0.152.
 */
package dev.kosmx.playerAnim.core.data.quarktool;

import dev.kosmx.playerAnim.core.data.quarktool.QuarkParsingError;

public interface Playable {
    public int playForward(int var1) throws QuarkParsingError;

    public int playBackward(int var1) throws QuarkParsingError;
}

