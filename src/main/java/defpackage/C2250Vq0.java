package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.UnaryOperator;

/* JADX INFO: renamed from: Vq0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2250Vq0 implements List, TE0 {
    public int R;
    public Object[] O = new Object[16];
    public long[] P = new long[16];
    public int Q = -1;
    public boolean S = true;

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ void add(int i, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        this.Q = -1;
        f();
        this.S = true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return (obj instanceof AbstractC2902ai1) && indexOf((AbstractC2902ai1) obj) != -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains((AbstractC2902ai1) it.next())) {
                return false;
            }
        }
        return true;
    }

    public final long d() {
        long jA = AbstractC8765wc3.a(Float.POSITIVE_INFINITY, false);
        int i = this.Q + 1;
        int iF = AbstractC6820pM.f(this);
        if (i <= iF) {
            while (true) {
                long j = this.P[i];
                if (AbstractC5659l13.a(j, jA) < 0) {
                    jA = j;
                }
                if (Float.intBitsToFloat((int) (jA >> 32)) < 0.0f && ((int) (4294967295L & jA)) != 0) {
                    return jA;
                }
                if (i != iF) {
                    i++;
                }
            }
        }
        return jA;
    }

    public final void e(AbstractC2902ai1 abstractC2902ai1, float f, boolean z, InterfaceC0035Ai0 interfaceC0035Ai0) {
        int i = this.Q;
        int i2 = i + 1;
        this.Q = i2;
        Object[] objArr = this.O;
        if (i2 >= objArr.length) {
            int length = objArr.length + 16;
            this.O = Arrays.copyOf(objArr, length);
            this.P = Arrays.copyOf(this.P, length);
        }
        Object[] objArr2 = this.O;
        int i3 = this.Q;
        objArr2[i3] = abstractC2902ai1;
        this.P[i3] = AbstractC8765wc3.a(f, z);
        f();
        interfaceC0035Ai0.a();
        this.Q = i;
    }

    public final void f() {
        int i = this.Q + 1;
        int iF = AbstractC6820pM.f(this);
        if (i <= iF) {
            while (true) {
                this.O[i] = null;
                if (i == iF) {
                    break;
                } else {
                    i++;
                }
            }
        }
        this.R = this.Q + 1;
    }

    @Override // java.util.List
    public final Object get(int i) {
        return (AbstractC2902ai1) this.O[i];
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof AbstractC2902ai1)) {
            return -1;
        }
        AbstractC2902ai1 abstractC2902ai1 = (AbstractC2902ai1) obj;
        int iF = AbstractC6820pM.f(this);
        if (iF < 0) {
            return -1;
        }
        int i = 0;
        while (!AbstractC2894ag3.b(this.O[i], abstractC2902ai1)) {
            if (i == iF) {
                return -1;
            }
            i++;
        }
        return i;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.R == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new C2042Tq0(this, 0, 7);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof AbstractC2902ai1)) {
            return -1;
        }
        AbstractC2902ai1 abstractC2902ai1 = (AbstractC2902ai1) obj;
        for (int iF = AbstractC6820pM.f(this); -1 < iF; iF--) {
            if (AbstractC2894ag3.b(this.O[iF], abstractC2902ai1)) {
                return iF;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new C2042Tq0(this, 0, 7);
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final void replaceAll(UnaryOperator unaryOperator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.R;
    }

    @Override // java.util.List
    public final void sort(Comparator comparator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        return new C2146Uq0(this, i, i2);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return UN1.e(this);
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        return new C2042Tq0(this, i, 6);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return UN1.f(this, objArr);
    }
}
