package defpackage;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: wi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C8791wi extends AbstractC4848i0 {
    public static final Object[] R = new Object[0];
    public int O;
    public Object[] P;
    public int Q;

    public C8791wi(int i) {
        Object[] objArr;
        if (i == 0) {
            objArr = R;
        } else {
            if (i <= 0) {
                throw new IllegalArgumentException(AbstractC6494o8.j("Illegal Capacity: ", i));
            }
            objArr = new Object[i];
        }
        this.P = objArr;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i2 = this.Q;
        if (i < 0 || i > i2) {
            throw new IndexOutOfBoundsException(AbstractC1258Mc0.h(i, i2, "index: ", ", size: "));
        }
        if (i == i2) {
            h(obj);
            return;
        }
        if (i == 0) {
            f(obj);
            return;
        }
        j(i2 + 1);
        int iN = n(this.O + i);
        int i3 = this.Q;
        if (i < ((i3 + 1) >> 1)) {
            int length = iN == 0 ? this.P.length - 1 : iN - 1;
            int i4 = this.O;
            int length2 = i4 == 0 ? this.P.length - 1 : i4 - 1;
            if (length >= i4) {
                Object[] objArr = this.P;
                objArr[length2] = objArr[i4];
                AbstractC0450Ei.n(objArr, objArr, i4, i4 + 1, length + 1);
            } else {
                Object[] objArr2 = this.P;
                AbstractC0450Ei.n(objArr2, objArr2, i4 - 1, i4, objArr2.length);
                Object[] objArr3 = this.P;
                objArr3[objArr3.length - 1] = objArr3[0];
                AbstractC0450Ei.n(objArr3, objArr3, 0, 1, length + 1);
            }
            this.P[length] = obj;
            this.O = length2;
        } else {
            int iN2 = n(i3 + this.O);
            if (iN < iN2) {
                Object[] objArr4 = this.P;
                AbstractC0450Ei.n(objArr4, objArr4, iN + 1, iN, iN2);
            } else {
                Object[] objArr5 = this.P;
                AbstractC0450Ei.n(objArr5, objArr5, 1, 0, iN2);
                Object[] objArr6 = this.P;
                objArr6[0] = objArr6[objArr6.length - 1];
                AbstractC0450Ei.n(objArr6, objArr6, iN + 1, iN, objArr6.length - 1);
            }
            this.P[iN] = obj;
        }
        this.Q++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        int i2 = this.Q;
        if (i < 0 || i > i2) {
            throw new IndexOutOfBoundsException(AbstractC1258Mc0.h(i, i2, "index: ", ", size: "));
        }
        if (collection.isEmpty()) {
            return false;
        }
        int i3 = this.Q;
        if (i == i3) {
            return addAll(collection);
        }
        j(collection.size() + i3);
        int iN = n(this.Q + this.O);
        int iN2 = n(this.O + i);
        int size = collection.size();
        if (i < ((this.Q + 1) >> 1)) {
            int i4 = this.O;
            int length = i4 - size;
            if (iN2 < i4) {
                Object[] objArr = this.P;
                AbstractC0450Ei.n(objArr, objArr, length, i4, objArr.length);
                if (size >= iN2) {
                    Object[] objArr2 = this.P;
                    AbstractC0450Ei.n(objArr2, objArr2, objArr2.length - size, 0, iN2);
                } else {
                    Object[] objArr3 = this.P;
                    AbstractC0450Ei.n(objArr3, objArr3, objArr3.length - size, 0, size);
                    Object[] objArr4 = this.P;
                    AbstractC0450Ei.n(objArr4, objArr4, 0, size, iN2);
                }
            } else if (length >= 0) {
                Object[] objArr5 = this.P;
                AbstractC0450Ei.n(objArr5, objArr5, length, i4, iN2);
            } else {
                Object[] objArr6 = this.P;
                length += objArr6.length;
                int i5 = iN2 - i4;
                int length2 = objArr6.length - length;
                if (length2 >= i5) {
                    AbstractC0450Ei.n(objArr6, objArr6, length, i4, iN2);
                } else {
                    AbstractC0450Ei.n(objArr6, objArr6, length, i4, i4 + length2);
                    Object[] objArr7 = this.P;
                    AbstractC0450Ei.n(objArr7, objArr7, 0, this.O + length2, iN2);
                }
            }
            this.O = length;
            int length3 = iN2 - size;
            if (length3 < 0) {
                length3 += this.P.length;
            }
            i(length3, collection);
        } else {
            int i6 = iN2 + size;
            if (iN2 < iN) {
                int i7 = size + iN;
                Object[] objArr8 = this.P;
                if (i7 <= objArr8.length) {
                    AbstractC0450Ei.n(objArr8, objArr8, i6, iN2, iN);
                } else if (i6 >= objArr8.length) {
                    AbstractC0450Ei.n(objArr8, objArr8, i6 - objArr8.length, iN2, iN);
                } else {
                    int length4 = iN - (i7 - objArr8.length);
                    AbstractC0450Ei.n(objArr8, objArr8, 0, length4, iN);
                    Object[] objArr9 = this.P;
                    AbstractC0450Ei.n(objArr9, objArr9, i6, iN2, length4);
                }
            } else {
                Object[] objArr10 = this.P;
                AbstractC0450Ei.n(objArr10, objArr10, size, 0, iN);
                Object[] objArr11 = this.P;
                if (i6 >= objArr11.length) {
                    AbstractC0450Ei.n(objArr11, objArr11, i6 - objArr11.length, iN2, objArr11.length);
                } else {
                    AbstractC0450Ei.n(objArr11, objArr11, 0, objArr11.length - size, objArr11.length);
                    Object[] objArr12 = this.P;
                    AbstractC0450Ei.n(objArr12, objArr12, i6, iN2, objArr12.length - size);
                }
            }
            i(iN2, collection);
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        int iN = n(d() + this.O);
        int i = this.O;
        if (i < iN) {
            Arrays.fill(this.P, i, iN, (Object) null);
        } else if (!isEmpty()) {
            Object[] objArr = this.P;
            Arrays.fill(objArr, this.O, objArr.length, (Object) null);
            Arrays.fill(this.P, 0, iN, (Object) null);
        }
        this.O = 0;
        this.Q = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // defpackage.AbstractC4848i0
    public final int d() {
        return this.Q;
    }

    @Override // defpackage.AbstractC4848i0
    public final Object e(int i) {
        int i2 = this.Q;
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException(AbstractC1258Mc0.h(i, i2, "index: ", ", size: "));
        }
        if (i == AbstractC6820pM.f(this)) {
            return p();
        }
        if (i == 0) {
            return o();
        }
        int iN = n(this.O + i);
        Object[] objArr = this.P;
        Object obj = objArr[iN];
        if (i < (this.Q >> 1)) {
            int i3 = this.O;
            if (iN >= i3) {
                AbstractC0450Ei.n(objArr, objArr, i3 + 1, i3, iN);
            } else {
                AbstractC0450Ei.n(objArr, objArr, 1, 0, iN);
                Object[] objArr2 = this.P;
                objArr2[0] = objArr2[objArr2.length - 1];
                int i4 = this.O;
                AbstractC0450Ei.n(objArr2, objArr2, i4 + 1, i4, objArr2.length - 1);
            }
            Object[] objArr3 = this.P;
            int i5 = this.O;
            objArr3[i5] = null;
            this.O = l(i5);
        } else {
            int iN2 = n(AbstractC6820pM.f(this) + this.O);
            if (iN <= iN2) {
                Object[] objArr4 = this.P;
                AbstractC0450Ei.n(objArr4, objArr4, iN, iN + 1, iN2 + 1);
            } else {
                Object[] objArr5 = this.P;
                AbstractC0450Ei.n(objArr5, objArr5, iN, iN + 1, objArr5.length);
                Object[] objArr6 = this.P;
                objArr6[objArr6.length - 1] = objArr6[0];
                AbstractC0450Ei.n(objArr6, objArr6, 0, 1, iN2 + 1);
            }
            this.P[iN2] = null;
        }
        this.Q--;
        return obj;
    }

    public final void f(Object obj) {
        j(this.Q + 1);
        int length = this.O;
        if (length == 0) {
            length = this.P.length;
        }
        int i = length - 1;
        this.O = i;
        this.P[i] = obj;
        this.Q++;
    }

    public final Object first() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        return this.P[this.O];
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        int iD = d();
        if (i < 0 || i >= iD) {
            throw new IndexOutOfBoundsException(AbstractC1258Mc0.h(i, iD, "index: ", ", size: "));
        }
        return this.P[n(this.O + i)];
    }

    public final void h(Object obj) {
        j(d() + 1);
        this.P[n(d() + this.O)] = obj;
        this.Q = d() + 1;
    }

    public final void i(int i, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.P.length;
        while (i < length && it.hasNext()) {
            this.P[i] = it.next();
            i++;
        }
        int i2 = this.O;
        for (int i3 = 0; i3 < i2 && it.hasNext(); i3++) {
            this.P[i3] = it.next();
        }
        this.Q = collection.size() + d();
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int i;
        int iN = n(d() + this.O);
        int length = this.O;
        if (length < iN) {
            while (length < iN) {
                if (AbstractC2894ag3.b(obj, this.P[length])) {
                    i = this.O;
                } else {
                    length++;
                }
            }
            return -1;
        }
        if (length < iN) {
            return -1;
        }
        int length2 = this.P.length;
        while (length < length2) {
            if (AbstractC2894ag3.b(obj, this.P[length])) {
                i = this.O;
            } else {
                length++;
            }
        }
        for (int i2 = 0; i2 < iN; i2++) {
            if (AbstractC2894ag3.b(obj, this.P[i2])) {
                length = i2 + this.P.length;
                i = this.O;
            }
        }
        return -1;
        return length - i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return d() == 0;
    }

    public final void j(int i) {
        if (i < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] objArr = this.P;
        if (i <= objArr.length) {
            return;
        }
        if (objArr == R) {
            if (i < 10) {
                i = 10;
            }
            this.P = new Object[i];
            return;
        }
        int length = objArr.length;
        int i2 = length + (length >> 1);
        if (i2 - i < 0) {
            i2 = i;
        }
        if (i2 - 2147483639 > 0) {
            i2 = i > 2147483639 ? Integer.MAX_VALUE : 2147483639;
        }
        Object[] objArr2 = new Object[i2];
        AbstractC0450Ei.n(objArr, objArr2, 0, this.O, objArr.length);
        Object[] objArr3 = this.P;
        int length2 = objArr3.length;
        int i3 = this.O;
        AbstractC0450Ei.n(objArr3, objArr2, length2 - i3, 0, i3);
        this.O = 0;
        this.P = objArr2;
    }

    public final Object k() {
        if (isEmpty()) {
            return null;
        }
        return this.P[this.O];
    }

    public final int l(int i) {
        if (i == this.P.length - 1) {
            return 0;
        }
        return i + 1;
    }

    public final Object last() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        return this.P[n(AbstractC6820pM.f(this) + this.O)];
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int length;
        int i;
        int iN = n(d() + this.O);
        int i2 = this.O;
        if (i2 < iN) {
            length = iN - 1;
            if (i2 <= length) {
                while (!AbstractC2894ag3.b(obj, this.P[length])) {
                    if (length != i2) {
                        length--;
                    }
                }
                i = this.O;
                return length - i;
            }
            return -1;
        }
        if (i2 > iN) {
            for (int i3 = iN - 1; -1 < i3; i3--) {
                if (AbstractC2894ag3.b(obj, this.P[i3])) {
                    length = i3 + this.P.length;
                    i = this.O;
                    return length - i;
                }
            }
            length = this.P.length - 1;
            int i4 = this.O;
            if (i4 <= length) {
                while (!AbstractC2894ag3.b(obj, this.P[length])) {
                    if (length != i4) {
                        length--;
                    }
                }
                i = this.O;
                return length - i;
            }
        }
        return -1;
    }

    public final Object m() {
        if (isEmpty()) {
            return null;
        }
        return this.P[n(AbstractC6820pM.f(this) + this.O)];
    }

    public final int n(int i) {
        Object[] objArr = this.P;
        return i >= objArr.length ? i - objArr.length : i;
    }

    public final Object o() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        Object[] objArr = this.P;
        int i = this.O;
        Object obj = objArr[i];
        objArr[i] = null;
        this.O = l(i);
        this.Q = d() - 1;
        return obj;
    }

    public final Object p() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        int iN = n(AbstractC6820pM.f(this) + this.O);
        Object[] objArr = this.P;
        Object obj = objArr[iN];
        objArr[iN] = null;
        this.Q = d() - 1;
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        e(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        int iN;
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.P.length != 0) {
            int iN2 = n(this.Q + this.O);
            int i = this.O;
            if (i < iN2) {
                iN = i;
                while (i < iN2) {
                    Object obj = this.P[i];
                    if (!collection.contains(obj)) {
                        this.P[iN] = obj;
                        iN++;
                    } else {
                        z = true;
                    }
                    i++;
                }
                Arrays.fill(this.P, iN, iN2, (Object) null);
            } else {
                int length = this.P.length;
                boolean z2 = false;
                int i2 = i;
                while (i < length) {
                    Object[] objArr = this.P;
                    Object obj2 = objArr[i];
                    objArr[i] = null;
                    if (!collection.contains(obj2)) {
                        this.P[i2] = obj2;
                        i2++;
                    } else {
                        z2 = true;
                    }
                    i++;
                }
                iN = n(i2);
                for (int i3 = 0; i3 < iN2; i3++) {
                    Object[] objArr2 = this.P;
                    Object obj3 = objArr2[i3];
                    objArr2[i3] = null;
                    if (!collection.contains(obj3)) {
                        this.P[iN] = obj3;
                        iN = l(iN);
                    } else {
                        z2 = true;
                    }
                }
                z = z2;
            }
            if (z) {
                int length2 = iN - this.O;
                if (length2 < 0) {
                    length2 += this.P.length;
                }
                this.Q = length2;
            }
        }
        return z;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        int iN;
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.P.length != 0) {
            int iN2 = n(this.Q + this.O);
            int i = this.O;
            if (i < iN2) {
                iN = i;
                while (i < iN2) {
                    Object obj = this.P[i];
                    if (collection.contains(obj)) {
                        this.P[iN] = obj;
                        iN++;
                    } else {
                        z = true;
                    }
                    i++;
                }
                Arrays.fill(this.P, iN, iN2, (Object) null);
            } else {
                int length = this.P.length;
                boolean z2 = false;
                int i2 = i;
                while (i < length) {
                    Object[] objArr = this.P;
                    Object obj2 = objArr[i];
                    objArr[i] = null;
                    if (collection.contains(obj2)) {
                        this.P[i2] = obj2;
                        i2++;
                    } else {
                        z2 = true;
                    }
                    i++;
                }
                iN = n(i2);
                for (int i3 = 0; i3 < iN2; i3++) {
                    Object[] objArr2 = this.P;
                    Object obj3 = objArr2[i3];
                    objArr2[i3] = null;
                    if (collection.contains(obj3)) {
                        this.P[iN] = obj3;
                        iN = l(iN);
                    } else {
                        z2 = true;
                    }
                }
                z = z2;
            }
            if (z) {
                int length2 = iN - this.O;
                if (length2 < 0) {
                    length2 += this.P.length;
                }
                this.Q = length2;
            }
        }
        return z;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        int iD = d();
        if (i < 0 || i >= iD) {
            throw new IndexOutOfBoundsException(AbstractC1258Mc0.h(i, iD, "index: ", ", size: "));
        }
        int iN = n(this.O + i);
        Object[] objArr = this.P;
        Object obj2 = objArr[iN];
        objArr[iN] = obj;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[d()]);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        int length = objArr.length;
        int i = this.Q;
        if (length < i) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i);
        }
        int iN = n(this.Q + this.O);
        int i2 = this.O;
        if (i2 < iN) {
            AbstractC0450Ei.q(this.P, objArr, i2, iN, 2);
        } else if (!isEmpty()) {
            Object[] objArr2 = this.P;
            AbstractC0450Ei.n(objArr2, objArr, 0, this.O, objArr2.length);
            Object[] objArr3 = this.P;
            AbstractC0450Ei.n(objArr3, objArr, objArr3.length - this.O, 0, iN);
        }
        int i3 = this.Q;
        if (i3 < objArr.length) {
            objArr[i3] = null;
        }
        return objArr;
    }

    public C8791wi() {
        this.P = R;
    }

    public C8791wi(List list) {
        Object[] array = list.toArray(new Object[0]);
        this.P = array;
        this.Q = array.length;
        if (array.length == 0) {
            this.P = R;
        }
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        h(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        j(collection.size() + d());
        i(n(d() + this.O), collection);
        return true;
    }
}
