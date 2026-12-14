package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: Yl1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2543Yl1 implements Iterator, TE0 {
    public int O = -1;
    public boolean P;
    public final /* synthetic */ C2647Zl1 Q;

    public C2543Yl1(C2647Zl1 c2647Zl1) {
        this.Q = c2647Zl1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.O + 1 < this.Q.X.g();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.P = true;
        C8263uj2 c8263uj2 = this.Q.X;
        int i = this.O + 1;
        this.O = i;
        return (AbstractC2439Xl1) c8263uj2.h(i);
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.P) {
            throw new IllegalStateException("You must call next() before you can remove an element".toString());
        }
        C8263uj2 c8263uj2 = this.Q.X;
        ((AbstractC2439Xl1) c8263uj2.h(this.O)).P = null;
        int i = this.O;
        Object[] objArr = c8263uj2.Q;
        Object obj = objArr[i];
        Object obj2 = O63.a;
        if (obj != obj2) {
            objArr[i] = obj2;
            c8263uj2.O = true;
        }
        this.O = i - 1;
        this.P = false;
    }
}
