package defpackage;

import java.util.ListIterator;

/* JADX INFO: renamed from: f0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4044f0 implements ListIterator, TE0 {
    public int O;
    public int P;

    public AbstractC4044f0(int i, int i2) {
        this.O = i;
        this.P = i2;
    }

    @Override // java.util.ListIterator
    public void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.O < this.P;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.O > 0;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.O;
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.O - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
