package defpackage;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: renamed from: g23, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4326g23 extends AbstractMap implements Serializable {
    public static final Object X = new Object();
    public transient Object O;
    public transient int[] P;
    public transient Object[] Q;
    public transient Object[] R;
    public transient int S = Math.min(Math.max(12, 1), 1073741823);
    public transient int T;
    public transient W13 U;
    public transient W13 V;
    public transient C3523d23 W;

    public final int[] a() {
        int[] iArr = this.P;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    public final Object[] b() {
        Object[] objArr = this.Q;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    public final Object[] c() {
        Object[] objArr = this.R;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        if (f()) {
            return;
        }
        this.S += 32;
        Map mapD = d();
        if (mapD != null) {
            this.S = Math.min(Math.max(size(), 3), 1073741823);
            mapD.clear();
            this.O = null;
            this.T = 0;
            return;
        }
        Arrays.fill(b(), 0, this.T, (Object) null);
        Arrays.fill(c(), 0, this.T, (Object) null);
        Object obj = this.O;
        Objects.requireNonNull(obj);
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
        Arrays.fill(a(), 0, this.T, 0);
        this.T = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map mapD = d();
        if (mapD != null) {
            return mapD.containsKey(obj);
        }
        return i(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        Map mapD = d();
        if (mapD != null) {
            return mapD.containsValue(obj);
        }
        for (int i = 0; i < this.T; i++) {
            if (Yg3.d(obj, c()[i])) {
                return true;
            }
        }
        return false;
    }

    public final Map d() {
        Object obj = this.O;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    public final void e(int i, int i2) {
        Object obj = this.O;
        Objects.requireNonNull(obj);
        int[] iArrA = a();
        Object[] objArrB = b();
        Object[] objArrC = c();
        int size = size();
        int i3 = size - 1;
        if (i >= i3) {
            objArrB[i] = null;
            objArrC[i] = null;
            iArrA[i] = 0;
            return;
        }
        int i4 = i + 1;
        Object obj2 = objArrB[i3];
        objArrB[i] = obj2;
        objArrC[i] = objArrC[i3];
        objArrB[i3] = null;
        objArrC[i3] = null;
        iArrA[i] = iArrA[i3];
        iArrA[i3] = 0;
        int iF = AbstractC3434ch3.f(obj2) & i2;
        int iL = AbstractC3167bh3.l(iF, obj);
        if (iL == size) {
            AbstractC3167bh3.o(obj, iF, i4);
            return;
        }
        while (true) {
            int i5 = iL - 1;
            int i6 = iArrA[i5];
            int i7 = i6 & i2;
            if (i7 == size) {
                iArrA[i5] = (i6 & (~i2)) | (i2 & i4);
                return;
            }
            iL = i7;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        W13 w13 = this.V;
        if (w13 != null) {
            return w13;
        }
        W13 w14 = new W13(this, 0);
        this.V = w14;
        return w14;
    }

    public final boolean f() {
        return this.O == null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Map mapD = d();
        if (mapD != null) {
            return mapD.get(obj);
        }
        int i = i(obj);
        if (i == -1) {
            return null;
        }
        return c()[i];
    }

    public final int h() {
        return (1 << (this.S & 31)) - 1;
    }

    public final int i(Object obj) {
        if (f()) {
            return -1;
        }
        int iF = AbstractC3434ch3.f(obj);
        int iH = h();
        Object obj2 = this.O;
        Objects.requireNonNull(obj2);
        int iL = AbstractC3167bh3.l(iF & iH, obj2);
        if (iL != 0) {
            int i = ~iH;
            int i2 = iF & i;
            do {
                int i3 = iL - 1;
                int i4 = a()[i3];
                if ((i4 & i) == i2 && Yg3.d(obj, b()[i3])) {
                    return i3;
                }
                iL = i4 & iH;
            } while (iL != 0);
        }
        return -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    public final int j(int i, int i2, int i3, int i4) {
        int i5 = i2 - 1;
        Object objN = AbstractC3167bh3.n(i2);
        if (i4 != 0) {
            AbstractC3167bh3.o(objN, i3 & i5, i4 + 1);
        }
        Object obj = this.O;
        Objects.requireNonNull(obj);
        int[] iArrA = a();
        for (int i6 = 0; i6 <= i; i6++) {
            int iL = AbstractC3167bh3.l(i6, obj);
            while (iL != 0) {
                int i7 = iL - 1;
                int i8 = iArrA[i7];
                int i9 = ((~i) & i8) | i6;
                int i10 = i9 & i5;
                int iL2 = AbstractC3167bh3.l(i10, objN);
                AbstractC3167bh3.o(objN, i10, iL);
                iArrA[i7] = ((~i5) & i9) | (iL2 & i5);
                iL = i8 & i;
            }
        }
        this.O = objN;
        this.S = ((32 - Integer.numberOfLeadingZeros(i5)) & 31) | (this.S & (-32));
        return i5;
    }

    public final Object k(Object obj) {
        if (!f()) {
            int iH = h();
            Object obj2 = this.O;
            Objects.requireNonNull(obj2);
            int iJ = AbstractC3167bh3.j(obj, null, iH, obj2, a(), b(), null);
            if (iJ != -1) {
                Object obj3 = c()[iJ];
                e(iJ, iH);
                this.T--;
                this.S += 32;
                return obj3;
            }
        }
        return X;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        W13 w13 = this.U;
        if (w13 != null) {
            return w13;
        }
        W13 w14 = new W13(this, 1);
        this.U = w14;
        return w14;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        int iMin;
        int i = -1;
        if (f()) {
            Zg3.g("Arrays already allocated", f());
            int i2 = this.S;
            int iMax = Math.max(i2 + 1, 2);
            int iHighestOneBit = Integer.highestOneBit(iMax);
            if (iMax > iHighestOneBit && (iHighestOneBit = iHighestOneBit + iHighestOneBit) <= 0) {
                iHighestOneBit = 1073741824;
            }
            int iMax2 = Math.max(4, iHighestOneBit);
            this.O = AbstractC3167bh3.n(iMax2);
            this.S = ((32 - Integer.numberOfLeadingZeros(iMax2 - 1)) & 31) | (this.S & (-32));
            this.P = new int[i2];
            this.Q = new Object[i2];
            this.R = new Object[i2];
        }
        Map mapD = d();
        if (mapD != null) {
            return mapD.put(obj, obj2);
        }
        int[] iArrA = a();
        Object[] objArrB = b();
        Object[] objArrC = c();
        int i3 = this.T;
        int i4 = i3 + 1;
        int iF = AbstractC3434ch3.f(obj);
        int iH = h();
        int i5 = iF & iH;
        Object obj3 = this.O;
        Objects.requireNonNull(obj3);
        int iL = AbstractC3167bh3.l(i5, obj3);
        if (iL != 0) {
            int i6 = ~iH;
            int i7 = iF & i6;
            int i8 = 0;
            while (true) {
                int i9 = iL + i;
                int i10 = iArrA[i9];
                int i11 = i10 & i6;
                if (i11 == i7 && Yg3.d(obj, objArrB[i9])) {
                    Object obj4 = objArrC[i9];
                    objArrC[i9] = obj2;
                    return obj4;
                }
                int i12 = i10 & iH;
                int i13 = i7;
                int i14 = i8 + 1;
                if (i12 == 0) {
                    if (i14 < 9) {
                        if (i4 <= iH) {
                            iArrA[i9] = (i4 & iH) | i11;
                            break;
                        }
                        iH = j(iH, (iH + 1) * (iH < 32 ? 4 : 2), iF, i3);
                        break;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(h() + 1, 1.0f);
                    int i15 = isEmpty() ? -1 : 0;
                    while (i15 >= 0) {
                        linkedHashMap.put(b()[i15], c()[i15]);
                        int i16 = i15 + 1;
                        i15 = i16 < this.T ? i16 : -1;
                    }
                    this.O = linkedHashMap;
                    this.P = null;
                    this.Q = null;
                    this.R = null;
                    this.S += 32;
                    return linkedHashMap.put(obj, obj2);
                }
                iL = i12;
                i8 = i14;
                i7 = i13;
                i = -1;
            }
        } else if (i4 > iH) {
            iH = j(iH, (iH + 1) * (iH < 32 ? 4 : 2), iF, i3);
        } else {
            Object obj5 = this.O;
            Objects.requireNonNull(obj5);
            AbstractC3167bh3.o(obj5, i5, i4);
        }
        int length = a().length;
        if (i4 > length && (iMin = Math.min(1073741823, 1 | (Math.max(1, length >>> 1) + length))) != length) {
            this.P = Arrays.copyOf(a(), iMin);
            this.Q = Arrays.copyOf(b(), iMin);
            this.R = Arrays.copyOf(c(), iMin);
        }
        a()[i3] = (~iH) & iF;
        b()[i3] = obj;
        c()[i3] = obj2;
        this.T = i4;
        this.S += 32;
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        Map mapD = d();
        if (mapD != null) {
            return mapD.remove(obj);
        }
        Object objK = k(obj);
        if (objK == X) {
            return null;
        }
        return objK;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        Map mapD = d();
        return mapD != null ? mapD.size() : this.T;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        C3523d23 c3523d23 = this.W;
        if (c3523d23 != null) {
            return c3523d23;
        }
        C3523d23 c3523d24 = new C3523d23(this);
        this.W = c3523d24;
        return c3523d24;
    }
}
