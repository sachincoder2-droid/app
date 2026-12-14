package defpackage;

import java.util.ConcurrentModificationException;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class RB1 extends AbstractC4044f0 {
    public final PB1 Q;
    public int R;
    public C6527oF2 S;
    public int T;

    public RB1(PB1 pb1, int i) {
        super(i, pb1.d());
        this.Q = pb1;
        this.R = pb1.i();
        this.T = -1;
        b();
    }

    public final void a() {
        if (this.R != this.Q.i()) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // defpackage.AbstractC4044f0, java.util.ListIterator
    public final void add(Object obj) {
        a();
        int i = this.O;
        PB1 pb1 = this.Q;
        pb1.add(i, obj);
        this.O++;
        this.P = pb1.d();
        this.R = pb1.i();
        this.T = -1;
        b();
    }

    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v4 */
    public final void b() {
        PB1 pb1 = this.Q;
        Object[] objArr = pb1.T;
        if (objArr == null) {
            this.S = null;
            return;
        }
        int i = (pb1.V - 1) & (-32);
        int i2 = this.O;
        if (i2 > i) {
            i2 = i;
        }
        int i3 = (pb1.R / 5) + 1;
        C6527oF2 c6527oF2 = this.S;
        if (c6527oF2 == null) {
            this.S = new C6527oF2(objArr, i2, i, i3);
            return;
        }
        c6527oF2.O = i2;
        c6527oF2.P = i;
        c6527oF2.Q = i3;
        if (c6527oF2.R.length < i3) {
            c6527oF2.R = new Object[i3];
        }
        c6527oF2.R[0] = objArr;
        ?? r6 = i2 == i ? 1 : 0;
        c6527oF2.S = r6;
        c6527oF2.b(i2 - r6, 1);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        a();
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i = this.O;
        this.T = i;
        C6527oF2 c6527oF2 = this.S;
        PB1 pb1 = this.Q;
        if (c6527oF2 == null) {
            Object[] objArr = pb1.U;
            this.O = i + 1;
            return objArr[i];
        }
        if (c6527oF2.hasNext()) {
            this.O++;
            return c6527oF2.next();
        }
        Object[] objArr2 = pb1.U;
        int i2 = this.O;
        this.O = i2 + 1;
        return objArr2[i2 - c6527oF2.P];
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        a();
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i = this.O;
        this.T = i - 1;
        C6527oF2 c6527oF2 = this.S;
        PB1 pb1 = this.Q;
        if (c6527oF2 == null) {
            Object[] objArr = pb1.U;
            int i2 = i - 1;
            this.O = i2;
            return objArr[i2];
        }
        int i3 = c6527oF2.P;
        if (i <= i3) {
            this.O = i - 1;
            return c6527oF2.previous();
        }
        Object[] objArr2 = pb1.U;
        int i4 = i - 1;
        this.O = i4;
        return objArr2[i4 - i3];
    }

    @Override // defpackage.AbstractC4044f0, java.util.ListIterator, java.util.Iterator
    public final void remove() {
        a();
        int i = this.T;
        if (i == -1) {
            throw new IllegalStateException();
        }
        PB1 pb1 = this.Q;
        pb1.e(i);
        int i2 = this.T;
        if (i2 < this.O) {
            this.O = i2;
        }
        this.P = pb1.d();
        this.R = pb1.i();
        this.T = -1;
        b();
    }

    @Override // defpackage.AbstractC4044f0, java.util.ListIterator
    public final void set(Object obj) {
        a();
        int i = this.T;
        if (i == -1) {
            throw new IllegalStateException();
        }
        PB1 pb1 = this.Q;
        pb1.set(i, obj);
        this.R = pb1.i();
        b();
    }
}
