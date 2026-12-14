package defpackage;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public final class VN0 implements Iterator {
    public XN0 O;
    public XN0 P = null;
    public int Q;
    public final /* synthetic */ YN0 R;
    public final /* synthetic */ int S;

    public VN0(YN0 yn0, int i) {
        this.S = i;
        this.R = yn0;
        this.O = yn0.S.R;
        this.Q = yn0.R;
    }

    public final Object a() {
        return b();
    }

    public final XN0 b() {
        XN0 xn0 = this.O;
        YN0 yn0 = this.R;
        if (xn0 == yn0.S) {
            throw new NoSuchElementException();
        }
        if (yn0.R != this.Q) {
            throw new ConcurrentModificationException();
        }
        this.O = xn0.R;
        this.P = xn0;
        return xn0;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.O != this.R.S;
    }

    @Override // java.util.Iterator
    public Object next() {
        switch (this.S) {
            case 1:
                return b().T;
            default:
                return a();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        XN0 xn0 = this.P;
        if (xn0 == null) {
            throw new IllegalStateException();
        }
        YN0 yn0 = this.R;
        yn0.c(xn0, true);
        this.P = null;
        this.Q = yn0.R;
    }
}
