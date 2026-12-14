package defpackage;

import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class LH2 implements ListIterator {
    public final ListIterator O;

    public LH2(NH2 nh2, int i) {
        this.O = nh2.O.listIterator(i);
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.O.hasNext();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.O.hasPrevious();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        return (String) this.O.next();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.O.nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return (String) this.O.previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.O.previousIndex();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
