package defpackage;

import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: zZ2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9554zZ2 extends AbstractC8214uZ2 implements ListIterator {
    public final int P;
    public int Q;
    public final IZ2 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9554zZ2(IZ2 iz2, int i) {
        super(1);
        int size = iz2.size();
        AbstractC6379nh3.c(i, size);
        this.P = size;
        this.Q = i;
        this.R = iz2;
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
