package defpackage;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: renamed from: o03, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6458o03 implements Map, Serializable {
    public static final C6458o03 U = new C6458o03(0, null, new Object[0]);
    public transient C4048f03 O;
    public transient C4852i03 P;
    public transient C5654l03 Q;
    public final transient Object R;
    public final transient Object[] S;
    public final transient int T;

    public C6458o03(int i, Object obj, Object[] objArr) {
        this.R = obj;
        this.S = objArr;
        this.T = i;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x012a A[PHI: r3
  0x012a: PHI (r3v5 ??) = (r3v2 ??), (r3v6 short[]) binds: [B:74:0x0190, B:57:0x0128] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r3v2, types: [int[]] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v20, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Object[]] */
    public static C6458o03 a(int i, Object[] objArr, C0991Jn0 c0991Jn0) {
        int iHighestOneBit;
        short[] sArr;
        char c;
        char c2;
        ?? r4;
        ?? r5;
        int i2 = i;
        Object[] objArrCopyOf = objArr;
        if (i2 == 0) {
            return U;
        }
        int i3 = 1;
        LZ2 lz2 = null;
        ?? r6 = 0;
        LZ2 lz3 = null;
        LZ2 lz4 = null;
        if (i2 == 1) {
            Objects.requireNonNull(objArrCopyOf[0]);
            Objects.requireNonNull(objArrCopyOf[1]);
            return new C6458o03(1, null, objArrCopyOf);
        }
        AbstractC6379nh3.c(i2, objArrCopyOf.length >> 1);
        int iMax = Math.max(i2, 2);
        if (iMax < 751619276) {
            iHighestOneBit = Integer.highestOneBit(iMax - 1);
            do {
                iHighestOneBit += iHighestOneBit;
            } while (((double) iHighestOneBit) * 0.7d < iMax);
        } else {
            iHighestOneBit = 1073741824;
            if (iMax >= 1073741824) {
                throw new IllegalArgumentException("collection too large");
            }
        }
        if (i2 == 1) {
            Objects.requireNonNull(objArrCopyOf[0]);
            Objects.requireNonNull(objArrCopyOf[1]);
            i2 = 1;
            c = 1;
            c2 = 2;
        } else {
            int i4 = iHighestOneBit - 1;
            byte b = -1;
            if (iHighestOneBit <= 128) {
                byte[] bArr = new byte[iHighestOneBit];
                Arrays.fill(bArr, (byte) -1);
                int i5 = 0;
                int i6 = 0;
                while (i5 < i2) {
                    int i7 = i6 + i6;
                    int i8 = i5 + i5;
                    Object obj = objArrCopyOf[i8];
                    Objects.requireNonNull(obj);
                    Object obj2 = objArrCopyOf[i8 ^ i3];
                    Objects.requireNonNull(obj2);
                    int iF = AbstractC6915ph3.f(obj.hashCode());
                    while (true) {
                        int i9 = iF & i4;
                        int i10 = bArr[i9] & 255;
                        if (i10 == 255) {
                            bArr[i9] = (byte) i7;
                            if (i6 < i5) {
                                objArrCopyOf[i7] = obj;
                                objArrCopyOf[i7 ^ 1] = obj2;
                            }
                            i6++;
                            break;
                        }
                        if (obj.equals(objArrCopyOf[i10 == true ? 1 : 0])) {
                            int i11 = ~i10;
                            Object obj3 = objArrCopyOf[i11 == true ? 1 : 0];
                            Objects.requireNonNull(obj3);
                            lz3 = new LZ2(obj, obj2, obj3);
                            objArrCopyOf[i11 == true ? 1 : 0] = obj2;
                            break;
                        }
                        iF = i9 + 1;
                    }
                    i5++;
                    i3 = 1;
                }
                if (i6 == i2) {
                    r4 = bArr;
                } else {
                    r5 = new Object[]{bArr, Integer.valueOf(i6), lz3};
                    c2 = 2;
                }
                c = 1;
                r6 = r5;
            } else if (iHighestOneBit <= 32768) {
                sArr = new short[iHighestOneBit];
                Arrays.fill(sArr, (short) -1);
                int i12 = 0;
                for (int i13 = 0; i13 < i2; i13++) {
                    int i14 = i12 + i12;
                    int i15 = i13 + i13;
                    Object obj4 = objArrCopyOf[i15];
                    Objects.requireNonNull(obj4);
                    Object obj5 = objArrCopyOf[i15 ^ 1];
                    Objects.requireNonNull(obj5);
                    int iF2 = AbstractC6915ph3.f(obj4.hashCode());
                    while (true) {
                        int i16 = iF2 & i4;
                        char c3 = (char) sArr[i16];
                        if (c3 == 65535) {
                            sArr[i16] = (short) i14;
                            if (i12 < i13) {
                                objArrCopyOf[i14] = obj4;
                                objArrCopyOf[i14 ^ 1] = obj5;
                            }
                            i12++;
                            break;
                        }
                        if (obj4.equals(objArrCopyOf[c3])) {
                            int i17 = c3 ^ 1;
                            Object obj6 = objArrCopyOf[i17 == true ? 1 : 0];
                            Objects.requireNonNull(obj6);
                            LZ2 lz5 = new LZ2(obj4, obj5, obj6);
                            objArrCopyOf[i17 == true ? 1 : 0] = obj5;
                            lz4 = lz5;
                            break;
                        }
                        iF2 = i16 + 1;
                    }
                }
                if (i12 == i2) {
                    r4 = sArr;
                } else {
                    c2 = 2;
                    r6 = new Object[]{sArr, Integer.valueOf(i12), lz4};
                    c = 1;
                }
            } else {
                int i18 = 1;
                sArr = new int[iHighestOneBit];
                Arrays.fill((int[]) sArr, -1);
                int i19 = 0;
                int i20 = 0;
                while (i19 < i2) {
                    int i21 = i20 + i20;
                    int i22 = i19 + i19;
                    Object obj7 = objArrCopyOf[i22];
                    Objects.requireNonNull(obj7);
                    Object obj8 = objArrCopyOf[i22 ^ i18];
                    Objects.requireNonNull(obj8);
                    int iF3 = AbstractC6915ph3.f(obj7.hashCode());
                    while (true) {
                        int i23 = iF3 & i4;
                        ?? r15 = sArr[i23];
                        if (r15 == b) {
                            sArr[i23] = i21;
                            if (i20 < i19) {
                                objArrCopyOf[i21] = obj7;
                                objArrCopyOf[i21 ^ 1] = obj8;
                            }
                            i20++;
                            break;
                        }
                        if (obj7.equals(objArrCopyOf[r15])) {
                            int i24 = r15 ^ 1;
                            Object obj9 = objArrCopyOf[i24 == true ? 1 : 0];
                            Objects.requireNonNull(obj9);
                            LZ2 lz6 = new LZ2(obj7, obj8, obj9);
                            objArrCopyOf[i24 == true ? 1 : 0] = obj8;
                            lz2 = lz6;
                            break;
                        }
                        iF3 = i23 + 1;
                        b = -1;
                    }
                    i19++;
                    b = -1;
                    i18 = 1;
                }
                if (i20 == i2) {
                    r4 = sArr;
                } else {
                    c = 1;
                    c2 = 2;
                    r6 = new Object[]{sArr, Integer.valueOf(i20), lz2};
                }
            }
            c2 = 2;
            r5 = r4;
            c = 1;
            r6 = r5;
        }
        boolean z = r6 instanceof Object[];
        ?? r7 = r6;
        if (z) {
            Object[] objArr2 = (Object[]) r6;
            LZ2 lz7 = (LZ2) objArr2[c2];
            if (c0991Jn0 == null) {
                throw lz7.a();
            }
            c0991Jn0.R = lz7;
            Object obj10 = objArr2[0];
            int iIntValue = ((Integer) objArr2[c]).intValue();
            objArrCopyOf = Arrays.copyOf(objArrCopyOf, iIntValue + iIntValue);
            r7 = obj10;
            i2 = iIntValue;
        }
        return new C6458o03(i2, r7, objArrCopyOf);
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        C5654l03 c5654l03 = this.Q;
        if (c5654l03 == null) {
            c5654l03 = new C5654l03(this.S, 1, this.T);
            this.Q = c5654l03;
        }
        return c5654l03.contains(obj);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        C4048f03 c4048f03 = this.O;
        if (c4048f03 != null) {
            return c4048f03;
        }
        C4048f03 c4048f04 = new C4048f03(this, this.S, this.T);
        this.O = c4048f04;
        return c4048f04;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0003  */
    @Override // java.util.Map
    public final Object get(Object obj) {
        Object obj2;
        if (obj == null) {
            obj2 = null;
        } else {
            int i = this.T;
            Object[] objArr = this.S;
            if (i == 1) {
                Object obj3 = objArr[0];
                Objects.requireNonNull(obj3);
                if (obj3.equals(obj)) {
                    obj2 = objArr[1];
                    Objects.requireNonNull(obj2);
                } else {
                    obj2 = null;
                }
            } else {
                Object obj4 = this.R;
                if (obj4 == null) {
                    obj2 = null;
                } else if (obj4 instanceof byte[]) {
                    byte[] bArr = (byte[]) obj4;
                    int length = bArr.length - 1;
                    int iF = AbstractC6915ph3.f(obj.hashCode());
                    while (true) {
                        int i2 = iF & length;
                        int i3 = bArr[i2] & 255;
                        if (i3 == 255) {
                            break;
                        }
                        if (obj.equals(objArr[i3])) {
                            obj2 = objArr[i3 ^ 1];
                        } else {
                            iF = i2 + 1;
                        }
                    }
                    obj2 = null;
                } else if (obj4 instanceof short[]) {
                    short[] sArr = (short[]) obj4;
                    int length2 = sArr.length - 1;
                    int iF2 = AbstractC6915ph3.f(obj.hashCode());
                    while (true) {
                        int i4 = iF2 & length2;
                        char c = (char) sArr[i4];
                        if (c == 65535) {
                            break;
                        }
                        if (obj.equals(objArr[c])) {
                            obj2 = objArr[c ^ 1];
                        } else {
                            iF2 = i4 + 1;
                        }
                    }
                    obj2 = null;
                } else {
                    int[] iArr = (int[]) obj4;
                    int length3 = iArr.length - 1;
                    int iF3 = AbstractC6915ph3.f(obj.hashCode());
                    while (true) {
                        int i5 = iF3 & length3;
                        int i6 = iArr[i5];
                        if (i6 == -1) {
                            break;
                        }
                        if (obj.equals(objArr[i6])) {
                            obj2 = objArr[i6 ^ 1];
                        } else {
                            iF3 = i5 + 1;
                        }
                    }
                    obj2 = null;
                }
            }
        }
        if (obj2 == null) {
            return null;
        }
        return obj2;
    }

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.Map
    public final int hashCode() {
        C4048f03 c4048f03 = this.O;
        if (c4048f03 == null) {
            c4048f03 = new C4048f03(this, this.S, this.T);
            this.O = c4048f03;
        }
        Iterator it = c4048f03.iterator();
        int iHashCode = 0;
        while (true) {
            C9554zZ2 c9554zZ2 = (C9554zZ2) it;
            if (!c9554zZ2.hasNext()) {
                return iHashCode;
            }
            Object next = c9554zZ2.next();
            iHashCode += next != null ? next.hashCode() : 0;
        }
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    public final Set keySet() {
        C4852i03 c4852i03 = this.P;
        if (c4852i03 != null) {
            return c4852i03;
        }
        C4852i03 c4852i04 = new C4852i03(this, new C5654l03(this.S, 0, this.T));
        this.P = c4852i04;
        return c4852i04;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final int size() {
        return this.T;
    }

    public final String toString() {
        int size = size();
        if (size < 0) {
            throw new IllegalArgumentException(AbstractC6494o8.j("size cannot be negative but was: ", size));
        }
        StringBuilder sb = new StringBuilder((int) Math.min(((long) size) * 8, 1073741824L));
        sb.append('{');
        boolean z = true;
        for (Map.Entry entry : entrySet()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append(entry.getKey());
            sb.append('=');
            sb.append(entry.getValue());
            z = false;
        }
        sb.append('}');
        return sb.toString();
    }

    @Override // java.util.Map
    public final Collection values() {
        C5654l03 c5654l03 = this.Q;
        if (c5654l03 != null) {
            return c5654l03;
        }
        C5654l03 c5654l04 = new C5654l03(this.S, 1, this.T);
        this.Q = c5654l04;
        return c5654l04;
    }
}
