package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: Nu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1433Nu implements Iterator {
    public int O = 0;
    public final int P;
    public final /* synthetic */ C1745Qu Q;

    public C1433Nu(C1745Qu c1745Qu) {
        this.Q = c1745Qu;
        this.P = c1745Qu.size();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.O < this.P;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.O;
        if (i >= this.P) {
            throw new NoSuchElementException();
        }
        this.O = i + 1;
        return Byte.valueOf(this.Q.i(i));
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
