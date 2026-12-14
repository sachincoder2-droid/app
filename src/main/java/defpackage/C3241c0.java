package defpackage;

import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: c0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3241c0 extends C2974b0 implements ListIterator {
    public final /* synthetic */ AbstractC3776e0 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3241c0(AbstractC3776e0 abstractC3776e0, int i) {
        super(abstractC3776e0, 0);
        this.R = abstractC3776e0;
        int iD = abstractC3776e0.d();
        if (i < 0 || i > iD) {
            throw new IndexOutOfBoundsException(AbstractC1258Mc0.h(i, iD, "index: ", ", size: "));
        }
        this.P = i;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.P > 0;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.P;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i = this.P - 1;
        this.P = i;
        return this.R.get(i);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.P - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
