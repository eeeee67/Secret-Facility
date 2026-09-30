/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package org.embeddedt.modernfix.util;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import org.jetbrains.annotations.NotNull;

public class DummyList<T>
implements List<T> {
    @Override
    public int size() {
        return 0;
    }

    @Override
    public boolean isEmpty() {
        return true;
    }

    @Override
    public boolean contains(Object o) {
        return false;
    }

    @Override
    @NotNull
    public Iterator<T> iterator() {
        return Collections.emptyIterator();
    }

    @Override
    @NotNull
    public Object[] toArray() {
        return new Object[0];
    }

    @Override
    @NotNull
    public <T1> T1[] toArray(@NotNull T1[] t1s) {
        return Arrays.copyOf(t1s, 0);
    }

    @Override
    public boolean add(T t) {
        return false;
    }

    @Override
    public boolean remove(Object o) {
        return false;
    }

    @Override
    public boolean containsAll(@NotNull Collection<?> collection) {
        return false;
    }

    @Override
    public boolean addAll(@NotNull Collection<? extends T> collection) {
        return false;
    }

    @Override
    public boolean addAll(int i, @NotNull Collection<? extends T> collection) {
        return false;
    }

    @Override
    public boolean removeAll(@NotNull Collection<?> collection) {
        return false;
    }

    @Override
    public boolean retainAll(@NotNull Collection<?> collection) {
        return false;
    }

    @Override
    public void clear() {
    }

    @Override
    public T get(int i) {
        return null;
    }

    @Override
    public T set(int i, T t) {
        return null;
    }

    @Override
    public void add(int i, T t) {
    }

    @Override
    public T remove(int i) {
        return null;
    }

    @Override
    public int indexOf(Object o) {
        return -1;
    }

    @Override
    public int lastIndexOf(Object o) {
        return -1;
    }

    @Override
    @NotNull
    public ListIterator<T> listIterator() {
        return Collections.emptyListIterator();
    }

    @Override
    @NotNull
    public ListIterator<T> listIterator(int i) {
        return Collections.emptyListIterator();
    }

    @Override
    @NotNull
    public List<T> subList(int i, int i1) {
        return new DummyList<T>();
    }
}

