package defpackage;

import java.util.ConcurrentModificationException;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public class EB1 extends CB1 {
    public final DB1 R;
    public Object S;
    public boolean T;
    public int U;

    public EB1(DB1 db1, AbstractC7063qF2[] abstractC7063qF2Arr) {
        super(db1.Q, abstractC7063qF2Arr);
        this.R = db1;
        this.U = db1.S;
    }

    public final void c(int i, C6795pF2 c6795pF2, Object obj, int i2) {
        int i3 = i2 * 5;
        AbstractC7063qF2[] abstractC7063qF2Arr = this.O;
        if (i3 <= 30) {
            int i4 = 1 << AbstractC3944ec3.i(i, i3);
            if (c6795pF2.h(i4)) {
                abstractC7063qF2Arr[i2].a(c6795pF2.d, Integer.bitCount(c6795pF2.a) * 2, c6795pF2.f(i4));
                this.P = i2;
                return;
            } else {
                int iT = c6795pF2.t(i4);
                C6795pF2 c6795pF2S = c6795pF2.s(iT);
                abstractC7063qF2Arr[i2].a(c6795pF2.d, Integer.bitCount(c6795pF2.a) * 2, iT);
                c(i, c6795pF2S, obj, i2 + 1);
                return;
            }
        }
        AbstractC7063qF2 abstractC7063qF2 = abstractC7063qF2Arr[i2];
        Object[] objArr = c6795pF2.d;
        abstractC7063qF2.a(objArr, objArr.length, 0);
        while (true) {
            AbstractC7063qF2 abstractC7063qF3 = abstractC7063qF2Arr[i2];
            if (AbstractC2894ag3.b(abstractC7063qF3.O[abstractC7063qF3.Q], obj)) {
                this.P = i2;
                return;
            } else {
                abstractC7063qF2Arr[i2].Q += 2;
            }
        }
    }

    @Override // defpackage.CB1, java.util.Iterator
    public final Object next() {
        if (this.R.S != this.U) {
            throw new ConcurrentModificationException();
        }
        if (!this.Q) {
            throw new NoSuchElementException();
        }
        AbstractC7063qF2 abstractC7063qF2 = this.O[this.P];
        this.S = abstractC7063qF2.O[abstractC7063qF2.Q];
        this.T = true;
        return super.next();
    }

    @Override // defpackage.CB1, java.util.Iterator
    public final void remove() {
        if (!this.T) {
            throw new IllegalStateException();
        }
        boolean z = this.Q;
        DB1 db1 = this.R;
        if (!z) {
            ZF2.c(db1).remove(this.S);
        } else {
            if (!z) {
                throw new NoSuchElementException();
            }
            AbstractC7063qF2 abstractC7063qF2 = this.O[this.P];
            Object obj = abstractC7063qF2.O[abstractC7063qF2.Q];
            ZF2.c(db1).remove(this.S);
            c(obj != null ? obj.hashCode() : 0, db1.Q, obj, 0);
        }
        this.S = null;
        this.T = false;
        this.U = db1.S;
    }
}
