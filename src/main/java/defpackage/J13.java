package defpackage;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class J13 implements Iterator {
    public int O;
    public int P;
    public int Q;
    public final /* synthetic */ C4326g23 R;
    public final /* synthetic */ int S;
    public final /* synthetic */ C4326g23 T;

    public J13(C4326g23 c4326g23, int i) {
        this.S = i;
        this.T = c4326g23;
        this.R = c4326g23;
        this.O = c4326g23.S;
        this.P = c4326g23.isEmpty() ? -1 : 0;
        this.Q = -1;
    }

    public final Object a(int i) {
        C4326g23 c4326g23 = this.T;
        switch (this.S) {
            case 0:
                Object obj = C4326g23.X;
                return c4326g23.b()[i];
            case 1:
                return new C2988b23(c4326g23, i);
            default:
                Object obj2 = C4326g23.X;
                return c4326g23.c()[i];
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.P >= 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        C4326g23 c4326g23 = this.R;
        if (c4326g23.S != this.O) {
            throw new ConcurrentModificationException();
        }
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i = this.P;
        this.Q = i;
        Object objA = a(i);
        int i2 = this.P + 1;
        if (i2 >= c4326g23.T) {
            i2 = -1;
        }
        this.P = i2;
        return objA;
    }

    @Override // java.util.Iterator
    public final void remove() {
        C4326g23 c4326g23 = this.R;
        if (c4326g23.S != this.O) {
            throw new ConcurrentModificationException();
        }
        Zg3.g("no calls to next() since the last call to remove()", this.Q >= 0);
        this.O += 32;
        c4326g23.remove(c4326g23.b()[this.Q]);
        this.P--;
        this.Q = -1;
    }
}
