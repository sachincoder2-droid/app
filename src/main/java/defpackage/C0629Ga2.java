package defpackage;

import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Map;

/* JADX INFO: renamed from: Ga2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0629Ga2 {
    public int[] O;
    public Object[] P;
    public int Q;

    public C0629Ga2(int i) {
        this.O = i == 0 ? AbstractC6190n03.a : new int[i];
        this.P = i == 0 ? AbstractC6190n03.c : new Object[i << 1];
    }

    public final int a(Object obj) {
        int i = this.Q * 2;
        Object[] objArr = this.P;
        if (obj == null) {
            for (int i2 = 1; i2 < i; i2 += 2) {
                if (objArr[i2] == null) {
                    return i2 >> 1;
                }
            }
            return -1;
        }
        for (int i3 = 1; i3 < i; i3 += 2) {
            if (obj.equals(objArr[i3])) {
                return i3 >> 1;
            }
        }
        return -1;
    }

    public final int b(int i, Object obj) {
        int i2 = this.Q;
        if (i2 == 0) {
            return -1;
        }
        int iO = AbstractC6190n03.o(i2, i, this.O);
        if (iO < 0 || AbstractC2894ag3.b(obj, this.P[iO << 1])) {
            return iO;
        }
        int i3 = iO + 1;
        while (i3 < i2 && this.O[i3] == i) {
            if (AbstractC2894ag3.b(obj, this.P[i3 << 1])) {
                return i3;
            }
            i3++;
        }
        for (int i4 = iO - 1; i4 >= 0 && this.O[i4] == i; i4--) {
            if (AbstractC2894ag3.b(obj, this.P[i4 << 1])) {
                return i4;
            }
        }
        return ~i3;
    }

    public final int c(Object obj) {
        return obj == null ? d() : b(obj.hashCode(), obj);
    }

    public final void clear() {
        if (this.Q > 0) {
            this.O = AbstractC6190n03.a;
            this.P = AbstractC6190n03.c;
            this.Q = 0;
        }
        if (this.Q > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(Object obj) {
        return c(obj) >= 0;
    }

    public boolean containsValue(Object obj) {
        return a(obj) >= 0;
    }

    public final int d() {
        int i = this.Q;
        if (i == 0) {
            return -1;
        }
        int iO = AbstractC6190n03.o(i, 0, this.O);
        if (iO < 0 || this.P[iO << 1] == null) {
            return iO;
        }
        int i2 = iO + 1;
        while (i2 < i && this.O[i2] == 0) {
            if (this.P[i2 << 1] == null) {
                return i2;
            }
            i2++;
        }
        for (int i3 = iO - 1; i3 >= 0 && this.O[i3] == 0; i3--) {
            if (this.P[i3 << 1] == null) {
                return i3;
            }
        }
        return ~i2;
    }

    public final Object e(int i) {
        boolean z = false;
        if (i >= 0 && i < this.Q) {
            z = true;
        }
        if (z) {
            return this.P[i << 1];
        }
        Zg3.d("Expected index to be within 0..size()-1, but was " + i);
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        try {
            if (obj instanceof C0629Ga2) {
                int i = this.Q;
                if (i != ((C0629Ga2) obj).Q) {
                    return false;
                }
                C0629Ga2 c0629Ga2 = (C0629Ga2) obj;
                for (int i2 = 0; i2 < i; i2++) {
                    Object objE = e(i2);
                    Object objI = i(i2);
                    Object obj2 = c0629Ga2.get(objE);
                    if (objI == null) {
                        if (obj2 != null || !c0629Ga2.containsKey(objE)) {
                            return false;
                        }
                    } else if (!objI.equals(obj2)) {
                        return false;
                    }
                }
                return true;
            }
            if (!(obj instanceof Map) || this.Q != ((Map) obj).size()) {
                return false;
            }
            int i3 = this.Q;
            for (int i4 = 0; i4 < i3; i4++) {
                Object objE2 = e(i4);
                Object objI2 = i(i4);
                Object obj3 = ((Map) obj).get(objE2);
                if (objI2 == null) {
                    if (obj3 != null || !((Map) obj).containsKey(objE2)) {
                        return false;
                    }
                } else if (!objI2.equals(obj3)) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    public final Object f(int i) {
        if (!(i >= 0 && i < this.Q)) {
            Zg3.d("Expected index to be within 0..size()-1, but was " + i);
            throw null;
        }
        Object[] objArr = this.P;
        int i2 = i << 1;
        Object obj = objArr[i2 + 1];
        int i3 = this.Q;
        if (i3 <= 1) {
            clear();
        } else {
            int i4 = i3 - 1;
            int[] iArr = this.O;
            if (iArr.length <= 8 || i3 >= iArr.length / 3) {
                if (i < i4) {
                    int i5 = i + 1;
                    AbstractC0450Ei.l(i, i5, i3, iArr, iArr);
                    Object[] objArr2 = this.P;
                    AbstractC0450Ei.n(objArr2, objArr2, i2, i5 << 1, i3 << 1);
                }
                Object[] objArr3 = this.P;
                int i6 = i4 << 1;
                objArr3[i6] = null;
                objArr3[i6 + 1] = null;
            } else {
                int i7 = i3 > 8 ? i3 + (i3 >> 1) : 8;
                this.O = Arrays.copyOf(iArr, i7);
                this.P = Arrays.copyOf(this.P, i7 << 1);
                if (i3 != this.Q) {
                    throw new ConcurrentModificationException();
                }
                if (i > 0) {
                    AbstractC0450Ei.l(0, 0, i, iArr, this.O);
                    AbstractC0450Ei.n(objArr, this.P, 0, 0, i2);
                }
                if (i < i4) {
                    int i8 = i + 1;
                    AbstractC0450Ei.l(i, i8, i3, iArr, this.O);
                    AbstractC0450Ei.n(objArr, this.P, i2, i8 << 1, i3 << 1);
                }
            }
            if (i3 != this.Q) {
                throw new ConcurrentModificationException();
            }
            this.Q = i4;
        }
        return obj;
    }

    public Object get(Object obj) {
        int iC = c(obj);
        if (iC >= 0) {
            return this.P[(iC << 1) + 1];
        }
        return null;
    }

    public final Object getOrDefault(Object obj, Object obj2) {
        int iC = c(obj);
        return iC >= 0 ? this.P[(iC << 1) + 1] : obj2;
    }

    public final Object h(int i, Object obj) {
        boolean z = false;
        if (i >= 0 && i < this.Q) {
            z = true;
        }
        if (!z) {
            Zg3.d("Expected index to be within 0..size()-1, but was " + i);
            throw null;
        }
        int i2 = (i << 1) + 1;
        Object[] objArr = this.P;
        Object obj2 = objArr[i2];
        objArr[i2] = obj;
        return obj2;
    }

    public final int hashCode() {
        int[] iArr = this.O;
        Object[] objArr = this.P;
        int i = this.Q;
        int i2 = 1;
        int i3 = 0;
        int iHashCode = 0;
        while (i3 < i) {
            Object obj = objArr[i2];
            iHashCode += (obj != null ? obj.hashCode() : 0) ^ iArr[i3];
            i3++;
            i2 += 2;
        }
        return iHashCode;
    }

    public final Object i(int i) {
        boolean z = false;
        if (i >= 0 && i < this.Q) {
            z = true;
        }
        if (z) {
            return this.P[(i << 1) + 1];
        }
        Zg3.d("Expected index to be within 0..size()-1, but was " + i);
        throw null;
    }

    public final boolean isEmpty() {
        return this.Q <= 0;
    }

    public final Object put(Object obj, Object obj2) {
        int i = this.Q;
        int iHashCode = obj != null ? obj.hashCode() : 0;
        int iB = obj != null ? b(iHashCode, obj) : d();
        if (iB >= 0) {
            int i2 = (iB << 1) + 1;
            Object[] objArr = this.P;
            Object obj3 = objArr[i2];
            objArr[i2] = obj2;
            return obj3;
        }
        int i3 = ~iB;
        int[] iArr = this.O;
        if (i >= iArr.length) {
            int i4 = 8;
            if (i >= 8) {
                i4 = (i >> 1) + i;
            } else if (i < 4) {
                i4 = 4;
            }
            this.O = Arrays.copyOf(iArr, i4);
            this.P = Arrays.copyOf(this.P, i4 << 1);
            if (i != this.Q) {
                throw new ConcurrentModificationException();
            }
        }
        if (i3 < i) {
            int[] iArr2 = this.O;
            int i5 = i3 + 1;
            AbstractC0450Ei.l(i5, i3, i, iArr2, iArr2);
            Object[] objArr2 = this.P;
            AbstractC0450Ei.n(objArr2, objArr2, i5 << 1, i3 << 1, this.Q << 1);
        }
        int i6 = this.Q;
        if (i == i6) {
            int[] iArr3 = this.O;
            if (i3 < iArr3.length) {
                iArr3[i3] = iHashCode;
                Object[] objArr3 = this.P;
                int i7 = i3 << 1;
                objArr3[i7] = obj;
                objArr3[i7 + 1] = obj2;
                this.Q = i6 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public final Object putIfAbsent(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 == null ? put(obj, obj2) : obj3;
    }

    public Object remove(Object obj) {
        int iC = c(obj);
        if (iC >= 0) {
            return f(iC);
        }
        return null;
    }

    public final Object replace(Object obj, Object obj2) {
        int iC = c(obj);
        if (iC >= 0) {
            return h(iC, obj2);
        }
        return null;
    }

    public final int size() {
        return this.Q;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.Q * 28);
        sb.append('{');
        int i = this.Q;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            Object objE = e(i2);
            if (objE != sb) {
                sb.append(objE);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            Object objI = i(i2);
            if (objI != sb) {
                sb.append(objI);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public final boolean remove(Object obj, Object obj2) {
        int iC = c(obj);
        if (iC < 0 || !AbstractC2894ag3.b(obj2, i(iC))) {
            return false;
        }
        f(iC);
        return true;
    }

    public final boolean replace(Object obj, Object obj2, Object obj3) {
        int iC = c(obj);
        if (iC < 0 || !AbstractC2894ag3.b(obj2, i(iC))) {
            return false;
        }
        h(iC, obj3);
        return true;
    }
}
