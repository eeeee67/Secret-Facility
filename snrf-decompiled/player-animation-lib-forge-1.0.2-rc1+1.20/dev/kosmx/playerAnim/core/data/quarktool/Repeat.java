/*
 * Decompiled with CFR 0.152.
 */
package dev.kosmx.playerAnim.core.data.quarktool;

import dev.kosmx.playerAnim.core.data.quarktool.Playable;
import dev.kosmx.playerAnim.core.data.quarktool.QuarkParsingError;

public class Repeat
implements Playable {
    protected final Playable playable;
    protected final int delay;
    protected int count;

    public Repeat(Playable parent, int delay, int count) throws QuarkParsingError {
        this.playable = parent;
        if (count < 0 || count > 128) {
            throw new QuarkParsingError();
        }
        this.count = count;
        this.delay = delay;
    }

    @Override
    public int playForward(int time) throws QuarkParsingError {
        for (int i = 0; i <= this.count; ++i) {
            time = this.playable.playForward(time);
            time += this.delay;
        }
        return time;
    }

    @Override
    public int playBackward(int time) throws QuarkParsingError {
        throw new QuarkParsingError();
    }
}

