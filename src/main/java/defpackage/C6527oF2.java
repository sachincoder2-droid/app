package defpackage;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: oF2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6527oF2 extends AbstractC4044f0 {
    public int Q;
    public Object[] R;
    public boolean S;

    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v3 */
    public C6527oF2(Object[] objArr, int i, int i2, int i3) {
        super(i, i2);
        this.Q = i3;
        Object[] objArr2 = new Object[i3];
        this.R = objArr2;
        ?? r5 = i == i2 ? 1 : 0;
        this.S = r5;
        objArr2[0] = objArr;
        b(i - r5, 1);
    }

    public final Object a() {
        return ((Object[]) this.R[this.Q - 1])[this.O & 31];
    }

    public final void b(int i, int i2) {
        int i3 = (this.Q - i2) * 5;
        while (i2 < this.Q) {
            Object[] objArr = this.R;
            objArr[i2] = ((Object[]) objArr[i2 - 1])[AbstractC3157bf3.f(i, i3)];
            i3 -= 5;
            i2++;
        }
    }

    public final void c(int i) {
        int i2 = 0;
        while (AbstractC3157bf3.f(this.O, i2) == i) {
            i2 += 5;
        }
        if (i2 > 0) {
            b(this.O, ((this.Q - 1) - (i2 / 5)) + 1);
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object objA = a();
        int i = this.O + 1;
        this.O = i;
        if (i == this.P) {
            this.S = true;
            return objA;
        }
        c(0);
        return objA;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        this.O--;
        if (this.S) {
            this.S = false;
            return a();
        }
        c(31);
        return a();
    }
}
