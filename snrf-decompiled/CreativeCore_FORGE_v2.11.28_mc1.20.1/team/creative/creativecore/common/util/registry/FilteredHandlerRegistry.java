/*
 * Decompiled with CFR 0.152.
 */
package team.creative.creativecore.common.util.registry;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import team.creative.creativecore.common.util.filter.Filter;
import team.creative.creativecore.common.util.type.itr.ConsecutiveIterator;
import team.creative.creativecore.common.util.type.itr.FunctionIterator;
import team.creative.creativecore.common.util.type.list.Pair;

public class FilteredHandlerRegistry<U, T> {
    private final HashMap<U, T> map = new HashMap();
    private final List<Pair<Filter<U>, T>> handlers = new ArrayList<Pair<Filter<U>, T>>();
    private final T defaultHandler;
    private boolean allowOverwrite = false;

    public FilteredHandlerRegistry(T handler) {
        this.defaultHandler = handler;
    }

    public FilteredHandlerRegistry<U, T> allowOverwrite() {
        this.allowOverwrite = true;
        return this;
    }

    public T getDefault() {
        return this.defaultHandler;
    }

    public void register(U value, T handler) {
        if (!this.allowOverwrite && this.map.containsKey(value)) {
            throw new IllegalArgumentException("'" + value + "' already exists");
        }
        this.map.put(value, handler);
    }

    public void register(Filter<U> filter, T handler) {
        this.handlers.add(new Pair<Filter<U>, T>(filter, handler));
    }

    public T get(U value) {
        T result = this.map.get(value);
        if (result != null) {
            return result;
        }
        for (Pair<Filter<U>, T> pair : this.handlers) {
            if (!((Filter)pair.key).is(value)) continue;
            return pair.getValue();
        }
        return this.defaultHandler;
    }

    public Iterable<T> handlers() {
        return new ConsecutiveIterator(this.map.values().iterator(), new FunctionIterator<Object>(this.handlers, pair -> pair.value));
    }
}

