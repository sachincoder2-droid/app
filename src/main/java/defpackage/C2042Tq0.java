package defpackage;

import java.util.AbstractList;
import java.util.ConcurrentModificationException;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: Tq0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2042Tq0 implements ListIterator, TE0 {
    public final /* synthetic */ int O;
    public int P;
    public int Q;
    public int R;
    public final Object S;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2042Tq0(C2250Vq0 c2250Vq0, int i, int i2) {
        this(c2250Vq0, (i2 & 1) != 0 ? 0 : i, 0, c2250Vq0.R);
        this.O = 0;
    }

    public void a() {
        if (((AbstractList) ((C3348cO0) this.S)).modCount != this.R) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        switch (this.O) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                a();
                int i = this.P;
                this.P = i + 1;
                C3348cO0 c3348cO0 = (C3348cO0) this.S;
                c3348cO0.add(i, obj);
                this.Q = -1;
                this.R = ((AbstractList) c3348cO0).modCount;
                return;
            default:
                b();
                int i2 = this.P + 1;
                C2628Zg2 c2628Zg2 = (C2628Zg2) this.S;
                c2628Zg2.add(i2, obj);
                this.Q = -1;
                this.P++;
                this.R = c2628Zg2.i();
                return;
        }
    }

    public void b() {
        if (((C2628Zg2) this.S).i() != this.R) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        switch (this.O) {
            case 0:
                return this.P < this.R;
            case 1:
                return this.P < ((C3348cO0) this.S).Q;
            default:
                return this.P < ((C2628Zg2) this.S).size() - 1;
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch (this.O) {
            case 0:
                return this.P > this.Q;
            case 1:
                return this.P > 0;
            default:
                return this.P >= 0;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        switch (this.O) {
            case 0:
                Object[] objArr = ((C2250Vq0) this.S).O;
                int i = this.P;
                this.P = i + 1;
                return (AbstractC2902ai1) objArr[i];
            case 1:
                a();
                int i2 = this.P;
                C3348cO0 c3348cO0 = (C3348cO0) this.S;
                if (i2 >= c3348cO0.Q) {
                    throw new NoSuchElementException();
                }
                this.P = i2 + 1;
                this.Q = i2;
                return c3348cO0.O[c3348cO0.P + i2];
            default:
                b();
                int i3 = this.P + 1;
                this.Q = i3;
                C2628Zg2 c2628Zg2 = (C2628Zg2) this.S;
                I63.b(i3, c2628Zg2.size());
                Object obj = c2628Zg2.get(i3);
                this.P = i3;
                return obj;
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        switch (this.O) {
            case 0:
                return this.P - this.Q;
            case 1:
                return this.P;
            default:
                return this.P + 1;
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        switch (this.O) {
            case 0:
                Object[] objArr = ((C2250Vq0) this.S).O;
                int i = this.P - 1;
                this.P = i;
                return (AbstractC2902ai1) objArr[i];
            case 1:
                a();
                int i2 = this.P;
                if (i2 <= 0) {
                    throw new NoSuchElementException();
                }
                int i3 = i2 - 1;
                this.P = i3;
                this.Q = i3;
                C3348cO0 c3348cO0 = (C3348cO0) this.S;
                return c3348cO0.O[c3348cO0.P + i3];
            default:
                b();
                int i4 = this.P;
                C2628Zg2 c2628Zg2 = (C2628Zg2) this.S;
                I63.b(i4, c2628Zg2.size());
                int i5 = this.P;
                this.Q = i5;
                Object obj = c2628Zg2.get(i5);
                this.P--;
                return obj;
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        switch (this.O) {
            case 0:
                return (this.P - this.Q) - 1;
            case 1:
                return this.P - 1;
            default:
                return this.P;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        switch (this.O) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                a();
                int i = this.Q;
                if (i == -1) {
                    throw new IllegalStateException("Call next() or previous() before removing element from the iterator.".toString());
                }
                C3348cO0 c3348cO0 = (C3348cO0) this.S;
                c3348cO0.e(i);
                this.P = this.Q;
                this.Q = -1;
                this.R = ((AbstractList) c3348cO0).modCount;
                return;
            default:
                b();
                int i2 = this.P;
                C2628Zg2 c2628Zg2 = (C2628Zg2) this.S;
                c2628Zg2.remove(i2);
                this.P--;
                this.Q = -1;
                this.R = c2628Zg2.i();
                return;
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        switch (this.O) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                a();
                int i = this.Q;
                if (i == -1) {
                    throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.".toString());
                }
                ((C3348cO0) this.S).set(i, obj);
                return;
            default:
                b();
                int i2 = this.Q;
                if (i2 < 0) {
                    throw new IllegalStateException("Cannot call set before the first call to next() or previous() or immediately after a call to add() or remove()".toString());
                }
                C2628Zg2 c2628Zg2 = (C2628Zg2) this.S;
                c2628Zg2.set(i2, obj);
                this.R = c2628Zg2.i();
                return;
        }
    }

    public C2042Tq0(C2250Vq0 c2250Vq0, int i, int i2, int i3) {
        this.O = 0;
        this.S = c2250Vq0;
        this.P = i;
        this.Q = i2;
        this.R = i3;
    }

    public C2042Tq0(C2628Zg2 c2628Zg2, int i) {
        this.O = 2;
        this.S = c2628Zg2;
        this.P = i - 1;
        this.Q = -1;
        this.R = c2628Zg2.i();
    }

    public C2042Tq0(C3348cO0 c3348cO0, int i) {
        this.O = 1;
        this.S = c3348cO0;
        this.P = i;
        this.Q = -1;
        this.R = ((AbstractList) c3348cO0).modCount;
    }
}
