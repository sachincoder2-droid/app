package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class GE2 implements Iterator, TE0 {
    public final Iterator O;
    public final /* synthetic */ HE2 P;

    public GE2(HE2 he2) {
        this.P = he2;
        this.O = he2.a.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.O.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return this.P.b.k(this.O.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
