package defpackage;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class QB1 extends AbstractC4044f0 {
    public final Object[] Q;
    public final C6527oF2 R;

    public QB1(Object[] objArr, Object[] objArr2, int i, int i2, int i3) {
        super(i, i2);
        this.Q = objArr2;
        int i4 = (i2 - 1) & (-32);
        this.R = new C6527oF2(objArr, i > i4 ? i4 : i, i4, i3);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        C6527oF2 c6527oF2 = this.R;
        if (c6527oF2.hasNext()) {
            this.O++;
            return c6527oF2.next();
        }
        int i = this.O;
        this.O = i + 1;
        return this.Q[i - c6527oF2.P];
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i = this.O;
        C6527oF2 c6527oF2 = this.R;
        int i2 = c6527oF2.P;
        if (i <= i2) {
            this.O = i - 1;
            return c6527oF2.previous();
        }
        int i3 = i - 1;
        this.O = i3;
        return this.Q[i3 - i2];
    }
}
