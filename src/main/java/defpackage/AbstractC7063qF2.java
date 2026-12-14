package defpackage;

import java.util.Iterator;

/* JADX INFO: renamed from: qF2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7063qF2 implements Iterator, TE0 {
    public Object[] O = C6795pF2.e.d;
    public int P;
    public int Q;

    public final void a(Object[] objArr, int i, int i2) {
        this.O = objArr;
        this.P = i;
        this.Q = i2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.Q < this.P;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
