/*
 * Decompiled with CFR 0.152.
 */
package team.creative.creativecore.common.util.type.itr;

import team.creative.creativecore.common.util.type.itr.IterableIterator;

public class InverseArrayIterator<T>
implements IterableIterator<T> {
    public final T[] content;
    private int index;

    public InverseArrayIterator(T[] content) {
        this.content = content;
        this.index = content.length - 1;
    }

    @Override
    public boolean hasNext() {
        return this.index >= 0;
    }

    @Override
    public T next() {
        T result = this.content[this.index];
        --this.index;
        return result;
    }
}

