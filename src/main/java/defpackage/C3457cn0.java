package defpackage;

import java.util.ConcurrentModificationException;
import java.util.Iterator;

/* JADX INFO: renamed from: cn0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3457cn0 implements Iterator, TE0 {
    public final /* synthetic */ int O = 0;
    public final C2508Yc2 P;
    public final int Q;
    public int R;
    public int S;

    public C3457cn0(C2508Yc2 c2508Yc2, int i, int i2) {
        this.P = c2508Yc2;
        this.Q = i2;
        this.R = i;
        this.S = c2508Yc2.U;
        if (c2508Yc2.T) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.O) {
            case 0:
                return this.R < this.Q;
            default:
                throw null;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.O) {
            case 0:
                C2508Yc2 c2508Yc2 = this.P;
                int i = c2508Yc2.U;
                int i2 = this.S;
                if (i != i2) {
                    throw new ConcurrentModificationException();
                }
                int i3 = this.R;
                this.R = AbstractC9264yU0.s(i3, c2508Yc2.O) + i3;
                return new C2612Zc2(c2508Yc2, i3, i2);
            default:
                throw null;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.O) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public C3457cn0(C2508Yc2 c2508Yc2, int i, AbstractC3725dn0 abstractC3725dn0, G9 g9) {
        this.P = c2508Yc2;
        this.Q = i;
        this.R = c2508Yc2.U;
    }
}
