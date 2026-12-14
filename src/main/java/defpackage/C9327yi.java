package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: yi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9327yi implements Iterator, TE0 {
    public int O;
    public int P;
    public boolean Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;

    public C9327yi(int i) {
        this.O = i;
    }

    public final Object a(int i) {
        switch (this.R) {
            case 0:
                return ((C0242Ci) this.S).e(i);
            case 1:
                return ((C0242Ci) this.S).i(i);
            default:
                return ((C0346Di) this.S).P[i];
        }
    }

    public final void b(int i) {
        switch (this.R) {
            case 0:
                ((C0242Ci) this.S).f(i);
                break;
            case 1:
                ((C0242Ci) this.S).f(i);
                break;
            default:
                ((C0346Di) this.S).d(i);
                break;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.P < this.O;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object objA = a(this.P);
        this.P++;
        this.Q = true;
        return objA;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.Q) {
            throw new IllegalStateException("Call next() before removing an element.");
        }
        int i = this.P - 1;
        this.P = i;
        b(i);
        this.O--;
        this.Q = false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C9327yi(C0346Di c0346Di) {
        this(c0346Di.Q);
        this.R = 2;
        this.S = c0346Di;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C9327yi(C0242Ci c0242Ci, int i) {
        this(c0242Ci.Q);
        this.R = i;
        switch (i) {
            case 1:
                this.S = c0242Ci;
                this(c0242Ci.Q);
                break;
            default:
                this.S = c0242Ci;
                break;
        }
    }
}
