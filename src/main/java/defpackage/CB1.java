package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public abstract class CB1 implements Iterator, TE0 {
    public final AbstractC7063qF2[] O;
    public int P;
    public boolean Q = true;

    public CB1(C6795pF2 c6795pF2, AbstractC7063qF2[] abstractC7063qF2Arr) {
        this.O = abstractC7063qF2Arr;
        abstractC7063qF2Arr[0].a(c6795pF2.d, Integer.bitCount(c6795pF2.a) * 2, 0);
        this.P = 0;
        a();
    }

    public final void a() {
        int i = this.P;
        AbstractC7063qF2[] abstractC7063qF2Arr = this.O;
        AbstractC7063qF2 abstractC7063qF2 = abstractC7063qF2Arr[i];
        if (abstractC7063qF2.Q < abstractC7063qF2.P) {
            return;
        }
        while (-1 < i) {
            int iB = b(i);
            if (iB == -1) {
                AbstractC7063qF2 abstractC7063qF3 = abstractC7063qF2Arr[i];
                int i2 = abstractC7063qF3.Q;
                Object[] objArr = abstractC7063qF3.O;
                if (i2 < objArr.length) {
                    int length = objArr.length;
                    abstractC7063qF3.Q = i2 + 1;
                    iB = b(i);
                }
            }
            if (iB != -1) {
                this.P = iB;
                return;
            }
            if (i > 0) {
                AbstractC7063qF2 abstractC7063qF4 = abstractC7063qF2Arr[i - 1];
                int i3 = abstractC7063qF4.Q;
                int length2 = abstractC7063qF4.O.length;
                abstractC7063qF4.Q = i3 + 1;
            }
            abstractC7063qF2Arr[i].a(C6795pF2.e.d, 0, 0);
            i--;
        }
        this.Q = false;
    }

    public final int b(int i) {
        AbstractC7063qF2[] abstractC7063qF2Arr = this.O;
        AbstractC7063qF2 abstractC7063qF2 = abstractC7063qF2Arr[i];
        int i2 = abstractC7063qF2.Q;
        if (i2 < abstractC7063qF2.P) {
            return i;
        }
        Object[] objArr = abstractC7063qF2.O;
        if (i2 >= objArr.length) {
            return -1;
        }
        int length = objArr.length;
        C6795pF2 c6795pF2 = (C6795pF2) objArr[i2];
        if (i == 6) {
            AbstractC7063qF2 abstractC7063qF3 = abstractC7063qF2Arr[i + 1];
            Object[] objArr2 = c6795pF2.d;
            abstractC7063qF3.a(objArr2, objArr2.length, 0);
        } else {
            abstractC7063qF2Arr[i + 1].a(c6795pF2.d, Integer.bitCount(c6795pF2.a) * 2, 0);
        }
        return b(i + 1);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.Q;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!this.Q) {
            throw new NoSuchElementException();
        }
        Object next = this.O[this.P].next();
        a();
        return next;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
