package defpackage;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: renamed from: cO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3348cO0 extends AbstractC4848i0 implements RandomAccess, Serializable {
    public static final C3348cO0 U;
    public Object[] O;
    public final int P;
    public int Q;
    public boolean R;
    public final C3348cO0 S;
    public final C3348cO0 T;

    static {
        C3348cO0 c3348cO0 = new C3348cO0(0);
        c3348cO0.R = true;
        U = c3348cO0;
    }

    public C3348cO0(Object[] objArr, int i, int i2, boolean z, C3348cO0 c3348cO0, C3348cO0 c3348cO1) {
        this.O = objArr;
        this.P = i;
        this.Q = i2;
        this.R = z;
        this.S = c3348cO0;
        this.T = c3348cO1;
        if (c3348cO0 != null) {
            ((AbstractList) this).modCount = ((AbstractList) c3348cO0).modCount;
        }
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        k();
        j();
        i(this.P + this.Q, obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        k();
        j();
        int size = collection.size();
        h(this.P + this.Q, collection, size);
        return size > 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        k();
        j();
        n(this.P, this.Q);
    }

    @Override // defpackage.AbstractC4848i0
    public final int d() {
        j();
        return this.Q;
    }

    @Override // defpackage.AbstractC4848i0
    public final Object e(int i) {
        k();
        j();
        int i2 = this.Q;
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException(AbstractC1258Mc0.h(i, i2, "index: ", ", size: "));
        }
        return m(this.P + i);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        j();
        if (obj != this) {
            if (!(obj instanceof List)) {
                return false;
            }
            List list = (List) obj;
            Object[] objArr = this.O;
            int i = this.Q;
            if (i != list.size()) {
                return false;
            }
            for (int i2 = 0; i2 < i; i2++) {
                if (!AbstractC2894ag3.b(objArr[this.P + i2], list.get(i2))) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        j();
        int i2 = this.Q;
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException(AbstractC1258Mc0.h(i, i2, "index: ", ", size: "));
        }
        return this.O[this.P + i];
    }

    public final void h(int i, Collection collection, int i2) {
        ((AbstractList) this).modCount++;
        C3348cO0 c3348cO0 = this.S;
        if (c3348cO0 != null) {
            c3348cO0.h(i, collection, i2);
            this.O = c3348cO0.O;
            this.Q += i2;
        } else {
            l(i, i2);
            Iterator it = collection.iterator();
            for (int i3 = 0; i3 < i2; i3++) {
                this.O[i + i3] = it.next();
            }
        }
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        j();
        Object[] objArr = this.O;
        int i = this.Q;
        int iHashCode = 1;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = objArr[this.P + i2];
            iHashCode = (iHashCode * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return iHashCode;
    }

    public final void i(int i, Object obj) {
        ((AbstractList) this).modCount++;
        C3348cO0 c3348cO0 = this.S;
        if (c3348cO0 == null) {
            l(i, 1);
            this.O[i] = obj;
        } else {
            c3348cO0.i(i, obj);
            this.O = c3348cO0.O;
            this.Q++;
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        j();
        for (int i = 0; i < this.Q; i++) {
            if (AbstractC2894ag3.b(this.O[this.P + i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        j();
        return this.Q == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final void j() {
        C3348cO0 c3348cO0 = this.T;
        if (c3348cO0 != null && ((AbstractList) c3348cO0).modCount != ((AbstractList) this).modCount) {
            throw new ConcurrentModificationException();
        }
    }

    public final void k() {
        C3348cO0 c3348cO0;
        if (this.R || ((c3348cO0 = this.T) != null && c3348cO0.R)) {
            throw new UnsupportedOperationException();
        }
    }

    public final void l(int i, int i2) {
        int i3 = this.Q + i2;
        if (i3 < 0) {
            throw new OutOfMemoryError();
        }
        Object[] objArr = this.O;
        if (i3 > objArr.length) {
            int length = objArr.length;
            int i4 = length + (length >> 1);
            if (i4 - i3 < 0) {
                i4 = i3;
            }
            if (i4 - 2147483639 > 0) {
                i4 = i3 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
            }
            this.O = Arrays.copyOf(objArr, i4);
        }
        Object[] objArr2 = this.O;
        AbstractC0450Ei.n(objArr2, objArr2, i + i2, i, this.P + this.Q);
        this.Q += i2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        j();
        for (int i = this.Q - 1; i >= 0; i--) {
            if (AbstractC2894ag3.b(this.O[this.P + i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    public final Object m(int i) {
        ((AbstractList) this).modCount++;
        C3348cO0 c3348cO0 = this.S;
        if (c3348cO0 != null) {
            Object objM = c3348cO0.m(i);
            this.Q--;
            return objM;
        }
        Object[] objArr = this.O;
        Object obj = objArr[i];
        int i2 = this.Q;
        int i3 = this.P;
        AbstractC0450Ei.n(objArr, objArr, i, i + 1, i2 + i3);
        Object[] objArr2 = this.O;
        int i4 = this.Q;
        objArr2[(i3 + i4) - 1] = null;
        this.Q = i4 - 1;
        return obj;
    }

    public final void n(int i, int i2) {
        if (i2 > 0) {
            ((AbstractList) this).modCount++;
        }
        C3348cO0 c3348cO0 = this.S;
        if (c3348cO0 != null) {
            c3348cO0.n(i, i2);
        } else {
            Object[] objArr = this.O;
            AbstractC0450Ei.n(objArr, objArr, i, i + i2, this.Q);
            Object[] objArr2 = this.O;
            int i3 = this.Q;
            Gh3.b(objArr2, i3 - i2, i3);
        }
        this.Q -= i2;
    }

    public final int o(int i, int i2, Collection collection, boolean z) {
        int iO;
        C3348cO0 c3348cO0 = this.S;
        if (c3348cO0 != null) {
            iO = c3348cO0.o(i, i2, collection, z);
        } else {
            int i3 = 0;
            int i4 = 0;
            while (i3 < i2) {
                int i5 = i + i3;
                if (collection.contains(this.O[i5]) == z) {
                    Object[] objArr = this.O;
                    i3++;
                    objArr[i4 + i] = objArr[i5];
                    i4++;
                } else {
                    i3++;
                }
            }
            int i6 = i2 - i4;
            Object[] objArr2 = this.O;
            AbstractC0450Ei.n(objArr2, objArr2, i + i4, i2 + i, this.Q);
            Object[] objArr3 = this.O;
            int i7 = this.Q;
            Gh3.b(objArr3, i7 - i6, i7);
            iO = i6;
        }
        if (iO > 0) {
            ((AbstractList) this).modCount++;
        }
        this.Q -= iO;
        return iO;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        k();
        j();
        int iIndexOf = indexOf(obj);
        if (iIndexOf >= 0) {
            e(iIndexOf);
        }
        return iIndexOf >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        k();
        j();
        return o(this.P, this.Q, collection, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        k();
        j();
        return o(this.P, this.Q, collection, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        k();
        j();
        int i2 = this.Q;
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException(AbstractC1258Mc0.h(i, i2, "index: ", ", size: "));
        }
        Object[] objArr = this.O;
        int i3 = this.P;
        Object obj2 = objArr[i3 + i];
        objArr[i3 + i] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i, int i2) {
        U73.c(i, i2, this.Q);
        Object[] objArr = this.O;
        int i3 = this.P + i;
        int i4 = i2 - i;
        boolean z = this.R;
        C3348cO0 c3348cO0 = this.T;
        return new C3348cO0(objArr, i3, i4, z, this, c3348cO0 == null ? this : c3348cO0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        j();
        int length = objArr.length;
        int i = this.Q;
        int i2 = this.P;
        if (length < i) {
            return Arrays.copyOfRange(this.O, i2, i + i2, objArr.getClass());
        }
        AbstractC0450Ei.n(this.O, objArr, 0, i2, i + i2);
        int i3 = this.Q;
        if (i3 < objArr.length) {
            objArr[i3] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        j();
        Object[] objArr = this.O;
        int i = this.Q;
        StringBuilder sb = new StringBuilder((i * 3) + 2);
        sb.append("[");
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            Object obj = objArr[this.P + i2];
            if (obj == this) {
                sb.append("(this Collection)");
            } else {
                sb.append(obj);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        j();
        int i2 = this.Q;
        if (i < 0 || i > i2) {
            throw new IndexOutOfBoundsException(AbstractC1258Mc0.h(i, i2, "index: ", ", size: "));
        }
        return new C2042Tq0(this, i);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        k();
        j();
        int i2 = this.Q;
        if (i >= 0 && i <= i2) {
            i(this.P + i, obj);
            return;
        }
        throw new IndexOutOfBoundsException(AbstractC1258Mc0.h(i, i2, "index: ", ", size: "));
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        k();
        j();
        int i2 = this.Q;
        if (i >= 0 && i <= i2) {
            int size = collection.size();
            h(this.P + i, collection, size);
            return size > 0;
        }
        throw new IndexOutOfBoundsException(AbstractC1258Mc0.h(i, i2, "index: ", ", size: "));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        j();
        Object[] objArr = this.O;
        int i = this.Q;
        int i2 = this.P;
        int i3 = i + i2;
        AbstractC5813lb3.d(i3, objArr.length);
        return Arrays.copyOfRange(objArr, i2, i3);
    }

    public C3348cO0() {
        this(10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C3348cO0(int i) {
        this(new Object[i], 0, 0, false, null, null);
        if (i >= 0) {
            return;
        }
        throw new IllegalArgumentException("capacity must be non-negative.".toString());
    }
}
