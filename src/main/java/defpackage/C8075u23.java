package defpackage;

import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: u23, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8075u23 extends AbstractC8214uZ2 implements ListIterator {
    public final int P;
    public int Q;
    public final AbstractC9415z23 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8075u23(AbstractC9415z23 abstractC9415z23, int i) {
        super(3);
        int size = abstractC9415z23.size();
        if (i < 0 || i > size) {
            throw new IndexOutOfBoundsException(Zg3.h(i, "index", size));
        }
        this.P = size;
        this.Q = i;
        this.R = abstractC9415z23;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final Object b(int i) {
        return this.R.get(i);
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.Q < this.P;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.Q > 0;
    }

    @Override // defpackage.AbstractC8214uZ2, java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i = this.Q;
        this.Q = i + 1;
        return b(i);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.Q;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i = this.Q - 1;
        this.Q = i;
        return b(i);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.Q - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
