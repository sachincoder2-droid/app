package defpackage;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: Di, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0346Di implements Collection, Set, UE0, YE0 {
    public int[] O;
    public Object[] P;
    public int Q;

    public C0346Di(int i) {
        this.O = AbstractC6190n03.a;
        this.P = AbstractC6190n03.c;
        if (i > 0) {
            this.O = new int[i];
            this.P = new Object[i];
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        int i;
        int iB;
        int i2 = this.Q;
        if (obj == null) {
            iB = AbstractC5277jb3.b(this, null, 0);
            i = 0;
        } else {
            int iHashCode = obj.hashCode();
            i = iHashCode;
            iB = AbstractC5277jb3.b(this, obj, iHashCode);
        }
        if (iB >= 0) {
            return false;
        }
        int i3 = ~iB;
        int[] iArr = this.O;
        if (i2 >= iArr.length) {
            int i4 = 8;
            if (i2 >= 8) {
                i4 = (i2 >> 1) + i2;
            } else if (i2 < 4) {
                i4 = 4;
            }
            Object[] objArr = this.P;
            int[] iArr2 = new int[i4];
            this.O = iArr2;
            this.P = new Object[i4];
            if (i2 != this.Q) {
                throw new ConcurrentModificationException();
            }
            if (!(iArr2.length == 0)) {
                AbstractC0450Ei.o(0, iArr.length, 6, iArr, iArr2);
                AbstractC0450Ei.q(objArr, this.P, 0, objArr.length, 6);
            }
        }
        if (i3 < i2) {
            int[] iArr3 = this.O;
            int i5 = i3 + 1;
            AbstractC0450Ei.l(i5, i3, i2, iArr3, iArr3);
            Object[] objArr2 = this.P;
            AbstractC0450Ei.n(objArr2, objArr2, i5, i3, i2);
        }
        int i6 = this.Q;
        if (i2 == i6) {
            int[] iArr4 = this.O;
            if (i3 < iArr4.length) {
                iArr4[i3] = i;
                this.P[i3] = obj;
                this.Q = i6 + 1;
                return true;
            }
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        int size = collection.size() + this.Q;
        int i = this.Q;
        int[] iArr = this.O;
        boolean zAdd = false;
        if (iArr.length < size) {
            Object[] objArr = this.P;
            int[] iArr2 = new int[size];
            this.O = iArr2;
            this.P = new Object[size];
            if (i > 0) {
                AbstractC0450Ei.o(0, i, 6, iArr, iArr2);
                AbstractC0450Ei.q(objArr, this.P, 0, this.Q, 6);
            }
        }
        if (this.Q != i) {
            throw new ConcurrentModificationException();
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    @Override // java.util.Collection, java.util.Set
    public final void clear() {
        if (this.Q != 0) {
            this.O = AbstractC6190n03.a;
            this.P = AbstractC6190n03.c;
            this.Q = 0;
        }
        if (this.Q != 0) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return (obj == null ? AbstractC5277jb3.b(this, null, 0) : AbstractC5277jb3.b(this, obj, obj.hashCode())) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public final Object d(int i) {
        int i2 = this.Q;
        Object[] objArr = this.P;
        Object obj = objArr[i];
        if (i2 <= 1) {
            clear();
        } else {
            int i3 = i2 - 1;
            int[] iArr = this.O;
            if (iArr.length <= 8 || i2 >= iArr.length / 3) {
                if (i < i3) {
                    int i4 = i + 1;
                    AbstractC0450Ei.l(i, i4, i2, iArr, iArr);
                    Object[] objArr2 = this.P;
                    AbstractC0450Ei.n(objArr2, objArr2, i, i4, i2);
                }
                this.P[i3] = null;
            } else {
                int i5 = i2 > 8 ? i2 + (i2 >> 1) : 8;
                int[] iArr2 = new int[i5];
                this.O = iArr2;
                this.P = new Object[i5];
                if (i > 0) {
                    AbstractC0450Ei.o(0, i, 6, iArr, iArr2);
                    AbstractC0450Ei.q(objArr, this.P, 0, i, 6);
                }
                if (i < i3) {
                    int i6 = i + 1;
                    AbstractC0450Ei.l(i, i6, i2, iArr, this.O);
                    AbstractC0450Ei.n(objArr, this.P, i, i6, i2);
                }
            }
            if (i2 != this.Q) {
                throw new ConcurrentModificationException();
            }
            this.Q = i3;
        }
        return obj;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof Set) && this.Q == ((Set) obj).size()) {
            try {
                int i = this.Q;
                for (int i2 = 0; i2 < i; i2++) {
                    if (((Set) obj).contains(this.P[i2])) {
                    }
                }
                return true;
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        int[] iArr = this.O;
        int i = this.Q;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            i2 += iArr[i3];
        }
        return i2;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.Q <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new C9327yi(this);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int iB = obj == null ? AbstractC5277jb3.b(this, null, 0) : AbstractC5277jb3.b(this, obj, obj.hashCode());
        if (iB < 0) {
            return false;
        }
        d(iB);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        Iterator it = collection.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        boolean z = false;
        for (int i = this.Q - 1; -1 < i; i--) {
            if (!AbstractC6552oM.B(collection, this.P[i])) {
                d(i);
                z = true;
            }
        }
        return z;
    }

    @Override // java.util.Collection, java.util.Set
    public final int size() {
        return this.Q;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray() {
        Object[] objArr = this.P;
        int i = this.Q;
        AbstractC5813lb3.d(i, objArr.length);
        return Arrays.copyOfRange(objArr, 0, i);
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.Q * 14);
        sb.append('{');
        int i = this.Q;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            Object obj = this.P[i2];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] objArr) {
        int i = this.Q;
        if (objArr.length < i) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i);
        } else if (objArr.length > i) {
            objArr[i] = null;
        }
        AbstractC0450Ei.n(this.P, objArr, 0, 0, this.Q);
        return objArr;
    }

    public C0346Di() {
        this(0);
    }
}
