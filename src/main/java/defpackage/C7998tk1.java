package defpackage;

import java.util.List;
import java.util.ListIterator;

/* JADX INFO: renamed from: tk1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7998tk1 implements ListIterator, TE0 {
    public final List O;
    public int P;

    public C7998tk1(int i, List list) {
        this.O = list;
        this.P = i;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        this.O.add(this.P, obj);
        this.P++;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.P < this.O.size();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.P > 0;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        int i = this.P;
        this.P = i + 1;
        return this.O.get(i);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.P;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        int i = this.P - 1;
        this.P = i;
        return this.O.get(i);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.P - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        int i = this.P - 1;
        this.P = i;
        this.O.remove(i);
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        this.O.set(this.P, obj);
    }
}
